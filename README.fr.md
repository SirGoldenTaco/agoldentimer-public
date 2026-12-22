<!-- source-sha256: b7163be405a053b578472ce8ee429bb509ec3044e7892198678d4519cfcf9766 -->
> Cette page a été traduite automatiquement et peut contenir des erreurs. La page en anglais fait foi : [README.md](README.md).

# aGoldenTimer

Minuteries, un chronomètre, des alarmes, une minuterie aléatoire, des lancers de pièce, des dés et des listes à choisir, sur Windows, Linux et Android. Tout reste sur votre appareil.

Gratuit et open source. Les téléchargements sont générés à partir du code de ce dépôt par GitHub, et vous pouvez le vérifier vous-même (voir [Vérifier par vous-même](#checking-it-yourself)).

## Langues

[English](README.md) · [Français](README.fr.md) · [Español](README.es.md) · [Deutsch](README.de.md) · [Português (Brasil)](README.pt-BR.md) · [Italiano](README.it.md) · [Nederlands](README.nl.md) · [Polski](README.pl.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Türkçe](README.tr.md) · [日本語](README.ja.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md)

15 langues : English, Français, Español, Deutsch, Português (Brasil), Italiano, Nederlands, Polski, Русский,
Українська, Türkçe, 日本語, 한국어, 简体中文 and 繁體中文. Toutes sauf l'anglais ont été traduites avec un modèle d'IA local puis
vérifiées : quelques lignes peuvent rester en anglais ou sonner un peu raides. Les corrections sont les bienvenues (ouvrez un issue).

L'application s'ouvre dans la langue de votre appareil si elle est disponible, sinon en anglais. **Paramètres → Language** permet de la modifier à tout moment : un menu repliable, avec une boîte de recherche, chaque langue écrite dans sa propre langue. Tout le texte se trouve dans l'application elle-même (`app/src/main/assets/lang/`) : rien n'est traduit en ligne et rien n'est téléchargé.

## Remerciements

- **Leyley** ([@ThatGirlLeyley](https://github.com/ThatGirlLeyley)) : cerveau humain, tests et idées
- **ryuuko-kryoto** ([@ryuuko-kryoto](https://github.com/ryuuko-kryoto)) : cerveau humain, tests et idées
- **licorecoil** ([@licorecoil](https://github.com/licorecoil)) : cerveau humain, tests et idées
- **paranoid.K** ([@ParanoidKryoTo](https://github.com/ParanoidKryoTo)) : cerveau humain, tests et idées

## Aperçu

<table>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-coin-dark.png"><img src="docs/screenshots/timer-coin-dark.png" width="420" alt="Pièce de monnaie, dé et minuteur aléatoire"></a><br><b>Pièce de monnaie, dé et minuteur aléatoire</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-timers-light.png"><img src="docs/screenshots/timer-timers-light.png" width="420" alt="Minuteries et journal"></a><br><b>Minuteries et journal</b></td></tr>
<tr><td align="center" valign="top"><a href="docs/screenshots/timer-settings-dark.png"><img src="docs/screenshots/timer-settings-dark.png" width="420" alt="Paramètres (toutes les options)"></a><br><b>Paramètres (toutes les options)</b></td><td align="center" valign="top"><a href="docs/screenshots/timer-phone-amoled.png"><img src="docs/screenshots/timer-phone-amoled.png" width="220" alt="Sur Android (AMOLED)"></a><br><b>Sur Android (AMOLED)</b></td></tr>
</table>

<sub>Les captures d'écran sont l'interface propre de l'application créée à partir de ce code (le petit libellé *Web* / *Android* à côté de son nom est le mode d'aperçu dans lequel elles ont été prises).</sub>

## Premier démarrage

La première fois que vous l'ouvrez (et une fois après une mise à jour), un court **Start setup** parcourt chaque paramètre : un chemin d'étapes auquel vous pouvez naviguer, les paramètres de chaque étape sous forme de grandes cartes indiquant ce que vous avez modifié, avec **Undo**, Retour et Suivant toujours visibles. Rien ne change à moins que vous ne le modifiiez ; **Skip the start setup** laisse tout en l'état, et Paramètres → Start setup → **Run the start setup again** l'affiche à nouveau. **Ask before quitting** (Paramètres, désactivé) fait en sorte que X et Quit demandent d'abord confirmation.

Sur Windows et Linux, lorsqu'une autre application aGolden sur cet ordinateur a enregistré ses choix, le start setup propose **Bring settings from another aGolden app** (désactivé) : il prend le thème, la langue, la barre aGoldenHub et les commutateurs de fenêtre de cette application. Seuls les petits fichiers `look.json` de ces applications sont lus, et rien ne quitte l'ordinateur.

## Ce qu'elle fait

- **Pile ou face, dés et listes :** d3 à d20, plusieurs dés à la fois et un nombre à ajouter ou à soustraire ; prédire pile ou face, *Meilleur des 3, 5 ou 7*, vos propres mots pour les deux faces de la pièce (Paramètres → Pièce de monnaie), un son de pièce intégré ou le vôtre. **Liste** : vos propres listes pour en choisir une, avec *Ne pas choisir la même option deux fois* (jusqu'à épuisement de la liste) et *Remettre tout*. Statistiques (avec vos prédictions gagnées et vos choix) et les 10 derniers lancers et jets.
- **Minuteur aléatoire :** sonne à un moment situé entre une durée minimale et une durée maximale (fourchettes rapides : 5–20 s, 30 s–3 min, 1–10 min, 10–30 min). Optionnel : garder le temps secret, répétition automatique, le démarrer quand vous gagnez un pile ou face ou un jet de dé.
- **Minuteur :** plusieurs en même temps, préréglages (pauses, déjeuner, aléatoire, personnalisé), catégories et notes ; *Enregistrer comme préréglage* pour les vôtres, chacun avec son propre son d'alarme si vous le souhaitez. Types : une durée, une durée aléatoire dans une fourchette, **Jusqu'à une heure** (sonne à une heure précise de la journée), **Chronomètre** (compte à rebours ; *Tour* note le temps écoulé, et les tours sont ajoutés à la note de l'historique) et **Séquence** (étapes une par ligne, minutes puis un nom, autant de fois de suite que vous le souhaitez). **Quand c'est terminé :** sonner seulement, sonner et le redémarrer, ou sonner puis démarrer l'un de vos préréglages.
- **⛶ Plein écran :** un minuteur en cours ou le minuteur aléatoire occupe tout l'écran (Esc pour quitter).
- **Alarmes :** par heure et jour de la semaine ; elles sonnent même quand l'application est fermée (Android). La prochaine alarme s'affiche sous Alarmes.
- **Historique du minuteur :** tout ce que vous avez chronométré, groupé par jour, avec recherche, catégories, une archive, *Copier au format CSV*, un graphique *temps par catégorie*, *Temps par jour* (7 jours, 30 jours ou vue mensuelle) et un **objectif quotidien** en minutes pour chaque catégorie (vide : aucun).
- **Quand le temps est écoulé :** grandes cartes de pile ou face à 00:00 qui brillent en rouge, avec **Répéter dans 5 min** et **Redémarrer** (Space ou Esc pour ignorer, S pour répéter). Faire clignoter l'écran, afficher par-dessus, vibration uniquement, vos propres sons d'alarme (dans l'ordre ou au hasard), volume de l'alarme.
- **Pendant qu'un minuteur est en cours :** garder l'écran éveillé. Windows et Linux : options de la barre système, **▣ Petite fenêtre** (un minuteur dans une petite fenêtre qui reste au-dessus de vos autres fenêtres, un jeu dans une fenêtre sans bordure aussi) et *Afficher le minuteur le plus proche sur l'icône de la barre des tâches, dans le titre de la fenêtre et dans la barre système* (désactivé). Android : rouvrir l'application si elle est fermée, une bulle flottante (un appui ouvre l'application, un appui long arrête le minuteur affiché) et un widget sur l'écran d'accueil (sur un PC, ces interrupteurs ne s'affichent pas).
- **Clavier :** **Space** lance pile ou face ou un dé, **Enter** démarre / arrête le minuteur. Windows et Linux : **Raccourcis clavier** (Paramètres) qui fonctionnent de n'importe où, même pendant un jeu : *Pile ou face, lancer un dé ou choisir*, *Démarrer mon dernier préréglage* et *Mettre en pause ou reprendre tout*. Aucun n'est défini tant que vous n'en définissez pas un. Ils sont transmis au service de raccourcis clavier du système : l'application n'est informée que lorsque cette combinaison exacte est pressée, et aucune autre touche n'est surveillée.
- **Mises à jour :** *Vérifier les mises à jour* (Windows et Linux) ou tirer vers le bas (Android) ; un écran affiche chaque étape, avec ce qui se passe actuellement en haut. Quand une mise à jour est trouvée : **Installer maintenant** ou **Plus tard** ; rien ne se télécharge sans un clic. Une mise à jour attend pendant qu'un compte à rebours tourne ou qu'une alarme sonne (l'installation redémarre l'application), et un téléchargement interrompu, qui n'est pas un programme, ou qui ne tient pas sur un disque plein est refusé et explique pourquoi. *Vérifier les mises à jour à l'ouverture de l'application* et *Installer les mises à jour automatiquement* sont optionnels (désactivés) : avec les deux activés, une mise à jour trouvée à l'ouverture de l'application est installée sans pression. *Installer immédiatement quand je presse Vérifier les mises à jour* (Paramètres → Mises à jour, désactivé) installe une version trouvée par une vérification que vous avez lancée.
- **Démarrer avec Windows** (Linux : *Démarrer quand je me connecte*, optionnel, désactivé) : s'ouvre en mode masqué quand vous vous connectez.
- **Votre apparence :** la même que les autres applications aGolden. Thèmes Clair, Sombre et AMOLED, taille du texte (le zoom réel de la fenêtre : avec un grand texte, l'application s'adapte comme une fenêtre plus petite, et la rangée du haut reste une seule rangée). Sur un ordinateur, chaque onglet est disposé en colonnes aussi hautes que la fenêtre ; sur un téléphone ou une tablette, les onglets forment une barre en bas avec des icônes, et chaque onglet est affiché en taille pleine et défile. Balayez vers la gauche ou la droite pour changer d'onglet sur un écran tactile. Dans la barre système ou en mode réduit, le travail de dessin uniquement se repose (les minuteurs et alarmes gardent leur vitesse pleine).
- **Paramètres :** sur une fenêtre large, chaque groupe est une carte, en 2 ou 3 colonnes, avec une recherche en haut (elle trouve aussi les correspondances proches), et Mises à jour et la Zone de danger en bas. **Où se trouve l'application** (Windows et Linux) affiche le .exe (AppImage) avec **Afficher** et **Déplacer…** (Démarrer avec Windows et vos raccourcis le suivent).
- **Paramètres → IA/Internet :** en premier dans Paramètres. **Internet** est désactivé par défaut : pendant qu'il est désactivé, rien dans l'application ne passe en ligne sauf les vérifications de mises à jour (elles ont leurs propres interrupteurs), et les copies WebDAV de Sauvegarde attendent. Les choix **Qui répond ✨** en dessous sont les mêmes dans toutes les applications aGolden et commencent à **Désactivé** ; cette application n'a pas de bouton ✨, donc elle ne demande jamais rien à une IA.
- **Sauvegarde (Windows et Linux, optionnel, désactivé) :** l'icône de sauvegarde à côté de Paramètres. Une copie des paramètres de l'application, avec vos minuteurs, préréglages et historique (vos clés seulement dans une copie verrouillée avec un mot de passe), va vers les endroits que vous choisissez : **un dossier** (les dossiers OneDrive, Google Drive ou Dropbox fonctionnent aussi), **une clé USB** (copiée quand elle est branchée) ou **WebDAV / Nextcloud** (uniquement quand Internet est activé), à chaque modification, une fois par jour ou seulement quand vous pressez. **Verrouiller avec un mot de passe** chiffre la copie (AES-256-GCM, clé à partir de votre mot de passe avec scrypt) ; **Comparer** montre ce qu'une copie modifierait et **Restaurer** la restaure (uniquement les paramètres de l'application, après une copie de l'état actuel).
- **Journaux (Windows et Linux) :** l'application conserve une liste courte de ses propres erreurs sur cet ordinateur uniquement (`Settings\logs\errors.txt`, au maximum 512 Ko, un fichier plus ancien conservé ; Réinitialiser le vide). Rien n'est envoyé. **Exporter mes journaux** sauvegarde une copie avec les détails personnels retirés d'abord (votre nom d'utilisateur, le nom de cet ordinateur, votre dossier personnel, adresses e-mail et internet, clés) et l'affiche avant que vous ne la sauvegardiez.
- **Le son de la pièce :** "Coin Flip" par EricsSoundschmiede sur [Freesound](https://freesound.org/people/EricsSoundschmiede/sounds/709261/), CC0 (domaine public) ; voir [SOUND-LICENSE.txt](SOUND-LICENSE.txt). Intégré dans l'application.

**Tout commence désactivé.** Chaque interrupteur dans Paramètres est désactivé la première fois que vous l'ouvrez, et l'application ne passe pas en ligne tant que vous n'avez pas appuyé sur quelque chose. **Internet** (Paramètres → AI/Internet) commence désactivé, **Who answers ✨** commence à **Désactivé**, **Backup** est désactivé, aucun raccourci clavier n'est défini, et les journaux sont conservés uniquement sur cet ordinateur. Le thème suit le réglage clair / sombre de votre appareil jusqu'à ce que vous en choisissiez un.

## Télécharger et lancer

### Windows 10 / 11 (64-bit)
1. Téléchargez **`aGoldenTimer.exe`** depuis la [dernière version](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Lancez-le. Rien à installer.
3. Le fichier n'est pas signé numériquement (ce qui coûte de l'argent chaque année), il est donc possible que Windows affiche *"Windows a protégé votre PC"* : cliquez sur **Plus d'informations → Exécuter quand même**. Pour vous assurer que le fichier est bien généré à partir de ce code, consultez [Vérification par vos soins](#checking-it-yourself).

### Linux (64-bit)
> **Le fichier Linux est retiré pour l'instant.** Celui de la version 1.10 a été retiré le 22 décembre 2026, car un antivirus sur environ 70 l'a signalé. Cela ressemble à une fausse alerte, mais il reste retiré jusqu'à ce que la cause soit trouvée et corrigée. Les étapes ci-dessous fonctionneront de nouveau à son retour. [Détails](https://github.com/SirGoldenTaco/agoldentimer-public/releases/tag/v1.10).

1. Téléchargez **`aGoldenTimer.AppImage`** depuis la [dernière version](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest).
2. Rendez-le exécutable : clic droit → Propriétés → *Autoriser l'exécution du fichier en tant que programme*, ou `chmod +x aGoldenTimer.AppImage`.
3. Ouvrez-le. Rien à installer, aucun droit d'administrateur requis. S'il ne s'ouvre pas, lancez-le depuis un terminal pour voir pourquoi ; certains systèmes ont besoin de FUSE 2 pour les AppImages (Ubuntu 24.04 ou plus récent : `sudo apt install libfuse2t64`).

### Android 7 or newer
1. Téléchargez **`aGoldenTimer.apk`** depuis la [dernière version](https://github.com/SirGoldenTaco/agoldentimer-public/releases/latest) sur votre téléphone.
2. Ouvrez-le et autorisez votre navigateur à installer des applications lorsque Android le demande.
3. Installez. Les mises à jour proviennent uniquement de ce dépôt.

Ou installez-le depuis [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public), qui installe et met à jour chaque application aGolden.

Le .exe et l'AppImage s'exécutent depuis n'importe quel dossier où vous les placez, et vous pouvez les déplacer à tout moment : ce que l'application conserve se trouve dans
son propre dossier (voir [Où elle conserve les choses](#where-it-keeps-things)), jamais à côté.

## Où elle range ses fichiers

- **Windows :** tout ce que l'app conserve se trouve dans un seul dossier de votre propre compte Windows, `C:\Users\<you>\aGolden\aGoldenTimer` :
  `Settings` (vos minuteurs, alarmes, journal et paramètres, clés et mots de passe si vous en ajoutez, chiffrés, et `logs` avec ses propres erreurs), `Files` (ce que vous enregistrez), `Backups` (uniquement si vous utilisez Backup) et, si l'app a besoin d'un programme d'assistance, `bin` (vérifié par rapport à son
  SHA-256 avant chaque démarrage ; rien n'est exécuté depuis un dossier temporaire). Seul votre compte peut l'ouvrir, donc chaque compte
  sur un PC partagé a le sien.
- **Linux :** idem, dans `~/aGolden/aGoldenTimer`.
- **Android :** les minuteurs et les paramètres restent dans l'app ; les fichiers que vous enregistrez vont dans `Documents/aGoldenApps/aGoldenTimer`.
- **Le .exe (ou AppImage) peut se trouver dans n'importe quel dossier** et vous pouvez le déplacer à tout moment : rien ne dépend de son emplacement. Il ne
  se déplace jamais tout seul. Paramètres → **Where the app is** → **Move…** le fait pour vous : il copie le fichier vers un dossier que vous choisissez,
  pointe *Start with Windows* et vos raccourcis (Bureau, menu Démarrer, barre des tâches) vers le nouveau fichier, démarre depuis là et
  supprime l'ancien fichier. Vos minuteurs, journal et paramètres restent là où ils sont.
- **Les clés et mots de passe (les mots de passe WebDAV et Backup, et une clé IA si vous en ajoutez une) sont conservés chiffrés :** sur Windows avec la protection propre à Windows pour votre compte (DPAPI), sur Linux dans le
  trousseau de clés système (sans trousseau : uniquement pendant que l'app fonctionne, donc vous le saisissez à nouveau la prochaine fois).

### Vous venez d'une version antérieure (1.3 ou plus ancienne) sur un ordinateur

La version précédente conservait ses données ailleurs. Lors de la première ouverture de cette version, elle copie vos minuteurs, journal et
paramètres depuis cet emplacement, et laisse l'ancien dossier tel quel :

- **Windows :** `%APPDATA%\aGoldenTimer.exe` (saisissez ce chemin dans la barre d'adresse de l'Explorateur de fichiers).
- **Linux :** `~/.local/share/aGoldenTimer`.

Une fois que la nouvelle version affiche vos minuteurs et votre journal, l'ancien dossier n'est plus utilisé et peut être supprimé. La taille du téléchargement
est plus importante qu'auparavant (l'application fonctionne désormais dans le même shell que les autres applications aGolden).

## Ce qu'elle touche sur votre PC

### Windows
| | |
|---|---|
| **Reads** | Uniquement ses propres données et les fichiers sonores que vous choisissez pour les alarmes. Lors de l'ouverture de la configuration initiale : le `Settings\look.json` des autres applications aGolden (leur thème, langue, barre aGoldenHub et réglages de fenêtre), pour proposer **Importer les paramètres d'une autre application aGolden** ; rien d'autre de leur part. |
| **Notes from aGoldenHub** | Pendant son exécution, l'application recherche environ deux fois par seconde deux petits fichiers de notes dans son propre dossier `Settings` : `quit.txt`, laissé par [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) avant de mettre à jour, désinstaller ou fermer l'application, ou par une seconde copie de cette application lorsque vous choisissez **Force close** (la copie ouverte se ferme alors normalement), et `raise.txt`, laissé par aGoldenHub lorsque vous cliquez sur l'application dans aGoldenHub alors qu'elle est déjà ouverte (elle passe au premier plan). L'application supprime la note et n'y lit rien ; elle supprime également une note résiduelle lors du démarrage. Rien n'est envoyé en ligne. |
| **Writes** | `C:\Users\<vous>\aGolden\aGoldenTimer\Settings` (minuteries, alarmes, journal, paramètres, `look.json` avec le thème, la langue et les réglages de fenêtre de cette application, `logs` avec ses propres erreurs) et `Files` à côté (ce que vous enregistrez). Avec Sauvegarde activée : `Backups` à côté, et les emplacements que vous avez choisis. Pendant l'installation d'une mise à jour que vous avez choisie : le nouveau `.exe` à côté de l'ancien, remplacé sur place par le invite de commandes de Windows (voir [Pop-ups and command windows](#pop-ups-and-command-windows)). Avec **Move…** : le .exe dans le dossier que vous avez choisi (l'ancien est alors supprimé). |
| **Changes to Windows** | Uniquement si vous activez *Démarrer avec Windows* : une entrée dans la liste de démarrage de votre utilisateur (Gestionnaire des tâches → Applications de démarrage), supprimée lorsque vous la désactivez. **Move…** redirige cette entrée et vos propres raccourcis vers l'application (Bureau, menu Démarrer, barre des tâches) vers le fichier déplacé. Les raccourcis clavier que vous définissez sont enregistrés auprès du service de touches chaudes de Windows pendant l'exécution de l'application, et libérés lorsqu'elle se ferme. |
| **Administrator rights** | Jamais demandées. |

### Linux
| | |
|---|---|
| **Lectures** | Uniquement ses propres données et les fichiers sonores que vous choisissez pour les alarmes. Lors de l'ouverture de la configuration de démarrage : le `Settings/look.json` des autres applications aGolden, pour proposer **Importer les paramètres d'une autre application aGolden** ; rien d'autre de leur part. |
| **Écritures** | `~/aGolden/aGoldenTimer/Settings` (minuteries, alarmes, journal, paramètres, `look.json`, `logs`) et `Files` à côté. Avec la Sauvegarde activée : `Backups` à côté, et les emplacements que vous avez choisis. Pendant l'installation d'une mise à jour que vous avez choisie : le nouveau `.AppImage` à côté de l'ancien, remplacé sur place. Avec **Déplacer…**: l'AppImage dans le dossier que vous avez choisi (l'ancien est alors supprimé). |
| **Modifications de votre système** | Uniquement si vous activez *Démarrer à la connexion* : un fichier dans `~/.config/autostart`, supprimé lorsque vous le désactivez (**Déplacer…** le pointe vers le fichier déplacé). Les raccourcis clavier que vous définissez sont enregistrés avec le service de raccourcis clavier du bureau pendant que l'application est en cours d'exécution. |
| **Droits d'administrateur** | Jamais demandés. |

### Android
| | |
|---|---|
| **Lecture** | Uniquement ses propres données et les fichiers audio que vous choisissez. |
| **Écriture** | Son stockage privé ; les fichiers que vous enregistrez dans `Documents/aGoldenApps/aGoldenTimer`. |
| **Autorisations** | Internet ; un service en premier plan et des notifications (minuteries et alarmes en cours) ; alarmes précises ; l’alarme plein écran ; affichage au-dessus des autres applications (bulle flottante, *Afficher au premier plan*) ; vibration ; exécution au démarrage (réactiver vos alarmes après un redémarrage) ; installation de ses propres mises à jour (Android le demande). |
| **Root (facultatif)** | Uniquement si vous l’autorisez : rouvre l’application après le redémarrage du téléphone, ou si elle a été fermée pendant qu’une minuterie tourne (`am start`). |

## Ce qu'il envoie sur Internet

**Tout seul :** rien. Il ne vérifie les mises à jour que lorsque vous appuyez sur *Vérifier les mises à jour* (Windows et Linux) ou que vous tirez vers le bas (Android), ou à chaque ouverture si vous activez *Vérifier les mises à jour à l'ouverture de l'application*. Une mise à jour ne se télécharge que lorsque vous appuyez sur **Installer maintenant**, ou toute seule si vous activez *Installer les mises à jour automatiquement* (pour la vérification à l'ouverture) ou *Installer immédiatement lorsque j'appuie sur Vérifier les mises à jour* (pour une vérification que vous lancez).

Tout le reste ne se produit que lorsque vous utilisez la fonctionnalité :

- **Vérifications de mises à jour :** Windows et Linux : `github.com` : l'adresse de la « dernière version » de ce dépôt (c'est-à-dire la version la plus récente), et le lien de téléchargement direct du fichier lorsque vous appuyez sur **Installer maintenant**. GitHub ne compte ni l'un ni l'autre dans sa limite horaire ; s'il indique un jour « trop de requêtes », l'application vous indique l'heure à laquelle réessayer. Android : la dernière version de ce dépôt sur `api.github.com`, et le lien de téléchargement du fichier sur `github.com` lorsque vous appuyez sur **Installer maintenant**.
- **Polices :** aucune. Alfa Slab One, Barlow et JetBrains Mono sont intégrées à l'application (licence SIL Open Font License, voir [FONTS-LICENSE.md](FONTS-LICENSE.md)).
- **WebDAV / Nextcloud** (Windows et Linux), uniquement si vous avez activé Sauvegarde avec un emplacement WebDAV et que Internet est activé : la copie de sauvegarde, vers l'adresse que vous avez saisie (elle doit commencer par `https://`).
- **Un service IA** (Paramètres → IA/Internet, démarre sur Désactivé). Cette application n'a pas de bouton ✨ et ne demande jamais rien à une IA. Si vous en choisissez un quand même, la carte ne lui demande que sa liste de modèles (OpenRouter, Autre service, Sur cet ordinateur) et, lorsque vous appuyez sur *Tester la connexion*, envoie un court test avec votre clé. **Claude :** `api.anthropic.com` ; **OpenRouter :** `openrouter.ai` ; **Autre service :** l'adresse que vous avez saisie ; **Sur cet ordinateur (Ollama) :** `127.0.0.1:11434`, qui ne quitte jamais votre ordinateur.

- **La carte et la barre aGoldenHub** (Paramètres → aGoldenHub) : la carte affiche l'une des autres applications publiques aGolden, avec un lien vers
  [aGoldenHub](https://github.com/SirGoldenTaco/agoldenhub-public) ; **Afficher la barre aGoldenHub en bas de l'application** (désactivée au départ) ajoute une barre qui les parcourt. Les deux sont
  de simples liens : rien n'est chargé ni envoyé tant que vous n'en cliquez pas sur un.

C'est la liste complète des adresses dans le code. Il n'y a pas de compte, pas de publicité, pas d'analyse et pas de serveur de journalisation. Avec **Internet** désactivé (Paramètres → IA/Internet, désactivé au départ), seules les vérifications de mises à jour peuvent passer en ligne, et uniquement comme décrit ci-dessus.

## Fenêtres contextuelles et fenêtres de commande

Chaque question et message est une fenêtre contextuelle propre à l'application, avec son propre style. Une fenêtre de commande n'apparaît que dans deux cas, et une fenêtre contextuelle de l'application l'indique d'abord, en précisant ce qu'elle fait : pendant l'installation d'une mise à jour (**Update to v…**, **Force update**, ou **Install right away when I press Check for updates** : l'invite de commande de Windows attend que l'application se ferme, remplace l'ancien .exe par la nouvelle version, rouvre l'application puis se ferme elle-même), et pour **Reset the app** / **Uninstall** dans la Danger zone (elle termine le travail une fois que l'application est fermée).

**Force close** (proposé lorsque vous ouvrez une seconde copie alors qu'une est déjà ouverte) : si la copie ouverte s'exécute en tant qu'administrateur et que Windows refuse de la fermer, une fenêtre contextuelle l'indique et demande confirmation d'abord. Ce n'est qu'après **Yes** que l'application lance Windows PowerShell une fois, sans fenêtre, pour demander à Windows des droits d'administrateur (Windows affiche sa propre question) et fermer cette copie ; rien d'autre n'est exécuté. **No** laisse tout en l'état.

La question **Quit …?** (affichée lorsque **Ask before quitting** est activé) comporte une case **Don't ask again** : la cocher et appuyer sur **Quit** désactive **Ask before quitting**, et Paramètres le réactive. Aucune autre fenêtre contextuelle n'a de telle case ; la Danger zone et tout ce qui déplace ou supprime des fichiers demandent confirmation à chaque fois.

## Vérifier par vous-même

- **Le code :** tout ce que l'app exécute se trouve dans ce dépôt (`desktop/` pour Windows et Linux, `app/` pour Android).
- **Construit par GitHub :** chaque version est générée par GitHub Actions à partir de ce code ([`.github/workflows/build.yml`](.github/workflows/build.yml)), sur les machines de GitHub ; rien n'est téléversé manuellement. Chaque version indique le commit et fournit un lien vers la compilation exacte.
- **Attestations signées :** GitHub signe un enregistrement indiquant quelle compilation a généré chaque fichier. Avec le [GitHub CLI](https://cli.github.com) :

  ```
  gh attestation verify aGoldenTimer.exe -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.apk -R SirGoldenTaco/agoldentimer-public
  gh attestation verify aGoldenTimer.AppImage -R SirGoldenTaco/agoldentimer-public
  ```

- **SHA-256 and VirusTotal :** chaque version liste le SHA-256 de chaque fichier et lie à son analyse VirusTotal (environ 70 moteurs antivirus).
- **Aucun serveur de journaux :** l'application n'a aucune adresse à laquelle envoyer des journaux ou des rapports.
- **La clé de signature Android** appartient uniquement aux éditions publiques d'aGolden ; son certificat ne mentionne aucune personne (`CN=aGolden public edition`).
- **Construisez-le vous-même :** forkez le dépôt et exécutez le workflow *Build apps*, ou sur votre PC :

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

## Suppression

> ⚠️ **Réinitialiser l'application** et **Désinstaller** sont irréversibles : ils suppriment vos minuteurs, alarmes, leur journal et leurs paramètres, ainsi que leurs clés et leur journal d'erreurs. **Les fichiers que vous avez enregistrés restent** sauf si vous cochez la case ci-dessous, et il en va de même pour les copies de Sauvegarde (`Backups`, et les emplacements que vous avez choisis) : supprimez-les vous-même si vous souhaitez les éliminer.

**Depuis l'application :** Paramètres → **Zone de danger** (rouge foncé, repliée jusqu'à ce que vous l'ouvriez). Appuyez sur un bouton 3 fois, puis l'application
demande une dernière fois et affiche exactement ce qui part et ce qui reste ; rien ne se passe si vous ne répondez pas Oui.

- **Réinitialiser l'application** vide son dossier `Settings` et le rouvre.
- **Désinstaller** supprime ses dossiers `Settings` et `bin`, ses raccourcis et son démarrage avec Windows (Linux : à la connexion), puis vous indique
  où se trouve le .exe (il est supprimé lui aussi uniquement s'il se trouve dans le dossier de l'application ; sinon, supprimez-le vous-même).
  **Les fichiers que vous avez enregistrés restent**, sauf si vous cochez **Supprimer également mes fichiers enregistrés (N fichiers, X Mo)** (non cochée par défaut). Un dossier que
  vous avez choisi vous-même reste toujours, et il en va de même pour `Backups` lorsqu'il contient des copies (la fenêtre pop-up l'énumère sous *Ces éléments restent*). Le dossier de l'application est supprimé uniquement si rien n'y reste.

**Manuellement :**

**Windows :** Fermez-le (également depuis la zone de notification) et supprimez `aGoldenTimer.exe` où que vous l'ayez placé, puis `C:\Users\<vous>\aGolden\aGoldenTimer`
(son dossier `Files` contient ce que vous avez enregistré et `Backups` les copies de Sauvegarde : conservez-les si vous le souhaitez). Si vous avez activé *Démarrer avec Windows*, désactivez-le d'abord. Le dossier `%APPDATA%\aGoldenTimer.exe` de la version précédente peut également être supprimé, s'il est toujours présent.

**Linux :** Fermez-le (également depuis la zone de notification) et supprimez `aGoldenTimer.AppImage`, puis `~/aGolden/aGoldenTimer` (et le `~/.local/share/aGoldenTimer` de la version précédente, s'il est toujours présent). Si vous avez activé *Démarrer à la connexion*,
désactivez-le d'abord (ou supprimez son fichier dans `~/.config/autostart`).

**Android :** Paramètres → Zone de danger → **Désinstaller** (avec la même case : lorsqu'elle est cochée, vos fichiers enregistrés dans
`Documents/aGoldenApps/aGoldenTimer` sont supprimés immédiatement, même si vous annulez ensuite la désinstallation propre à Android), ou désinstallez-le
comme n'importe quelle application (appui long sur son icône → Désinstaller) : ses paramètres et ses clés partent avec lui ; les fichiers que vous avez enregistrés dans
`Documents/aGoldenApps/aGoldenTimer` restent.

## Notes

- Windows 10 / 11 (64-bit), Linux (64-bit) et Android 7 ou plus récent.
- Les Alarmes sonnent lorsque l'application est fermée sur Android ; sur Windows et Linux, l'application doit être en cours d'exécution (être dans la barre de notification suffit).
- Sauvegarde, Journaux, **Where the app is**, la petite fenêtre, le minuteur de la barre des tâches et les raccourcis clavier sont disponibles uniquement sur Windows et Linux.
- Un projet de loisir, fourni en l'état, sans garantie.
- Vous avez trouvé un bug ? [Ouvrir un ticket](../../issues/new/choose) (ne pas inclure de détails personnels). Un problème de sécurité ? Consultez [SECURITY.md](.github/SECURITY.md).

## Ce qui a changé

Voir [CHANGELOG.md](CHANGELOG.md). Chaque version énumère également les fichiers modifiés depuis la précédente, avec un lien vers la comparaison ligne par ligne.

## Licence

[MIT](LICENSE).

## À propos

Minuteries, chronomètre, alarmes, minuterie aléatoire, lancers de pièce, dés et listes à choisir, sur Windows, Linux et Android. Tout reste sur votre appareil. Aucun compte, aucun suivi.
