<!-- source-sha256: 8e72b625225a69d7c84dff6c1a2e6ad39999486294487f0c194f7aab0e85243c -->
> Cette page a été traduite automatiquement et peut contenir des erreurs. La page en anglais fait foi : [README.md](README.md).

# aGoldenNoise

Crée un long fichier audio de bruit (brun, rose, blanc et plus) qui boucle sans interruption ni clic, sur Windows, Linux et Android. Placez-le sur une clé USB et laissez vos enceintes le lire en boucle.

Gratuit et open source. Les téléchargements sont créés à partir du code de ce dépôt par GitHub, et vous pouvez le vérifier vous-même (voir [Checking it yourself](#checking-it-yourself)).

> [!WARNING]
> **Utilisé de manière incorrecte, cela peut endommager vos enceintes.** Des heures de bruit, en particulier le bruit brun avec des basses profondes, un volume élevé ou une coupure basse réglée en dessous de ce que vos enceintes peuvent produire, sollicitent fortement le woofer et l'amplificateur. Ils peuvent surchauffer, crépiter ou être définitivement endommagés. Pour rester en sécurité : ajoutez vos enceintes sous **Mes enceintes** et activez *Conserver la randomisation et le décalage dans les limites de sécurité pour les enceintes utilisées* (désactivé par défaut), ou, sans enceintes ajoutées, activez *Garder les basses en sécurité lorsqu'aucune enceinte n'est ajoutée* (Paramètres → Enceintes, désactivé par défaut), commencez à faible volume et arrêtez si vous entendez des crépitements, des cliquetis ou une distorsion (laissez-les refroidir avant de rejouer). Les enceintes laissées en lecture pendant des heures doivent être placées dans un endroit ouvert et aéré. Vous êtes responsable du volume et des paramètres que vous choisissez.

## Languages

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 langues : English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 et 繁體中文. Toutes, sauf l'anglais, ont été traduites avec un modèle d'IA local puis vérifiées : quelques lignes peuvent rester en anglais ou sembler un peu rigides. Les corrections sont les bienvenues (ouvrez un problème).

L'application s'ouvre dans la langue de votre appareil si elle l'a, sinon en anglais. **Settings → Language** permet de la modifier à tout moment : un menu que vous pouvez replier, avec une barre de recherche, chaque langue étant écrite dans son propre nom. Chaque texte est dans l'application elle-même (`web/lang/`) : rien n'est traduit en ligne et rien n'est téléchargé.

## Remerciements

- **Leyley** ([@blankedblaze-a11y](https://github.com/blankedblaze-a11y)) : cerveau humain, tests et idées
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)) : cerveau humain, tests et idées
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)) : cerveau humain, tests et idées
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)) : cerveau humain, tests et idées

## Aperçu

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-make-dark.png"><img src="docs/screenshots/noise-make-dark.png" width="420" alt="Make a sound"></a><br><b>Créer un son</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-make-light.png"><img src="docs/screenshots/noise-make-light.png" width="420" alt="Light theme"></a><br><b>Thème clair</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-settings-dark.png"><img src="docs/screenshots/noise-settings-dark.png" width="420" alt="Settings"></a><br><b>Paramètres</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-phone-amoled.png"><img src="docs/screenshots/noise-phone-amoled.png" width="220" alt="On Android (AMOLED)"></a><br><b>Sur Android (AMOLED)</b></td></tr>
</table>

<sub>Les captures d'écran sont l'interface propre de l'application, créée à partir de ce code (le petit label *Web* / *Android* à côté de son nom indique le mode de prévisualisation dans lequel elles ont été prises).</sub>

## Premier lancement

La première fois que vous l'ouvrez (et une fois après une mise à jour), un bref **Assistant de configuration initiale** parcourt chaque paramètre, écran par écran. Rien ne change à moins que vous ne le modifiiez ; **Ignorer l'assistant de configuration initiale** laisse tout tel quel, et Paramètres → Assistant de configuration initiale → **Relancer l'assistant de configuration initiale** l'affiche à nouveau. **Demander avant de quitter** (Paramètres, désactivé) fait que le bouton Fermer demande une confirmation.

## Ce que ça fait

- **Sept sons :** Profond, Brun, Rose, Gris, Blanc, Bleu et Violet, avec un curseur *Couleur* (dB par octave).
- **Texture et forme :** Lisse, Plat, Velours ou Crépitement avec *Densité* ; pente et caractère du filtre.
- **🎲 Randomiser, 〰 Ajuster, Réinitialiser :** et verrouiller tout réglage (clic droit / pression longue) pour que Randomiser le laisse tranquille ; **▶ Écouter** un aperçu.
- **Codes sonores :** chaque son a un code comme `AGN1-…` : copiez-le pour le conserver ou le partager, collez-en un pour récupérer ses réglages. Le fichier d'un son personnalisé porte le nom de son code.
- **Historique :** avec des ★ favoris.
- **Toute durée, sans couture :** 1, 8, 10, 12 ou 24 heures ou votre propre durée, en MP3, MP3 de haute qualité ou WAV.
- **Mes enceintes (facultatif) :** ajoutez les vôtres manuellement ou recherchez leurs spécifications (avec votre propre clé API Claude) ; *Rendre la sécurité prioritaire* maintient Randomiser et Ajuster dans ce qui est sûr pour elles.
- **L'IA reste invisible jusqu'à ce que vous le souhaitiez.** Paramètres → **Afficher les fonctionnalités de l'IA** commence désactivé : tant que vous ne l'activez pas, rien concernant l'IA n'apparaît dans l'application, chaque réglage d'IA est désactivé et rien n'est jamais envoyé à une IA.
- **Préserver les basses lorsque aucune enceinte n'est ajoutée (facultatif, désactivé) :** Paramètres → Enceintes. Lorsqu'il est activé et qu'aucune enceinte n'est utilisée, l'aperçu et le fichier coupent les basses les plus profondes en dessous de 40 Hz (une ligne sous **Créer le fichier** l'indique) ; votre réglage Coupe-bas lui-même n'est pas modifié. En dessous de ce que les enceintes peuvent lire, les basses les plus profondes ne produisent aucun son et ne font que déplacer et chauffer le caisson de basses.
- **Mises à jour :** *Vérifier les mises à jour* (Paramètres → Mises à jour ; Android : faites glisser vers le bas). *Vérifier les mises à jour à l'ouverture de l'application* est facultatif. *Installer immédiatement lorsque je clique sur Vérifier les mises à jour* (Paramètres → Mises à jour, désactivé) installe une version qu'une vérification que vous avez lancée trouve.
- **Votre apparence :** Thèmes Clair, Sombre et AMOLED, taille du texte, options de la barre d'état système et *Démarrer avec Windows* (Linux : *Démarrer lorsque je me connecte*), tous désactivés. Sur Linux, l'icône de la barre d'état système nécessite la prise en charge d'AppIndicator (sur GNOME, une extension).

**Tout commence désactivé.** Chaque interrupteur dans Paramètres est désactivé la première fois que vous l'ouvrez, et l'application ne se connecte pas tant que vous ne cliquez sur rien. Le thème suit le réglage clair / sombre de votre appareil jusqu'à ce que vous en choisissiez un.
Les limites des enceintes (*Maintenir Randomiser et Ajuster dans ce qui est sûr pour les enceintes utilisées*), *Préserver les basses lorsque aucune enceinte n'est ajoutée* et chaque verrouillage par enceinte commencent également désactivés.

## Télécharger et exécuter

### Windows 10 / 11 (64-bit)
1. Téléchargez **`aGoldenNoise.exe`** depuis la [dernière version](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Exécutez-le. Rien à installer.
3. Le fichier n'est pas signé numériquement (cela coûte de l'argent chaque année), donc Windows peut afficher *"Windows a protégé votre PC"* : cliquez sur **Plus d'informations → Exécuter quand même**. Pour être sûr que le fichier est bien construit à partir de ce code, consultez [Vérification par vous-même](#checking-it-yourself).

### Linux (64-bit)
1. Téléchargez **`aGoldenNoise.AppImage`** depuis la [dernière version](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Rendez-le exécutable : clic droit → Propriétés → *Autoriser l'exécution du fichier comme programme*, ou `chmod +x aGoldenNoise.AppImage`.
3. Ouvrez-le. Aucune installation nécessaire, aucun droit d'administrateur requis. S'il ne s'ouvre pas, lancez-le depuis un terminal pour voir pourquoi ; certains systèmes nécessitent FUSE 2 pour les AppImages (Ubuntu 24.04 ou plus récent : `sudo apt install libfuse2t64`).

### Android 8 ou plus récent
1. Téléchargez **`aGoldenNoise.apk`** depuis la [dernière version](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) sur votre téléphone.
2. Ouvrez-le et autorisez votre navigateur à installer des applications lorsque Android vous le demande.
3. Installez. Les mises à jour proviennent uniquement de ce dépôt.

Ou installez-le depuis [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), qui installe et met à jour toutes les applications aGolden.

Le fichier .exe et l'AppImage s'exécutent depuis n'importe quel dossier où vous les placez, et vous pouvez les déplacer à tout moment : ce que l'application conserve se trouve dans
son propre dossier (voir [Where it keeps things](#where-it-keeps-things)), jamais à côté.

## Où il stocke les données

- **Windows:** tout ce que l'application stocke se trouve dans un seul dossier de votre compte Windows, `C:\Users\<you>\aGolden\aGoldenNoise` :
  `Settings` (ses paramètres, historique, favoris, vos haut-parleurs, votre clé Claude si vous en ajoutez une) et, si l'application a besoin d'un programme auxiliaire, `bin` (vérifié par son
  SHA-256 avant chaque démarrage ; rien n'est exécuté à partir d'un dossier temporaire). Seul votre compte peut y accéder, donc chaque compte
  sur un PC partagé a le sien.
- **Linux:** pareil, dans `~/aGolden/aGoldenNoise`.
- **Android:** les paramètres et les clés restent dans l'application ; un fichier de bruit est enregistré là où vous l'enregistrez.
- **Le .exe (ou AppImage) peut se trouver dans n'importe quel dossier** et vous pouvez le déplacer à tout moment : rien ne dépend de son emplacement. Il ne se déplace jamais
  tout seul.
- **Migration depuis une version antérieure:** ses paramètres sont déplacés ici une fois depuis `%APPDATA%\aGoldenNoise` (Linux `~/.config/aGoldenNoise`) ;
  l'ancien dossier n'est supprimé qu'après vérification de la copie. Un dossier de fichiers qu'une version antérieure utilisait et qui contient encore
  des fichiers continue d'être utilisé (rien ne se déplace tout seul).
- **Les clés (votre clé API Claude) sont stockées de manière chiffrée:** sur Windows avec la protection propre à Windows pour votre compte (DPAPI), sur Linux dans le
  trousseau système (sans trousseau : uniquement pendant l'exécution de l'application, vous devrez donc la saisir à nouveau la prochaine fois), sur Android dans le Keystore Android.
  Une clé d'une version antérieure stockée en texte clair est chiffrée la première fois qu'elle est lue.
- **Les fichiers de bruit** sont enregistrés là où vous les enregistrez (il suggère votre dossier Musique).

## Ce que cela touche sur votre PC

### Windows
| | |
|---|---|
| **Lit** | Rien en dehors de ses propres paramètres. |
| **Notes de aGoldenHub** | Pendant l'exécution de l'application, elle vérifie environ deux fois par seconde l'existence de deux petits fichiers de note dans son propre dossier `Settings` : `quit.txt`, laissé par [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) avant de mettre à jour, désinstaller ou fermer l'application, ou par une seconde copie de cette application lorsque vous choisissez **Forcer la fermeture** (la copie ouverte se ferme alors normalement), et `raise.txt`, laissé par aGoldenHub lorsque vous cliquez sur l'application alors qu'elle est déjà ouverte (elle se place au premier plan). L'application supprime la note et ne lit rien à partir de celle-ci ; elle supprime également un fichier résiduel au démarrage. Rien n'est envoyé en ligne. |
| **Écrit** | Le fichier de bruit que vous enregistrez (Windows suggère votre dossier Musique), et `C:\Users\<you>\aGolden\aGoldenNoise\Settings` (paramètres, historique, favoris, vos haut-parleurs, votre clé Claude si vous en ajoutez une, chiffrés). |
| **Modifications de Windows** | Uniquement si vous activez *Démarrer avec Windows* : une entrée dans la liste de démarrage de votre utilisateur (Gestionnaire des tâches → Applications au démarrage), supprimée lorsque vous la désactivez. |
| **Droits administrateur** | Jamais demandés. |

### Linux
| | |
|---|---|
| **Reads** | Rien en dehors de ses propres paramètres. |
| **Writes** | `~/aGolden/aGoldenNoise/Settings` (paramètres, historique, favoris, vos haut-parleurs, votre clé Claude si vous en ajoutez une, chiffré), et le fichier de bruit où vous l'enregistrez (il suggère votre dossier Musique). Lors d'une mise à jour que vous choisissez : le nouveau `.AppImage` est téléchargé à côté de celui que vous exécutez et le remplace. |
| **Changes to your system** | Uniquement si vous activez *Démarrer à la connexion* : un fichier dans `~/.config/autostart`, supprimé lorsque vous le désactivez. |
| **Administrator rights** | Jamais demandé. |

### Android
| | |
|---|---|
| **Lit** | Rien en dehors de ses propres paramètres. |
| **Écrit** | Le fichier de bruit où vous l'enregistrez, et son propre stockage privé. |
| **Permissions** | Internet (vérifications des mises à jour et recherche du haut-parleur) ; installer ses propres mises à jour (Android le demande). |

## Ce qu'il envoie sur Internet

**Par lui-même :** rien. Il ne vérifie les mises à jour que lorsque vous appuyez sur *Vérifier les mises à jour* (Windows et Linux) ou en tirant vers le bas (Android), ou à chaque ouverture si vous activez *Vérifier les mises à jour à l'ouverture de l'application*. Il ne s'installe jamais seul : vous appuyez sur Mettre à jour, à moins que vous n'activiez *Installer immédiatement lorsque j'appuie sur Vérifier les mises à jour* (dans ce cas, une vérification que vous lancez installe ce qu'elle trouve).

- **Sur Windows,** le correcteur orthographique intégré est désactivé, donc aucun dictionnaire orthographique n'est téléchargé à l'ouverture de l'application.

Tout le reste ne se produit que lorsque vous utilisez la fonctionnalité :

- **Vérifications de mise à jour :** `github.com` : où pointe l'adresse du « dernier lancement » de ce dépôt (c'est-à-dire la dernière version), et le lien de téléchargement direct du fichier lorsque vous mettez à jour. GitHub ne prend ni l'un ni l'autre en compte dans sa limite horaire ; s'il indique un jour « trop de requêtes », l'application vous indique le moment de réessayer.
- **Recherche de spécifications (facultatif) :** la marque / le modèle de haut-parleur que vous avez tapé vers `api.anthropic.com` (avec la recherche web de Claude) et votre propre clé API Claude.

- **La carte et la barre aGoldenHub** (Paramètres → aGoldenHub) : la carte affiche l'une des autres applications aGolden publiques, avec un lien vers [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) ; **Afficher la barre aGoldenHub en bas de l'application** (désactivée par défaut) ajoute une barre qui les parcourt. Les deux sont des liens simples : rien n'est chargé ou envoyé tant que vous n'en cliquez pas sur un.

C'est la liste complète des adresses dans le code. Il n'y a pas de compte, pas de publicités, pas d'analyses et pas de serveur de journaux. Une clé API Claude, si vous en ajoutez une, reste sur votre appareil et est envoyée uniquement à `api.anthropic.com` (chaque réponse coûte quelques centimes sur votre propre compte Claude Console).

## Fenêtres contextuelles et fenêtres de commande

Chaque question et message est une fenêtre contextuelle propre à l'application, avec son propre aspect. Une fenêtre de commande n'apparaît que dans deux cas, et une fenêtre contextuelle intégrée l'indique d'abord, avec ce qu'elle fait : lors de l'installation d'une mise à jour (**Mise à jour vers v…**, **Forcer la mise à jour**, ou **Installer immédiatement lorsque je clique sur Vérifier les mises à jour** : l'invite de commande de Windows attend que l'application se ferme, place la nouvelle version à la place de l'ancien .exe, rouvre l'application et se ferme elle-même), et pour **Réinitialiser l'application** / **Désinstaller** dans la Zone de danger (elle termine le travail une fois que l'application a fermé).

**Forcer la fermeture** (proposée lorsque vous ouvrez une deuxième copie alors qu'une autre est déjà ouverte) : si la copie ouverte s'exécute en tant qu'administrateur et que Windows refuse de la fermer, une fenêtre contextuelle l'indique et demande d'abord. Ce n'est qu'après **Oui** que l'application démarre Windows PowerShell une seule fois, sans fenêtre, pour demander à Windows les droits d'administrateur (Windows affiche sa propre question) et ferme cette copie ; rien d'autre n'est exécuté. **Non** laisse tout tel quel.

La question **Quitter … ?** (affichée lorsque **Demander avant de quitter** est activée) comporte une case à cocher **Ne plus demander** : la cocher et appuyer sur **Quitter** désactive **Demander avant de quitter**, et les Paramètres permettent de le réactiver. Aucune autre fenêtre contextuelle n'a une telle case ; la Zone de danger et tout ce qui déplace ou supprime des fichiers demandent à chaque fois.

## Vérifier par vous-même

- **Le code :** tout ce sur quoi l'application fonctionne se trouve dans ce dépôt (`desktop/` et `web/` pour Windows et Linux, `android/` pour Android).
- **Construit par GitHub :** chaque version est créée par GitHub Actions à partir de ce code ([`.github/workflows/build.yml`](.github/workflows/build.yml)), sur les propres machines de GitHub ; rien n'est téléchargé manuellement. Chaque version indique le commit et renvoie vers la construction exacte.
- **Attestations signées :** GitHub signe un enregistrement de la construction qui a créé chaque fichier. Avec l'[GitHub CLI](https://cli.github.com) :

  ```
  gh attestation verify aGoldenNoise.exe -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.apk -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.AppImage -R SirGoldenTaco/agoldennoise-public
  ```

- **SHA-256 et VirusTotal :** chaque version liste le SHA-256 de chaque fichier et renvoie vers l'analyse VirusTotal (environ 70 moteurs antivirus).
- **Pas de serveur de logs :** l'application n'a aucune adresse vers laquelle envoyer des logs ou des rapports.
- **La clé de signature Android** appartient uniquement aux éditions publiques aGolden ; le nom de son certificat ne contient pas de nom de personne (`CN=aGolden public edition`).
- **Compilez-le vous-même :** bifurquez le dépôt et exécutez le workflow *Build apps*, ou sur votre PC :

  Windows (Node.js 22) :

  ```
  cd desktop
  xcopy /E /I ..\web web
  npm install
  npm run dist
  ```

Linux (Node.js 22) :

  ```
  cd desktop
  cp -r ../web web
  npm install
  npm run dist:linux
  ```

Android (JDK 17, Android SDK, Gradle 8.9) :

  ```
  cd android
  gradle :app:assembleRelease
  ```

## Removing it

> ⚠️ **Réinitialiser l'application** et **Désinstaller** sont irréversibles : ils suppriment votre historique, vos favoris, vos haut-parleurs enregistrés, votre clé Claude et ses paramètres. **Les fichiers que vous avez sauvegardés restent** sauf si vous cochez la case ci-dessous.

**Depuis l'application :** Paramètres → **Zone de danger** (rouge foncé, repliée jusqu'à ce que vous l'ouvriez). Appuyez sur un bouton 3 fois, puis l'application
vous demande une fois de plus et affiche exactement ce qui part et ce qui reste ; rien ne se passe tant que vous ne dites pas Oui.

- **Réinitialiser l'application** vide son dossier `Settings` et l'ouvre à nouveau.
- **Désinstaller** supprime ses dossiers `Settings` et `bin`, ses raccourcis et au démarrage avec Windows (Linux : à la connexion), puis vous indique
  où se trouve le .exe (il est également supprimé uniquement s'il se trouve à l'intérieur du dossier de l'application ; sinon, supprimez-le vous-même).
  **Les fichiers de bruit que vous avez créés restent**, sauf si vous cochez **Supprimer également mes fichiers enregistrés (N fichiers, X Mo)** (non cochée par défaut). Un dossier que vous
  avez choisi vous-même reste toujours. Le dossier de l'application ne disparaît que s'il ne contient plus rien.

**Manuellement :**

**Windows :** Fermez-le (également depuis la barre d'état système) et supprimez `aGoldenNoise.exe` où vous l'avez placé, puis `C:\Users\<you>\aGolden\aGoldenNoise`
(son dossier `Files` contient ce que vous avez enregistré : conservez-le si vous le souhaitez). Si vous avez activé *Démarrer avec Windows*, désactivez-le d'abord.

**Linux :** Fermez-le (également depuis la barre d'état système) et supprimez `aGoldenNoise.AppImage`, puis `~/aGolden/aGoldenNoise`. Si vous avez activé *Démarrer à la connexion*,
désactivez-le d'abord (ou supprimez son fichier dans `~/.config/autostart`). Une clé conservée dans votre trousseau système y reste jusqu'à ce que vous la supprimiez
avec l'application de trousseau de votre bureau.

**Android :** Paramètres → Zone de danger → **Désinstaller** (avec la même case : lorsqu'elle est cochée, vos fichiers enregistrés dans
`Documents/aGoldenApps/aGoldenNoise` sont supprimés immédiatement, même si vous annulez ensuite la désinstallation propre d'Android), ou désinstallez-le
comme n'importe quelle application (appuyez longuement sur son icône → Désinstaller) : ses paramètres et ses clés disparaissent avec lui ; les fichiers que vous avez enregistrés dans
`Documents/aGoldenApps/aGoldenNoise` restent.

## Notes

- Windows 10 / 11 (64-bit), Linux (64-bit) et Android 8 ou plus récent.
- Les fichiers WAV longs sont très volumineux (des centaines de Mo par heure) ; le MP3 est beaucoup plus petit.
- L'encodage MP3 utilise lamejs (LGPL, voir `web/lamejs-LICENSE.txt`).
- Un projet personnel, fourni tel quel, sans garantie.
- Vous avez trouvé un bug ? [Ouvrez un problème](../../issues/new/choose) (évitez d'y inclure des informations personnelles). Un problème de sécurité ? Consultez [SECURITY.md](.github/SECURITY.md).

## Ce qui a changé

Voir [CHANGELOG.md](CHANGELOG.md). Chaque version liste également les fichiers modifiés depuis la précédente, avec un lien vers la comparaison ligne par ligne.

## Licence

[MIT](LICENSE).

## À propos

Crée un long fichier de bruit brun, rose ou blanc qui boucle sans interruption ni clic, sur Windows, Linux et Android. Pas de compte, pas de suivi.
