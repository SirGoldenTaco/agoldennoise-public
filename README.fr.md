<!-- source-sha256: 8b0943316bad643dda2b970feefcc512bb8f321c770c57b36afab0e6e2681878 -->
> Cette page a été traduite automatiquement et peut contenir des erreurs. La page en anglais fait foi : [README.md](README.md).

<p align="center"><img src="docs/screenshots/banner.png" alt="aGoldenNoise" width="100%"></p>

# aGoldenNoise

Crée un long fichier de bruit (brun, rose, blanc et plus) qui boucle sans coupure ni clic, sur Windows, Linux et Android. Placez-le sur une clé USB et laissez vos haut-parleurs le lire en boucle.

Gratuit et open source. Les téléchargements sont générés à partir du code de ce dépôt par GitHub, et vous pouvez le vérifier vous-même (voir [Vérifier vous-même](#checking-it-yourself)).

> [!WARNING]
> **Utilisé de manière inappropriée, cela peut endommager vos haut-parleurs.** Des heures de bruit, en particulier le bruit brun avec des basses profondes, un volume élevé ou une coupure basse réglée plus bas que ce que vos haut-parleurs peuvent produire, sollicitent fortement le woofer et l'amplificateur. Ils peuvent surchauffer, grésiller ou être endommagés de manière permanente. Pour rester en sécurité : ajoutez vos haut-parleurs sous **Mes haut-parleurs** et activez *Garder Randomize et Nudge dans les limites sûres pour les haut-parleurs utilisés* (désactivé par défaut), ou, sans haut-parleurs ajoutés, activez *Garder les basses sûres lorsque aucun haut-parleur n'est ajouté* (Paramètres → Haut-parleurs, désactivé par défaut), commencez à un volume faible et arrêtez si vous entendez des grésillements, des vibrations ou des distorsions (laissez-les refroidir avant de rejouer). Les haut-parleurs laissés en lecture pendant des heures doivent être placés dans un endroit ouvert et aéré. Vous êtes responsable du volume et des réglages que vous choisissez.

## Langues

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 langues : English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 and 繁體中文. Toutes sauf l'anglais ont été traduites avec un modèle IA local puis
vérifiées : quelques lignes peuvent rester en anglais ou sembler un peu rigides. Les corrections sont les bienvenues (ouvrez un problème).

L'application s'ouvre dans la langue de votre appareil si elle est disponible, sinon en anglais. **Paramètres → Language** permet de la modifier à tout moment : un menu repliable, avec une boîte de recherche, chaque langue écrite dans sa propre langue. Tout le texte est dans l'application elle-même (`web/lang/`) : rien n'est traduit en ligne et rien n'est téléchargé.

## Remerciements spéciaux

- **Leyley** ([@ThatGirlLeyley](https://github.com/ThatGirlLeyley)): cerveau humain, tests et idées
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)): cerveau humain, tests et idées
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)): cerveau humain, tests et idées
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)): cerveau humain, tests et idées

## Aperçu

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-make-dark.png"><img src="docs/screenshots/noise-make-dark.png" width="420" alt="Créer un son"></a><br><b>Créer un son</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-make-light.png"><img src="docs/screenshots/noise-make-light.png" width="420" alt="Thème clair"></a><br><b>Thème clair</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/noise-settings-dark.png"><img src="docs/screenshots/noise-settings-dark.png" width="420" alt="Paramètres"></a><br><b>Paramètres</b></td><td align="center" valign="top"><a href="docs/screenshots/noise-phone-amoled.png"><img src="docs/screenshots/noise-phone-amoled.png" width="220" alt="Sur Android (AMOLED)"></a><br><b>Sur Android (AMOLED)</b></td></tr>
</table>

<sub>Les captures d'écran sont l'interface propre de l'application, générée à partir de ce code (le petit libellé *Web* / *Android* à côté de son nom indique le mode d'aperçu dans lequel elles ont été prises).</sub>

## Premier lancement

La première fois que vous l'ouvrez (et une fois après une mise à jour), une courte **Start setup** parcourt chaque réglage, un écran à la fois. Rien ne change à moins que vous ne le modifiiez ; **Skip the start setup** laisse tout en l'état, et Paramètres → Start setup → **Run the start setup again** l'affiche à nouveau. **Ask before quitting** (Paramètres, désactivé) fait en sorte que X et Quit demandent d'abord confirmation.

## Ce qu'il fait

- **Sept sons :** Profond, Brun, Rose, Gris, Blanc, Bleu et Violet, avec un curseur *Couleur* (dB par octave).
- **Texture et forme :** Lisse, Plat, Velouté ou Crépitement avec *Densité* ; raideur et caractère du filtre.
- **🎲 Aléatoire, 〰 Ajustement, Réinitialiser :** et verrouiller n'importe quel réglage (clic droit / appui long) pour que l'Aléatoire ne le touche pas ; **▶ Écouter** un aperçu.
- **Codes sonores :** chaque son a un code comme `AGN1-…` : copiez-le pour le conserver ou le partager, collez-en un pour récupérer ses réglages. Le fichier d'un son personnalisé porte le nom de son code.
- **Historique :** avec des favoris ★.
- **▶ Lecture depuis l'application :** l'onglet Lecture joue le son actuel sans fichier et continue de jouer dans la zone de notification : volume, ⛶ Plein écran et un minuteur de veille qui atténue progressivement. **Lecture programmée, tous les jours** (désactivé) : d'une heure à une autre ; l'application doit être en cours d'exécution (la zone de notification compte), rien n'est installé dans Windows pour la réveiller. **Note de refroidissement** (désactivé) : après 3 à 5 heures sans arrêt, elle suggère une pause de 15 minutes, et n'arrête jamais le son d'elle-même.
- **Mélanger un deuxième son** avec son niveau, et **🔁 Entendre la couture de la boucle** (les 3 dernières secondes directement dans les 3 premières) avant de créer un fichier.
- **💾 Enregistrer sur clé USB :** choisissez votre clé USB une fois ; après cela, le fichier va directement dessus, sans sélecteur de fichiers (l'application l'indique quand elle n'est pas branchée).
- **Toute longueur, sans couture :** 1, 8, 10, 12 ou 24 heures ou votre propre longueur, en MP3, MP3 haute qualité ou WAV.
- **Mes haut-parleurs (facultatif) :** ajoutez les vôtres manuellement ou consultez leurs spécifications (✨ Consulter les spécifications : une IA capable de rechercher sur le web, Claude avec votre propre clé) ; *Rendre sûr* maintient Aléatoire et Ajustement dans les limites sûres pour eux.
- **✨ IA (facultatif, désactivé : Paramètres → IA/Internet démarre sur Désactivé).** ✨ Consulter les spécifications nécessite une IA capable de rechercher sur le web (Claude). C'est à vous de choisir qui répond : **Claude** (votre propre clé, `api.anthropic.com`), **OpenRouter** (votre propre clé, `openrouter.ai` ; les modèles gratuits sont exécutés par des fournisseurs qui peuvent conserver ce que vous envoyez, et la carte l'indique), **Autre service** (n'importe quelle adresse et clé compatibles OpenAI que vous saisissez) ou **Sur cet ordinateur** (Ollama sur `127.0.0.1:11434` : rien ne quitte votre ordinateur). Chaque carte indique où cela va et ce qui est envoyé.
- **L'IA reste invisible jusqu'à ce que vous la vouliez.** Paramètres → **Afficher les fonctions d'IA** démarre sur désactivé : jusqu'à ce que vous l'activiez, rien sur l'IA n'apparaît nulle part dans l'application, tous les réglages IA sont désactivés, et rien n'est jamais envoyé à une IA.
- **Garder les basses sûres quand aucun haut-parleur n'est ajouté (facultatif, désactivé) :** Paramètres → Haut-parleurs. Pendant qu'il est activé et qu'aucun haut-parleur n'est utilisé, l'aperçu et le fichier coupent les basses les plus profondes en dessous de 40 Hz (une ligne sous **Créer le fichier** l'indique) ; votre propre réglage de Coupe basse n'est pas modifié. En dessous de ce que les haut-parleurs peuvent jouer, les basses les plus profondes ne font aucun son et ne font que bouger et chauffer le woofer.
- **Sauvegarde (facultatif, désactivé) :** des copies des réglages de cette application dans les emplacements que vous choisissez : un dossier (les dossiers OneDrive, Google Drive et Dropbox fonctionnent aussi), une clé USB, ou WebDAV / Nextcloud (une adresse que vous saisissez). Vos clés vont dans une copie uniquement lorsque vous la verrouillez avec un mot de passe (AES-256-GCM).
- **Paramètres → Journaux :** l'application conserve une courte liste de ses propres erreurs uniquement sur cet ordinateur (`Settings\logs\errors.txt`, au maximum 512 Ko) ; rien n'est envoyé. **Exporter mes journaux** enregistre une copie avec votre nom d'utilisateur, le nom de cet ordinateur, votre dossier personnel, vos adresses e-mail et internet et vos clés retirées, et l'affiche avant que vous ne l'enregistriiez.
- **Mises à jour :** *Vérifier les mises à jour* (Paramètres → Mises à jour ; Android : tirer vers le bas). *Vérifier les mises à jour au démarrage de l'application* est facultatif. *Installer immédiatement quand j'appuie sur Vérifier les mises à jour* (Paramètres → Mises à jour, désactivé) installe une version qu'une vérification que vous avez lancée trouve.
- **Votre apparence :** thèmes Clair, Sombre et AMOLED, taille du texte, animations, options de la zone de notification et *Démarrer avec Windows* (Linux : *Démarrer quand je me connecte*), tous désactivés. Sur Linux, l'icône de la zone de notification nécessite le support AppIndicator (sur GNOME, une extension).

**Tout est désactivé au départ.** Chaque interrupteur dans Paramètres est désactivé la première fois que vous ouvrez l'application, et l'application ne passe pas en ligne tant que vous n'avez pas appuyé sur quelque chose. Le thème suit le réglage clair / sombre de votre appareil jusqu'à ce que vous en choisissiez un.
Les limites du haut-parleur (*Garder Randomize et Nudge dans les limites sûres pour les haut-parleurs utilisés*), *Garder les basses sûres lorsqu'aucun haut-parleur n'est ajouté* et chaque verrouillage par haut-parleur sont également désactivés au départ.

## Télécharger et exécuter

### Windows 10 / 11 (64-bit)
1. Téléchargez **`aGoldenNoise.exe`** depuis la [dernière version](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Lancez-le. Rien à installer.
3. Le fichier n'est pas signé numériquement (ce qui coûte de l'argent chaque année), il est donc possible que Windows affiche *"Windows a protégé votre PC"* : cliquez sur **Plus d'informations → Exécuter quand même**. Pour vous assurer que le fichier est bien compilé à partir de ce code, consultez [Vérification par vos soins](#checking-it-yourself).

### Linux (64-bit)
1. Téléchargez **`aGoldenNoise.AppImage`** depuis la [dernière version](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest).
2. Rendez-le exécutable : clic droit → Propriétés → *Autoriser l'exécution du fichier en tant que programme*, ou `chmod +x aGoldenNoise.AppImage`.
3. Ouvrez-le. Rien à installer, aucun droit d'administrateur requis. S'il ne s'ouvre pas, lancez-le depuis un terminal pour voir pourquoi ; certains systèmes ont besoin de FUSE 2 pour les AppImages (Ubuntu 24.04 ou plus récent : `sudo apt install libfuse2t64`).

### Android 8 ou plus récent
1. Téléchargez **`aGoldenNoise.apk`** depuis la [dernière version](https://github.com/SirGoldenTaco/agoldennoise-public/releases/latest) sur votre téléphone.
2. Ouvrez-le et autorisez votre navigateur à installer des applications lorsque Android le demande.
3. Installez. Les mises à jour proviennent uniquement de ce dépôt.

Ou installez-le depuis [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), qui installe et met à jour chaque application aGolden.

Le .exe et l'AppImage s'exécutent depuis n'importe quel dossier où vous les placez, et vous pouvez les déplacer à tout moment : ce que l'application conserve se trouve dans
son propre dossier (voir [Où elle conserve les choses](#where-it-keeps-things)), jamais à côté.

## Où l'application range les choses

- **Windows :** tout ce que l'application conserve se trouve dans un seul dossier de votre propre compte Windows, `C:\Users\<you>\aGolden\aGoldenNoise` :
  `Settings` (ses réglages, l'historique, les favoris, vos haut-parleurs, vos clés IA si vous en ajoutez, la clé USB vers laquelle Save to USB écrit (`usb.json`), sa liste d'erreurs (`logs`) et les copies de sauvegarde conservées sur cet ordinateur) et, si l'application a besoin d'un programme d'assistance, `bin` (vérifié par rapport à son
  SHA-256 avant chaque démarrage ; rien n'est exécuté depuis un dossier temporaire). Seul votre compte peut l'ouvrir, donc chaque compte
  sur un PC partagé a le sien.
- **Linux :** idem, dans `~/aGolden/aGoldenNoise`.
- **Android :** les réglages et les clés restent dans l'application ; un fichier de bruit va là où vous l'enregistrez.
- **Le .exe (ou AppImage) peut se trouver dans n'importe quel dossier** et vous pouvez le déplacer à tout moment : rien ne dépend de son emplacement. Il ne
  se déplace jamais tout seul.
- **En provenance d'une version antérieure :** ses réglages sont déplacés ici une fois depuis `%APPDATA%\aGoldenNoise` (Linux `~/.config/aGoldenNoise`) ;
  l'ancien dossier est supprimé uniquement après vérification de la copie. Un dossier de fichiers utilisé par une version antérieure qui contient encore
  des fichiers continue d'être utilisé (rien ne se déplace tout seul).
- **Les clés (vos clés IA) sont conservées chiffrées :** sur Windows avec la protection propre à Windows pour votre compte (DPAPI), sur Linux dans le
  trousseau de clés système (sans trousseau de clés : uniquement pendant que l'application est en cours d'exécution, donc vous devez la saisir à nouveau la prochaine fois), sur Android dans le Android Keystore.
  Une clé conservée en texte brut par une version antérieure est chiffrée lors de sa première lecture.
- **Les fichiers de bruit** vont là où vous les enregistrez (l'application suggère votre dossier Musique).

## Ce qu'il modifie sur votre PC

### Windows
| | |
|---|---|
| **Reads** | Rien en dehors de ses propres réglages. |
| **Notes from aGoldenHub** | Pendant que l'application est en cours d'exécution, elle recherche environ deux fois par seconde deux petits fichiers de notes dans son propre dossier `Settings` : `quit.txt`, laissé par [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) avant de mettre à jour, de désinstaller ou de fermer l'application, ou par une seconde copie de cette application lorsque vous choisissez sa **Force close** (la copie ouverte quitte alors de manière normale), et `raise.txt`, laissé par aGoldenHub lorsque vous cliquez sur l'application là-bas alors qu'elle est déjà ouverte (elle passe au premier plan). L'application supprime la note et ne lit rien dedans ; elle supprime également un fichier résiduel au démarrage. Rien n'est envoyé en ligne. |
| **Writes** | Le fichier de bruit où vous l'enregistrez (Windows suggère votre dossier Musique), et `C:\Users\<you>\aGolden\aGoldenNoise\Settings` (réglages, historique, favoris, vos haut-parleurs, votre clé Claude si vous en ajoutez une, chiffrée). |
| **Entrée du menu Démarrer** | Windows en reçoit une pour l'application la première fois qu'elle affiche un avis. À chaque démarrage, l'application vérifie que cette entrée (et une copie épinglée à la barre des tâches) ouvre le `.exe` que vous gardez, pour que son icône et l'entrée fonctionnent encore après une mise à jour. Rien d'autre dans le menu Démarrer n'est touché. |
| **Changes to Windows** | Uniquement si vous activez *Start with Windows* : une entrée dans la liste de démarrage de votre utilisateur (Gestionnaire des tâches → Applications de démarrage), supprimée lorsque vous la désactivez. |
| **Administrator rights** | Jamais demandées. |

### Linux
| | |
|---|---|
| **Reads** | Rien en dehors de ses propres réglages. |
| **Writes** | `~/aGolden/aGoldenNoise/Settings` (réglages, historique, favoris, vos haut-parleurs, votre clé Claude si vous en ajoutez une, chiffrés), et le fichier de bruit où vous l'enregistrez (il suggère votre dossier Musique). Pendant l'installation d'une mise à jour que vous avez choisie : le nouveau `.AppImage` est téléchargé à côté de celui que vous exécutez et renommé par-dessus. |
| **Changes to your system** | Uniquement si vous activez *Start when I sign in* : un fichier dans `~/.config/autostart`, supprimé lorsque vous le désactivez. |
| **Administrator rights** | Jamais demandées. |

### Android
| | |
|---|---|
| **Lecture** | Rien en dehors de ses propres paramètres. |
| **Écriture** | Le fichier de bruit où vous l'enregistrez, et son stockage privé. Seulement si la sauvegarde est activée : des copies de ses paramètres dans le dossier que vous choisissez. |
| **Autorisations** | Internet (vérifications de mises à jour et recherche du haut-parleur) ; installation de ses propres mises à jour (Android demande). |

## Ce qu'il envoie sur Internet

**De lui-même :** rien. Il ne vérifie les mises à jour que lorsque vous appuyez sur *Vérifier les mises à jour* (Windows et Linux) ou que vous tirez vers le bas (Android), ou à chaque ouverture si vous activez *Vérifier les mises à jour au démarrage de l'application*. Il ne s'installe jamais tout seul : vous appuyez sur Mettre à jour, sauf si vous activez *Installer immédiatement lorsque j'appuie sur Vérifier les mises à jour* (dans ce cas, une vérification que vous lancez installe ce qu'elle trouve).

- **Sur Windows,** le correcteur orthographique intégré est désactivé, donc aucun dictionnaire d'orthographe n'est téléchargé à l'ouverture de l'application.

Tout le reste ne se produit que lorsque vous utilisez la fonctionnalité :

- **Vérifications de mise à jour :** `github.com` : l'adresse de la « dernière version » de ce dépôt (c'est-à-dire la version la plus récente), et le lien de téléchargement direct du fichier lors de la mise à jour. GitHub ne compte ni l'un ni l'autre dans sa limite horaire ; s'il indique un jour « trop de requêtes », l'application vous indique l'heure à laquelle réessayer.
- **Consulter les spécifications (facultatif) :** la marque / le modèle du haut-parleur que vous avez saisi vers `api.anthropic.com` (avec la recherche web de Claude) et votre propre clé API Claude.
- **✨ IA, lorsque vous l'utilisez :** ce que le bouton ✨ indique comme étant envoyé part vers l'IA que vous avez choisie : `api.anthropic.com` (Claude), `openrouter.ai` (OpenRouter), l'adresse que vous avez saisie (Autre service), ou nulle part en dehors de cet ordinateur (Sur cet ordinateur, `127.0.0.1:11434`). **Tester** et **Actualiser** demandent à ce service sa liste de modèles.
- **Sauvegarde vers WebDAV / Nextcloud (uniquement si vous ajoutez cet emplacement) :** la copie des réglages part vers l'adresse que vous avez saisie, avec le nom d'utilisateur et le mot de passe d'application que vous avez fournis.

- **La carte et la barre aGoldenHub** (Paramètres → aGoldenHub) : la carte affiche l'une des autres applications publiques aGolden, avec un lien vers
  [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) ; **Afficher la barre aGoldenHub en bas de l'application** (désactivée au départ) ajoute une barre qui parcourt ces applications. Les deux sont
  de simples liens : rien n'est chargé ni envoyé tant que vous n'avez pas cliqué sur l'un d'eux.

C'est la liste complète des adresses dans le code, avec celles que vous saisissez vous-même. Il n'y a pas de compte, pas de publicité, pas d'analyse et pas de serveur de journalisation. Une clé IA, si vous en ajoutez une, reste sur votre appareil et ne part que vers le service auquel elle appartient (une réponse de Claude coûte quelques centimes sur votre propre compte Claude Console).

## Fenêtres contextuelles et fenêtres de commande

Chaque question et message est une fenêtre contextuelle propre à l'application, avec son propre style. Une fenêtre de commande n'apparaît que dans deux cas, et une fenêtre contextuelle de l'application l'indique d'abord, en précisant ce qu'elle fait : pendant l'installation d'une mise à jour (**Update to v…**, **Force update**, ou **Install right away when I press Check for updates** : l'invite de commandes de Windows attend que l'application se ferme, remplace l'ancien .exe par la nouvelle version, rouvre l'application puis se ferme elle-même), et pour **Reset the app** / **Uninstall** dans la zone Danger (elle termine le travail une fois que l'application est fermée).

**Force close** (proposé lorsque vous ouvrez une deuxième copie alors qu'une est déjà ouverte) : si la copie ouverte s'exécute en tant qu'administrateur et que Windows refuse de la fermer, une fenêtre contextuelle l'indique et demande d'abord. Ce n'est qu'après **Yes** que l'application lance Windows PowerShell une seule fois, sans fenêtre, pour demander à Windows les droits d'administrateur (Windows affiche sa propre question) et fermer cette copie ; rien d'autre n'est exécuté. **No** laisse tout en l'état.

La question **Quit …?** (affichée lorsque **Ask before quitting** est activé) comporte une case **Don't ask again** : en la cochant et en appuyant sur **Quit**, **Ask before quitting** est désactivé, et Paramètres le réactive. Aucune autre fenêtre contextuelle n'a de telle case ; la zone Danger et tout ce qui déplace ou supprime des fichiers demandent à chaque fois.

## Vérification par vos soins

- **Le code :** tout ce que l'exécute l'application se trouve dans ce dépôt (`desktop/` et `web/` pour Windows et Linux, `android/` pour Android).
- **Construit par GitHub :** chaque publication est générée par GitHub Actions à partir de ce code ([`.github/workflows/build.yml`](.github/workflows/build.yml)), sur les machines de GitHub ; rien n'est téléversé manuellement. Chaque publication indique le commit et fournit un lien vers la compilation exacte.
- **Attestations signées :** GitHub signe un enregistrement indiquant quelle compilation a généré chaque fichier. Avec le [GitHub CLI](https://cli.github.com) :

  ```
  gh attestation verify aGoldenNoise.exe -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.apk -R SirGoldenTaco/agoldennoise-public
  gh attestation verify aGoldenNoise.AppImage -R SirGoldenTaco/agoldennoise-public
  ```

- **SHA-256 and VirusTotal :** chaque version répertorie le SHA-256 de chaque fichier et lie à son analyse VirusTotal (environ 70 moteurs antivirus).
- **Aucun serveur de journaux :** l'application n'a pas d'adresse vers laquelle envoyer des journaux ou des rapports.
- **La clé de signature Android** appartient uniquement aux éditions publiques d'aGolden ; son certificat ne mentionne aucune personne (`CN=aGolden public edition`).
- **Construisez-le vous-même :** forkez le dépôt et exécutez le workflow *Build apps*, ou sur votre PC :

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

## Le supprimer

> ⚠️ **Réinitialiser** et **Désinstaller** ne peuvent pas être annulés : ils suppriment votre historique, vos favoris, vos orateurs enregistrés, votre clé Claude et ses réglages. **Les fichiers que vous avez enregistrés restent** sauf si vous cochez la case ci-dessous.

**Depuis l'application :** Paramètres → **Zone de danger** (rouge foncé, repliée jusqu'à ce que vous l'ouvriez). Appuyez sur un bouton 3 fois, puis l'application
demande une dernière fois et montre exactement ce qui part et ce qui reste ; rien ne se passe si vous ne dites pas Oui.

- **Réinitialiser** vide son dossier `Settings` et le rouvre.
- **Désinstaller** supprime ses dossiers `Settings` et `bin`, ses raccourcis et son démarrage avec Windows (Linux : à la connexion), puis vous indique
  où se trouve le .exe (il est également supprimé uniquement s'il se trouve dans le dossier de l'application ; sinon, supprimez-le vous-même).
  **Les fichiers Bruit que vous avez créés restent**, sauf si vous cochez **Supprimer également mes fichiers enregistrés (N fichiers, X Mo)** (décochée par défaut). Un dossier que
  vous avez choisi vous-même reste toujours. Le dossier de l'application est supprimé uniquement s'il ne reste rien dedans.

**Manuellement :**

**Windows :** Fermez-le (également depuis la zone de notification) et supprimez `aGoldenNoise.exe` où que vous l'ayez placé, puis `C:\Users\<vous>\aGolden\aGoldenNoise`
(son dossier `Files` contient ce que vous avez enregistré : gardez-le si vous le souhaitez). Si vous avez activé *Démarrer avec Windows*, désactivez-le d'abord.

**Linux :** Fermez-le (également depuis la zone de notification) et supprimez `aGoldenNoise.AppImage`, puis `~/aGolden/aGoldenNoise`. Si vous avez activé *Démarrer à la connexion*,
désactivez-le d'abord (ou supprimez son fichier dans `~/.config/autostart`). Une clé conservée dans votre trousseau système y reste jusqu'à ce que vous la supprimiez
avec l'application de trousseau de votre bureau.

**Android :** Paramètres → Zone de danger → **Désinstaller** (avec la même case : lorsqu'elle est cochée, vos fichiers enregistrés dans
`Documents/aGoldenApps/aGoldenNoise` sont supprimés immédiatement, même si vous annulez ensuite la désinstallation d'Android), ou désinstallez-le
comme n'importe quelle application (appui long sur son icône → Désinstaller) : ses réglages et clés partent avec ; les fichiers que vous avez enregistrés dans
`Documents/aGoldenApps/aGoldenNoise` restent.

## Notes

- Windows 10 / 11 (64-bit), Linux (64-bit) et Android 8 ou plus récent.
- Les fichiers WAV longs sont très volumineux (des centaines de Mo par heure) ; le MP3 est beaucoup plus petit.
- L'encodage MP3 utilise lamejs (LGPL, voir `web/lamejs-LICENSE.txt`).
- Un projet de loisir, fourni en l'état, sans garantie.
- Vous avez trouvé un bug ? [Ouvrir un ticket](../../issues/new/choose) (ne pas y inclure de détails personnels). Un problème de sécurité ? Voir [SECURITY.md](.github/SECURITY.md). Dans l'app : **Paramètres → Proposer une idée ou signaler un bug** (ouvre cette page ; l'app elle-même n'envoie rien).

## Ce qui a changé

Voir [CHANGELOG.md](CHANGELOG.md). Chaque version énumère également les fichiers modifiés depuis la version précédente, avec un lien vers la comparaison ligne par ligne.

## Licence

[MIT](LICENSE).

## À propos

Crée un long fichier de bruit brun, rose ou blanc qui boucle sans aucune coupure ni clic, sur Windows, Linux et Android. Aucun compte, aucun suivi.
