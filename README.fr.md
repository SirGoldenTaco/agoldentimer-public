<!-- source-sha256: 79ae1c043eba983b9857cd87f9ee4b29e338df66091367e6360342478c11bf40 -->
> Cette page a été traduite automatiquement et peut contenir des erreurs. La page en anglais fait foi : [README.md](README.md).

# aGoldenTimer

Minuteurs, alarmes, un minuteur aléatoire, pile ou face et dés, sur Windows, Linux et Android. Tout reste sur votre appareil.

Gratuit et open source. Les téléchargements sont construits à partir du code de ce dépôt par GitHub, et vous pouvez le vérifier vous-même (voir [Vérifier par vous-même](#checking-it-yourself)).

## Languages

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 langues : English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 et 繁體中文. Toutes sauf l'anglais ont été traduites avec un modèle d'IA local puis
vérifiées : quelques lignes peuvent rester en anglais ou paraître un peu rigides. Les corrections sont les bienvenues (ouvrez un problème).

L'application s'ouvre dans la langue de votre appareil si elle l'a, en anglais sinon. **Settings → Language** permet de la modifier à tout
moment : un menu que vous pouvez replier, avec une barre de recherche, chaque langue écrite dans son propre nom. Chaque texte est dans l'application elle-même (`app/src/main/assets/lang/`) : rien n'est traduit en ligne et rien n'est téléchargé.

## Remerciements

- **Leyley** ([@blankedblaze-a11y](https://github.com/blankedblaze-a11y)) : cerveau humain, tests et idées
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)) : cerveau humain, tests et idées
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)) : cerveau humain, tests et idées
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)) : cerveau humain, tests et idées

## Aperçu

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-coin-dark.png"><img src="docs/screenshots/timer-coin-dark.png" width="420" alt="Coin, dice and random timer"></a><br><b>Pile ou face, dés et minuteur aléatoire</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-timers-light.png"><img src="docs/screenshots/timer-timers-light.png" width="420" alt="Timers and log"></a><br><b>Minuteurs et journal</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-settings-dark.png"><img src="docs/screenshots/timer-settings-dark.png" width="420" alt="Settings (every option)"></a><br><b>Paramètres (toutes les options)</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-phone-amoled.png"><img src="docs/screenshots/timer-phone-amoled.png" width="220" alt="On Android (AMOLED)"></a><br><b>Sur Android (AMOLED)</b></td></tr>
</table>

<sub>Les captures d'écran sont l'interface propre de l'application, générées à partir de ce code (le petit label *Web* / *Android* à côté de son nom indique le mode de prévisualisation dans lequel elles ont été prises).</sub>

## Premier démarrage

La première fois que vous l'ouvrez (et une fois après une mise à jour), un bref **Assistant de configuration initiale** passe en revue chaque paramètre, écran par écran. Rien ne change sauf si vous le modifiez ; **Ignorer l'assistant de configuration initiale** laisse tout tel quel, et Paramètres → Assistant de configuration initiale → **Relancer l'assistant de configuration initiale** l'affiche à nouveau. **Demander avant de quitter** (Paramètres, désactivé) affiche une demande avant de fermer la fenêtre.

## Ce que ça fait

- **Pile ou face et dés:** de d3 à d20 : appelez pile ou face, *Meilleur de 3*, un son de pièce intégré ou le vôtre, statistiques et les 10 derniers lancers et jets.
- **Minuteur aléatoire:** se déclenche entre une durée minimale et maximale (plages rapides : 5–20 s, 30 s–3 min, 1–10 min, 10–30 min). Optionnel : garder la durée secrète, répétition automatique, le démarrer lorsque vous gagnez un pile ou face ou un jet.
- **Minuteurs:** plusieurs à la fois, préréglages (pauses, déjeuner, aléatoire, personnalisé), catégories et notes ; *Enregistrer comme préréglage* pour vos propres réglages.
- **Alarmes:** par heure et jour de la semaine ; elles sonnent même lorsque l'application est fermée.
- **Journal des minuteurs:** tout ce que vous avez chronométré, regroupé par jour, avec recherche, catégories, une archive, *Copier au format CSV* et un graphique *Temps par catégorie*.
- **Quand le temps est écoulé:** faire clignoter l'écran, apparaître en surimpression, vibration uniquement, vos propres sons d'alarme (dans l'ordre ou aléatoirement), volume de l'alarme.
- **Pendant qu'un minuteur est en cours:** maintenir l'écran allumé, options de la barre d'état système (Windows et Linux) ; rouvrir l'application si elle est fermée, une bulle flottante et un widget d'écran d'accueil (Android uniquement : ces options ne s'affichent pas sur un PC).
- **Clavier:** **Espace** lance un pile ou face ou un jet, **Entrée** démarre / arrête le minuteur.
- **Mises à jour:** *Vérifier les mises à jour* (Windows) ou glisser vers le bas (Android). Lorsqu'une mise à jour est trouvée : **Installer maintenant** ou **Plus tard** ; rien ne se télécharge sans clic. *Vérifier les mises à jour au démarrage de l'application* et *Installer les mises à jour automatiquement* sont optionnels (désactivés) : avec les deux activés, une mise à jour trouvée au démarrage de l'application est installée sans appuyer sur un bouton. *Installer immédiatement lorsque je clique sur Vérifier les mises à jour* (Paramètres → Mises à jour, désactivé) installe une version qu'une vérification que vous avez lancée trouve.
- **Démarrer avec Windows** (Linux : *Démarrer lorsque je me connecte*, optionnel, désactivé) : s'ouvre en mode caché lorsque vous vous connectez.
- **Votre apparence:** Thèmes clair, sombre et AMOLED, taille du texte.
- **Le son de la pièce:** "Coin Flip" par EricsSoundschmiede sur [Freesound](https://freesound.org/people/EricsSoundschmiede/sounds/709261/), CC0 (domaine public) ; voir [SOUND-LICENSE.txt](SOUND-LICENSE.txt). Intégré à l'application.

**Tout démarre désactivé.** Chaque interrupteur dans les Paramètres est désactivé la première fois que vous ouvrez l'application, et l'application ne se connecte pas tant que vous n'avez pas cliqué sur quelque chose. Le thème suit le réglage clair / sombre de votre appareil jusqu'à ce que vous en choisissiez un.

## Télécharger et exécuter

### Windows 10 / 11 (64-bit)
1. Téléchargez **`aGoldenTimer.exe`** depuis la [dernière version](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Exécutez-le. Aucune installation nécessaire.
3. Le fichier n’est pas signé numériquement (cela coûte de l’argent chaque année), donc Windows peut afficher *"Windows a protégé votre PC"* : cliquez sur **Plus d’informations → Exécuter quand même**. Pour vous assurer que le fichier est bien compilé à partir de ce code, consultez [Vérification par vous-même](#checking-it-yourself).

### Linux (64-bit)
1. Téléchargez **`aGoldenTimer.AppImage`** depuis la [dernière version](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Rendez-le exécutable : clic droit → Propriétés → *Autoriser l'exécution du fichier comme programme*, ou `chmod +x aGoldenTimer.AppImage`.
3. Ouvrez-le. Rien à installer, aucun droit d'administrateur requis. S'il ne s'ouvre pas, lancez-le depuis un terminal pour voir pourquoi ; certains systèmes nécessitent FUSE 2 pour les AppImages (Ubuntu 24.04 ou plus récent : `sudo apt install libfuse2t64`).

### Android 7 ou plus récent
1. Téléchargez **`aGoldenTimer.apk`** depuis la [dernière version](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) sur votre téléphone.
2. Ouvrez-le et autorisez votre navigateur à installer des applications lorsque Android vous le demande.
3. Installez. Les mises à jour proviennent uniquement de ce dépôt.

Ou installez-le depuis [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), qui installe et met à jour toutes les applications aGolden.

Le fichier .exe et l'AppImage s'exécutent depuis n'importe quel dossier où vous les placez, et vous pouvez les déplacer à tout moment : ce que l'application conserve est dans
son propre dossier (voir [Where it keeps things](#where-it-keeps-things)), jamais à côté.

## Où il stocke les données

- **Windows:** tout ce que l'application conserve se trouve dans un seul dossier de votre compte Windows, `C:\Users\<you>\aGolden\aGoldenTimer` :
  `Settings` (vos minuteurs, alarmes, journal et paramètres), `Files` (ce que vous enregistrez) et, si l'application a besoin d'un programme d'assistance, `bin` (vérifié par son
  SHA-256 avant chaque démarrage ; rien n'est exécuté depuis un dossier temporaire). Seul votre compte peut y accéder, donc chaque compte
  sur un PC partagé a le sien.
- **Linux:** la même chose, dans `~/aGolden/aGoldenTimer`.
- **Android:** les minuteurs et les paramètres restent à l'intérieur de l'application ; les fichiers que vous enregistrez sont placés dans `Documents/aGoldenApps/aGoldenTimer`.
- **Le .exe (ou AppImage) peut se trouver dans n'importe quel dossier** et vous pouvez le déplacer à tout moment : rien ne dépend de son emplacement. Il ne se déplace jamais
  tout seul.

### Vous venez d'une version antérieure (1.3 ou plus ancienne) sur un ordinateur

La version précédente gardait ses données ailleurs. La première fois que cette version s'ouvre, elle copie vos minuteurs, votre journal et
vos réglages depuis cet endroit, et laisse l'ancien dossier exactement tel quel :

- **Windows:** `%APPDATA%\aGoldenTimer.exe` (tape that in the File Explorer address bar).
- **Linux:** `~/.local/share/aGoldenTimer`.

Une fois que la nouvelle version affiche vos minuteurs et votre journal, cet ancien dossier n'est plus utilisé et peut être supprimé. Le téléchargement est
plus gros qu'avant (l'application tourne maintenant dans la même enveloppe que les autres applications aGolden).

## Ce que cela touche sur votre PC

### Windows
| | |
|---|---|
| **Reads** | Uniquement ses propres données, et les fichiers audio que vous choisissez pour les alarmes. |
| **Notes from aGoldenHub** | Pendant l'exécution de l'application, elle recherche environ deux fois par seconde deux petits fichiers de note dans son propre dossier `Settings` : `quit.txt`, laissé par [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) avant de mettre à jour, de désinstaller ou de fermer l'application, ou par une deuxième copie de cette application lorsque vous choisissez son option **Force close** (la copie ouverte se ferme alors normalement), et `raise.txt`, laissé par aGoldenHub lorsque vous cliquez sur l'application dans aGoldenHub alors qu'elle est déjà ouverte (elle se place au premier plan). L'application supprime la note et ne lit rien de son contenu ; elle supprime également un fichier résiduel au démarrage. Rien n'est envoyé en ligne. |
| **Writes** | `C:\Users\<you>\aGolden\aGoldenTimer\Settings` (timers, alarms, log, settings) et `Files` à côté (ce que vous enregistrez). Pendant une mise à jour que vous choisissez : le nouveau `.exe` à côté de l'ancien, échangé en place par l'invite de commandes de Windows (voir [Pop-ups and command windows](#pop-ups-and-command-windows)). |
| **Changes to Windows** | Uniquement si vous activez *Start with Windows* : une entrée dans la liste de démarrage de votre utilisateur (Gestionnaire des tâches → Applications au démarrage), supprimée lorsque vous la désactivez. |
| **Administrator rights** | Jamais demandé. |

### Linux
| | |
|---|---|
| **Reads** | Uniquement ses propres données, et les fichiers audio que vous choisissez pour les alarmes. |
| **Writes** | `~/aGolden/aGoldenTimer/Settings` (minuteries, alarmes, journal, paramètres) et `Files` à côté. Lors d'une mise à jour que vous choisissez : le nouveau `.AppImage` est installé à côté de l'ancien, puis remplacé. |
| **Changes to your system** | Uniquement si vous activez *Démarrer à la connexion* : un fichier dans `~/.config/autostart`, supprimé lorsque vous le désactivez. |
| **Administrator rights** | Jamais demandé. |

### Android
| | |
|---|---|
| **Lit** | Uniquement ses propres données, et les fichiers audio que vous sélectionnez. |
| **Écrit** | Son propre stockage privé ; les fichiers que vous enregistrez dans `Documents/aGoldenApps/aGoldenTimer`. |
| **Permissions** | Internet ; un service au premier plan et les notifications (minuteurs et alarmes en cours d’exécution) ; alarmes exactes ; l’alarme en plein écran ; affichage au-dessus des autres applications (bulle flottante, *Afficher au-dessus*); vibration ; s’exécute au démarrage (récupère vos alarmes après un redémarrage) ; installe ses propres mises à jour (Android vous le demande). |
| **Root (facultatif)** | Uniquement si vous le permettez : rouvre l’application après le redémarrage du téléphone, ou si elle a été fermée pendant l’exécution d’un minuteur (`am start`). |

## Ce qu'il envoie sur Internet

**Par lui-même :** rien. Il ne vérifie les mises à jour que lorsque vous appuyez sur *Vérifier les mises à jour* (Windows et Linux) ou en tirant vers le bas (Android), ou à chaque ouverture si vous activez *Vérifier les mises à jour à l'ouverture de l'application*. Une mise à jour ne se télécharge que lorsque vous appuyez sur **Installer maintenant**, ou automatiquement si vous activez *Installer les mises à jour automatiquement* (pour la vérification à l'ouverture) ou *Installer immédiatement lorsque j'appuie sur Vérifier les mises à jour* (pour une vérification que vous lancez).

Tout le reste ne se produit que lorsque vous utilisez la fonctionnalité :

- **Vérifications de mise à jour :** `github.com` : où pointe l'adresse du « dernier lancement » de ce dépôt (c'est-à-dire la dernière version), et le lien de téléchargement direct du fichier lorsque vous appuyez sur **Installer maintenant**. GitHub ne compte ni l'un ni l'autre dans sa limite horaire ; s'il indique un jour « trop de requêtes », l'application vous indique le moment où réessayer.
- **Polices :** aucune. Alfa Slab One, Barlow et JetBrains Mono sont intégrées à l'application (SIL Open Font License, voir [FONTS-LICENSE.md](FONTS-LICENSE.md)).

- **La carte et la barre aGoldenHub** (Paramètres → aGoldenHub) : la carte affiche l'une des autres applications aGolden publiques, avec un lien vers [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) ; **Afficher la barre aGoldenHub en bas de l'application** (désactivée par défaut) ajoute une barre qui les parcourt. Les deux sont des liens simples : rien n'est chargé ou envoyé tant que vous n'en cliquez pas sur un.

C'est la liste complète des adresses dans le code. Il n'y a pas de compte, pas de publicités, pas d'analyses et pas de serveur de journaux.

## Fenêtres contextuelles et fenêtres de commande

Chaque question et message est une fenêtre contextuelle propre à l'application, avec son propre aspect. Une fenêtre de commande n'apparaît que dans deux cas, et une fenêtre contextuelle intégrée l'indique d'abord, avec ce qu'elle fait : lors de l'installation d'une mise à jour (**Mise à jour vers v…**, **Forcer la mise à jour**, ou **Installer immédiatement lorsque je clique sur Vérifier les mises à jour** : l'invite de commande de Windows attend que l'application se ferme, place la nouvelle version à la place de l'ancien .exe, rouvre l'application et se ferme), et pour **Réinitialiser l'application** / **Désinstaller** dans la Zone de danger (elle termine le travail une fois que l'application a fermé).

**Forcer la fermeture** (proposée lorsque vous ouvrez une deuxième copie alors qu'une autre est déjà ouverte) : si la copie ouverte s'exécute en tant qu'administrateur et que Windows refuse de la fermer, une fenêtre contextuelle l'indique et demande confirmation. Ce n'est qu'après avoir cliqué sur **Oui** que l'application démarre Windows PowerShell une seule fois, sans fenêtre, pour demander à Windows les droits d'administrateur (Windows affiche sa propre question) et ferme cette copie ; rien d'autre n'est exécuté. **Non** laisse tout tel quel.

La question **Quitter … ?** (affichée lorsque **Demander avant de quitter** est activée) comporte une case à cocher **Ne plus demander** : la cocher et cliquer sur **Quitter** désactive **Demander avant de quitter**, et les Paramètres permettent de le réactiver. Aucune autre fenêtre contextuelle ne comporte une telle case ; la Zone de danger et tout ce qui déplace ou supprime des fichiers demandent confirmation à chaque fois.

## Vérification par vous-même

- **Le code :** tout ce sur quoi l'application fonctionne se trouve dans ce dépôt (`desktop/` pour Windows et Linux, `app/` pour Android).
- **Construit par GitHub :** chaque version est créée par GitHub Actions à partir de ce code ([`.github/workflows/build.yml`](.github/workflows/build.yml)), sur les propres machines de GitHub ; rien n'est téléchargé manuellement. Chaque version indique le commit et renvoie vers la construction exacte.
- **Attestations signées :** GitHub signe un enregistrement de la construction qui a créé chaque fichier. Avec l'[interface de ligne de commande GitHub](https://cli.github.com) :

  ```
  gh attestation verify aGoldenTimer.exe -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.apk -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.AppImage -R SirGoldenTaco/agoldentimer-public
  ```

- **SHA-256 et VirusTotal :** chaque version liste le SHA-256 de chaque fichier et renvoie vers l'analyse VirusTotal (environ 70 moteurs antivirus).
- **Pas de serveur de logs :** l'application n'a aucune adresse vers laquelle envoyer des logs ou des rapports.
- **La clé de signature Android** appartient uniquement aux éditions publiques aGolden ; le nom de son certificat ne contient pas de nom de personne (`CN=aGolden public edition`).
- **Compilez-le vous-même :** bifurquez le dépôt et exécutez le workflow *Build apps*, ou sur votre PC :

  Windows (Node.js 22) :

  ```
  cd desktop
  xcopy /E /I ..\app\src\main\assets web
  npm install
  npm run dist
  ```

Linux (Node.js 22) :

  ```
  cd desktop
  cp -r ../app/src/main/assets web
  npm install
  npm run dist:linux
  ```

Android (JDK 17, Android SDK, Gradle 8.9) :

  ```
  gradle :app:assembleRelease
  ```

## Removing it

> ⚠️ **Réinitialiser l'application** et **Désinstaller** ne peuvent pas être annulés : ils suppriment vos minuteurs, alarmes, leur historique et leurs paramètres. **Les fichiers que vous avez sauvegardés restent** à moins que vous ne cochiez la case ci-dessous.

**Depuis l'application :** Paramètres → **Zone de danger** (rouge foncé, repliée jusqu'à ce que vous l'ouvriez). Appuyez sur un bouton 3 fois, puis l'application
vous demande une fois de plus et affiche exactement ce qui va disparaître et ce qui va rester ; rien ne se passe tant que vous ne dites pas Oui.

- **Réinitialiser l'application** vide son dossier `Settings` et l'ouvre à nouveau.
- **Désinstaller** supprime ses dossiers `Settings` et `bin`, ses raccourcis et au démarrage avec Windows (Linux : à la connexion), puis vous indique
  où se trouve le .exe (il est également supprimé uniquement s'il se trouve à l'intérieur du dossier de l'application ; sinon, supprimez-le vous-même).
  **Les fichiers que vous avez sauvegardés restent**, à moins que vous ne cochiez **Supprimer également mes fichiers sauvegardés (N fichiers, X Mo)** (non coché par défaut). Un dossier que
  vous avez choisi vous-même reste toujours. Le dossier de l'application ne disparaît que s'il ne contient plus rien.

**Manuellement :**

**Windows :** Fermez-le (également depuis la barre d'état système) et supprimez `aGoldenTimer.exe` où vous l'avez placé, puis `C:\Users\<you>\aGolden\aGoldenTimer`
(son dossier `Files` contient ce que vous avez sauvegardé : conservez-le si vous le souhaitez). Si vous avez activé *Démarrer avec Windows*, désactivez-le d'abord. Le dossier `%APPDATA%\aGoldenTimer.exe` de la version précédente peut également être supprimé s'il est encore présent.

**Linux :** Fermez-le (également depuis la barre d'état système) et supprimez `aGoldenTimer.AppImage`, puis `~/aGolden/aGoldenTimer` (et le dossier `~/.local/share/aGoldenTimer` de la version précédente, s'il est encore présent). Si vous avez activé *Démarrer à la connexion*,
désactivez-le d'abord (ou supprimez son fichier dans `~/.config/autostart`).

**Android :** Paramètres → Zone de danger → **Désinstaller** (avec la même case : lorsqu'elle est cochée, vos fichiers sauvegardés dans
`Documents/aGoldenApps/aGoldenTimer` sont supprimés immédiatement, même si vous annulez ensuite la désinstallation propre à Android), ou désinstallez-le
comme n'importe quelle application (appuyez longuement sur son icône → Désinstaller) : ses paramètres et ses clés disparaissent avec lui ; les fichiers que vous avez sauvegardés dans
`Documents/aGoldenApps/aGoldenTimer` restent.

## Notes

- Windows 10 / 11 (64-bit), Linux (64-bit) et Android 7 ou plus récent.
- Les alarmes sonnent lorsque l'application est fermée sur Android ; sur Windows et Linux, l'application doit être en cours d'exécution (dans la barre d'état système est suffisant).
- Projet personnel, fourni tel quel, sans garantie.
- Vous avez trouvé un bug ? [Ouvrez un problème](../../issues/new/choose) (évitez d'y inclure des informations personnelles). Un problème de sécurité ? Consultez [SECURITY.md](.github/SECURITY.md).

## Ce qui a changé

Voir [CHANGELOG.md](CHANGELOG.md). Chaque version liste également les fichiers modifiés depuis la précédente, avec un lien vers la comparaison ligne par ligne.

## Licence

[MIT](LICENSE).

## À propos

Minuteurs, alarmes, un minuteur aléatoire, pile ou face et dés, sur Windows, Linux et Android. Tout reste sur votre appareil. Pas de compte, pas de suivi. ⏰🛡️
