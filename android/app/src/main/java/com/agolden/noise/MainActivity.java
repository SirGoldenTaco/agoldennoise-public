package com.agolden.noise;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.core.content.FileProvider;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class MainActivity extends Activity {
    private static final String RELEASES = "https://api.github.com/repos/SirGoldenTaco/agoldennoise-public/releases/latest";
    private static final String APK_NAME = "aGoldenNoise.apk";

    private WebView web;
    private volatile String apkAssetUrl;
    private final java.io.ByteArrayOutputStream pending = new java.io.ByteArrayOutputStream();
    private volatile java.io.OutputStream saveOut;
    private volatile Uri saveUri;
    private volatile String saveId;
    private volatile boolean saveStop;
    private volatile String saveErr;          // the first thing that went wrong while saving (then the save never says Done; 12-17 sweep)

    private synchronized boolean saveClose() {
        java.io.OutputStream o = saveOut;
        saveOut = null;
        if (o == null) return true;
        try { o.flush(); o.close(); return true; } catch (Exception e) { return false; }
    }

    @Override
    protected void onActivityResult(int req, int res, Intent data) {
        super.onActivityResult(req, res, data);
        if (req != 41) return;
        String id = saveId;
        if (res != RESULT_OK || data == null || data.getData() == null) { callback(id, true, "{\"ok\":false,\"error\":\"cancelled\"}"); return; }
        try {
            saveUri = data.getData();
            saveOut = new java.io.BufferedOutputStream(getContentResolver().openOutputStream(saveUri, "w"), 1 << 20);
            String name = "";
            try (android.database.Cursor c = getContentResolver().query(saveUri, new String[]{android.provider.OpenableColumns.DISPLAY_NAME}, null, null, null)) {
                if (c != null && c.moveToFirst()) name = c.getString(0);
            } catch (Exception ignored) { }
            callback(id, true, "{\"ok\":true,\"path\":" + JSONObject.quote(name == null ? "" : name) + "}");
        } catch (Exception e) {
            callback(id, true, "{\"ok\":false,\"error\":\"open\"}");
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        web = new WebView(this);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setAllowFileAccess(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        web.setBackgroundColor(0xFF000000);
        web.addJavascriptInterface(new Danger(this, web), "AGDanger");      // Settings → Danger zone (reset / uninstall)
        web.addJavascriptInterface(new Vault(this, web), "agVault");        // secrets (keys, tokens) encrypted with the Android Keystore; the page uses window.agVault
        web.addJavascriptInterface(new Backup(this, web), "AGBackup");      // Settings â†’ Backup (kit backup.html)
        web.addJavascriptInterface(new Bridge(), "AndroidNative");
        // the page says which theme is on (Dark, Light, AMOLED) and its background colour: the phone's bars match it
        web.addJavascriptInterface(new Object() {
            @android.webkit.JavascriptInterface public void theme(String s) { runOnUiThread(() -> agBars(s)); }
        }, "agAndroid");
        web.setWebChromeClient(new android.webkit.WebChromeClient() { @Override public boolean onConsoleMessage(android.webkit.ConsoleMessage m) {  return super.onConsoleMessage(m); } });
        web.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                return openExternal(request.getUrl().toString());
            }

            @SuppressWarnings("deprecation")
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return openExternal(url);
            }
        });
        setContentView(web);
        // nothing to bring back when Android restarted the screen before the page was ever loaded: then load it (it stayed black)
        if (savedInstanceState == null || web.restoreState(savedInstanceState) == null) web.loadUrl("file:///android_asset/index.html");
    }

    private boolean openExternal(String url) {
        if (url.startsWith("http://") || url.startsWith("https://")) {
            try {
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
            } catch (Exception ignored) {
            }
            return true;
        }
        return false;
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        web.saveState(outState);
    }

    @Override
    public void onBackPressed() {
        // Back, the same in every aGolden app: close the inner screen that's open, otherwise go to the first tab,
        // otherwise leave the app (it keeps running in the background, like Home)
        if (web == null) { super.onBackPressed(); return; }
        web.evaluateJavascript("(function(){try{return !!((window.goBack&&window.goBack())||(window.agBack&&window.agBack()));}catch(e){return false;}})()", v -> {
            if (!"true".equals(v)) { try { moveTaskToBack(true); } catch (Exception e) { finish(); } }
        });
    }

    private void js(final String code) {
        runOnUiThread(() -> web.evaluateJavascript(code, null));
    }

    private void callback(final String id, final boolean ok, final String text) {
        js("window.__nativeCb&&window.__nativeCb(" + JSONObject.quote(id) + "," + ok + ","
                + JSONObject.quote(text == null ? "" : text) + ")");
    }

    private static String readAll(InputStream in) throws Exception {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader r = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
            char[] buf = new char[8192];
            int n;
            while ((n = r.read(buf)) != -1) sb.append(buf, 0, n);
        }
        return sb.toString();
    }

    private HttpURLConnection github(String url, String accept) throws Exception {
        HttpURLConnection c = (HttpURLConnection) new URL(url).openConnection();
        c.setConnectTimeout(15000);
        c.setReadTimeout(30000);
        c.setInstanceFollowRedirects(false);
        c.setRequestProperty("Accept", accept);
        c.setRequestProperty("User-Agent", "aGoldenNoise-Android");
        c.setRequestProperty("X-GitHub-Api-Version", "2022-11-28");
        
        return c;
    }

    private static int[] parts(String v) {
        String[] p = v.replaceFirst("^v", "").split("\\.");
        int[] out = new int[3];
        for (int i = 0; i < 3 && i < p.length; i++) {
            try {
                out[i] = Integer.parseInt(p[i].replaceAll("[^0-9].*$", ""));
            } catch (Exception ignored) {
            }
        }
        return out;
    }

    private static boolean newer(String a, String b) {
        int[] x = parts(a), y = parts(b);
        for (int i = 0; i < 3; i++) if (x[i] != y[i]) return x[i] > y[i];
        return false;
    }

    private class Bridge {
        // ---- saving the sound file: you pick where (the USB key, Downloads...), the page sends the bytes ----
        @JavascriptInterface
        public void saveBegin(String name, String mime, String id) {
            saveId = id;
            saveClose();
            saveErr = null;
            synchronized (pending) { pending.reset(); }
            try {
                Intent i = new Intent(Intent.ACTION_CREATE_DOCUMENT);
                i.addCategory(Intent.CATEGORY_OPENABLE);
                i.setType(mime);
                i.putExtra(Intent.EXTRA_TITLE, name);
                startActivityForResult(i, 41);
            } catch (Exception e) {
                callback(id, true, "{\"ok\":false,\"error\":\"picker\"}");
            }
        }

        /** Adds bytes (base64) to the piece waiting to be written. */
        @JavascriptInterface
        public void saveAppend(String b64) {
            try {
                byte[] d = android.util.Base64.decode(b64, android.util.Base64.DEFAULT);
                synchronized (pending) { pending.write(d, 0, d.length); }
            } catch (Throwable e) {                    // a piece lost (e.g. out of memory): the file would be short, so it fails
                if (saveErr == null) saveErr = "write";
            }
        }

        /** Writes the waiting piece to the file, that many times in a row, then forgets it. */
        @JavascriptInterface
        public void saveFlush(final double times, final String id) {
            new Thread(() -> {
                String out = "{\"ok\":true}";
                try {
                    byte[] d;
                    synchronized (pending) { d = pending.toByteArray(); pending.reset(); }
                    if (saveErr != null) throw new java.io.IOException(saveErr);
                    if (d.length == 0) throw new java.io.IOException("write");      // nothing arrived to be written
                    long n = (long) times;
                    int last = -1;
                    saveStop = false;
                    for (long k = 0; k < n; k++) {
                        if (saveStop || saveOut == null) throw new java.io.IOException("stopped");
                        saveOut.write(d);
                        int pct = (int) ((k + 1) * 100 / n);
                        if (n > 1 && pct != last) { last = pct; js("window.__saveProgress&&window.__saveProgress(" + pct + ")"); }
                    }
                    saveOut.flush();
                } catch (Throwable e) {
                    String m = String.valueOf(e.getMessage());
                    String why = saveStop ? "stopped" : m.contains("ENOSPC") || m.contains("No space") ? "full" : "write";
                    if (saveErr == null) saveErr = why;
                    out = "{\"ok\":false,\"error\":\"" + why + "\"}";
                }
                callback(id, true, out);
            }).start();
        }

        @JavascriptInterface
        public void saveEnd(String id) {
            // Done only if the file was still open, every piece was written and it closed without an error (12-17 sweep)
            boolean open = saveOut != null, ok = saveClose() && open && saveErr == null;
            String why = saveErr != null ? saveErr : "write";
            saveUri = null;
            callback(id, true, ok ? "{\"ok\":true}" : "{\"ok\":false,\"error\":\"" + why + "\"}");
        }

        /** Gives up: stops writing and removes the unfinished file. */
        @JavascriptInterface
        public void saveCancel() {
            saveStop = true;
            new Thread(() -> {
                try { Thread.sleep(400); } catch (Exception ignored) { }
                saveClose();
                synchronized (pending) { pending.reset(); }
                try { if (saveUri != null) android.provider.DocumentsContract.deleteDocument(getContentResolver(), saveUri); } catch (Exception ignored) { }
                saveUri = null;
            }).start();
        }

        /** The speaker lookup asks Claude from here (the page itself can't always reach the API). Only that one address. */
        @JavascriptInterface
        public void httpPost(final String url, final String headersJson, final String body, final String id) {
            new Thread(() -> {
                JSONObject out = new JSONObject();
                HttpURLConnection c = null;
                try {
                    if (url == null || !url.startsWith("https://api.anthropic.com/")) {
                        out.put("ok", false).put("error", "not-allowed");
                    } else {
                        c = (HttpURLConnection) new URL(url).openConnection();
                        c.setRequestMethod("POST");
                        c.setConnectTimeout(20000);
                        c.setReadTimeout(180000);
                        c.setDoOutput(true);
                        JSONObject h = new JSONObject(headersJson == null ? "{}" : headersJson);
                        for (java.util.Iterator<String> it = h.keys(); it.hasNext(); ) { String k = it.next(); c.setRequestProperty(k, h.getString(k)); }
                        byte[] data = (body == null ? "" : body).getBytes(StandardCharsets.UTF_8);
                        c.getOutputStream().write(data);
                        c.getOutputStream().close();
                        int code = c.getResponseCode();
                        InputStream in = code >= 400 ? c.getErrorStream() : c.getInputStream();
                        out.put("ok", true).put("status", code).put("body", in == null ? "" : readAll(in));
                    }
                } catch (Exception e) {
                    try { out.put("ok", false).put("error", "network"); } catch (Exception ignored) { }
                } finally {
                    if (c != null) c.disconnect();
                }
                callback(id, true, out.toString());
            }).start();
        }

        @JavascriptInterface
        public String version() {
            return BuildConfig.VERSION_NAME;
        }

        @JavascriptInterface
        public void checkUpdate(final String id) {
            new Thread(() -> {
                JSONObject out = new JSONObject();
                HttpURLConnection c = null;
                try {
                    out.put("current", BuildConfig.VERSION_NAME);
                    c = github(RELEASES, "application/vnd.github+json");
                    int code = c.getResponseCode();
                    if (code != 200) {
                        out.put("ok", false).put("error", "http-" + code);
                    } else {
                        JSONObject rel = new JSONObject(readAll(c.getInputStream()));
                        String latest = rel.optString("tag_name", "").replaceFirst("^v", "");
                        JSONArray assets = rel.optJSONArray("assets");
                        apkAssetUrl = null;
                        if (assets != null) {
                            for (int i = 0; i < assets.length(); i++) {
                                JSONObject a = assets.getJSONObject(i);
                                if (APK_NAME.equals(a.optString("name"))) apkAssetUrl = a.optString("url");
                            }
                        }
                        out.put("ok", true).put("latest", latest)
                                .put("available", apkAssetUrl != null && newer(latest, BuildConfig.VERSION_NAME));
                    }
                } catch (Exception e) {
                    try {
                        out.put("ok", false).put("error", "network");
                    } catch (Exception ignored) {
                    }
                } finally {
                    if (c != null) c.disconnect();
                }
                callback(id, true, out.toString());
            }).start();
        }

        @JavascriptInterface
        public void installUpdate(final String id) {
            new Thread(() -> {
                JSONObject out = new JSONObject();
                try {
                    if (Build.VERSION.SDK_INT >= 26 && !getPackageManager().canRequestPackageInstalls()) {
                        startActivity(new Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                                Uri.parse("package:" + getPackageName())));
                        out.put("ok", false).put("error", "permission");
                        callback(id, true, out.toString());
                        return;
                    }
                    if (apkAssetUrl == null) {
                        out.put("ok", false).put("error", "no-asset");
                        callback(id, true, out.toString());
                        return;
                    }
                    // GitHub answers the asset request with a redirect to its file host,
                    // which must be fetched without the GitHub token.
                    HttpURLConnection c = github(apkAssetUrl, "application/octet-stream");
                    int code = c.getResponseCode();
                    if (code >= 300 && code < 400) {
                        String loc = c.getHeaderField("Location");
                        c.disconnect();
                        c = (HttpURLConnection) new URL(loc).openConnection();
                        c.setConnectTimeout(15000);
                        c.setReadTimeout(30000);
                        code = c.getResponseCode();
                    }
                    if (code != 200) {
                        c.disconnect();
                        out.put("ok", false).put("error", "http-" + code);
                        callback(id, true, out.toString());
                        return;
                    }
                    File dir = new File(getCacheDir(), "updates");
                    dir.mkdirs();
                    File apk = new File(dir, APK_NAME);
                    long total = c.getContentLengthLong(), done = 0;
                    int lastPct = -1;
                    try (InputStream in = c.getInputStream(); FileOutputStream fo = new FileOutputStream(apk)) {
                        byte[] buf = new byte[16384];
                        int n;
                        while ((n = in.read(buf)) != -1) {
                            fo.write(buf, 0, n);
                            done += n;
                            if (total > 0) {
                                int pct = (int) (done * 100 / total);
                                if (pct != lastPct) {
                                    lastPct = pct;
                                    js("window.__updateProgress&&window.__updateProgress(" + pct + ")");
                                }
                            }
                        }
                    } finally {
                        c.disconnect();
                    }
                    Uri uri = FileProvider.getUriForFile(MainActivity.this, getPackageName() + ".files", apk);
                    Intent i = new Intent(Intent.ACTION_VIEW);
                    i.setDataAndType(uri, "application/vnd.android.package-archive");
                    i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(i);
                    out.put("ok", true);
                } catch (Exception e) {
                    try {
                        out.put("ok", false).put("error", "network");
                    } catch (Exception ignored) {
                    }
                }
                callback(id, true, out.toString());
            }).start();
        }
    }

    /** The phone's status and navigation bars take the page's background ("dark|rgb(20, 22, 26)"), with dark icons in Light. */
    private void agBars(String s) {
        try {
            String t = s == null ? "" : s.split("\\|")[0];
            int c = 0xFF000000;
            java.util.regex.Matcher m = java.util.regex.Pattern.compile("(\\d+)\\D+(\\d+)\\D+(\\d+)").matcher(s == null ? "" : s);
            if (m.find()) c = 0xFF000000 | (Integer.parseInt(m.group(1)) << 16) | (Integer.parseInt(m.group(2)) << 8) | Integer.parseInt(m.group(3));
            else if ("light".equals(t)) c = 0xFFF3F4F6;
            android.view.Window w = getWindow();
            w.setStatusBarColor(c);
            w.setNavigationBarColor(c);
            if (web != null) web.setBackgroundColor(c);
            android.view.View d = w.getDecorView();
            int f = d.getSystemUiVisibility(), lightBits = android.view.View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | android.view.View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
            d.setSystemUiVisibility("light".equals(t) ? (f | lightBits) : (f & ~lightBits));
        } catch (Exception ignored) {}
    }
}
