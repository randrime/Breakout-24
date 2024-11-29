# Changelog

## [Style Monde 1 #32] 22-11-2024 - Luane
### Added
- Attributs Image pour l'image de fond, les briques, la raquette et la balle
- Tableaux BricksImages et RacketImages pour stocker les images en fonction de la résistance de la brique et de l'état de la raquette
- Méthodes loadBricksImages et loadRacketImages qui remplissent les tableaux cités ci-dessus en fonction du monde
- Méthode afficheRacket qui affiche la raquette selon son état(par défaut, dash, cooldown) avec l'image appropriée
- Initialisation dans l'image de fond et de l'image de la balle dans start pour ne pas l'initialiser en continu dans run
- Appel de loadBricksImages et loadRacketImages dans start
- Ajout d'un dossier images/world_1 pour stocker les médias

### Changed
- Modification de la fonction afficheBricks pour remplacer les briques basiques par des images de canne à sucre

## [Style Monde 1 #32] 24-11-2024 - Luane
### Added
- Classe BackgroundMusic contenant deux méthodes : 
    - playBackgroundMusic qui charge la musique, la joue en boucle au volume 0.1 et qui affiche un message
    d'erreur si le média n'a pas pu être lancé.
    - stopMusic qui arrête la musique
- Initialisation d'un attribut bgMusic dans BreakOut pour appeler les méthodes de la classe BackgroundMusic, playBackgroundMusic est appelée
  lorsque le joueur clique sur l'écran "Click to start", et stopMusic() est appelée dans les fonctions restartLevel() et showMainMenu().
  Ainsi, la musique se lance dès que la partie commence, quand le joueur relance la partie et s'arrête quand il retourne au menu principal

### Fixed
- J'ai ajouté le module 'javafx-media' dans le fichier build.gradle car on ne pouvait pas importer les bibliothèques Media et MediaPlayer

## [Style Monde 1 #32] 26-11-2024 - Luane
### Added
- Booléen isMusicPlaying dans la classe BackgroundMusic

### Changed
- playBackgroundMusic : Initialisation du booléen à "true"
- stopMusic : Initialisation du booléen à "false" 

### Fixed
- Vérification que la musique n'est pas déjà en train de jouer lorsqu'on clique sur l'écran afin qu'elle ne se lance pas
  à chaque click

## [Problème avec .gitignore #33] 27/11/2024 Dalenne
### Added
- .class dans le .gitignore afin de les ignorer correctement

## [Style Monde 2 #34] 29-11-2024 - Hugo
### Changed
- Attributs ballWorld1 et backgroundWorld1 en ballWorld et backgroundWorld et leurs positions dans la fonction start afin qu'ils prennent les images dédiées au bon niveau.
- loadBricks et loadRackets ont été changés de maniere modulaire -> pas besoin de conditions de niveau, les assets se chargents correctement automatiquement grâce a String.valueOf(l.getCurrentLevel()).

### Fixed
- Séléction de niveaux depuis le menu.
