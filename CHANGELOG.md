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

## [Fractionnement du code partie 2 #38] 08-12-2024 - Luane
### Added
- Packages model, view, controller pour améliorer la structure du code
- Classe abstraite LoadImages servant de base pour charger les images du jeu à partir d'un chemin spécifié
- Classe BricksView héritant de LoadImages qui gère l'affichage des briques. La méthode loadBricksImages() charge les images en fonction de la résistance de la brique(low, mid, high). Les résistances sont stockées dans un tableau de taille 3 : la plus faible est à la position 0 et la plus forte à la position 2. La méthode drawBricks parcourt un tableau de String et détermine si la brique existe. Si elle existe, elle affiche l'image corresponde ou colorie la brique si l'image n'est pas trouvée.
- Classe RacketView héritant de LoadImages qui gère l'affichage de la raquette. La méthode loadRacketImages charge les images en fonction de l'état de la raquette(basique, dash, cooldown). Les états sont stockés dans un tableau de String de taille 3 : la raquette par défaut est à la position 0 et celle en cooldown à la position 2. La méthode drawRacket détermine quelle image utiliser en fonction de l'état de la raquette.

### Changed
- Retrait de afficheBricks et afficheRacket dans BreakOut
- Retrait du chargement des images des briques et de la raquette dans BreakOut

## [Fractionnement du code partie 2 #38] 09-12-2024 - Luane
### Added
- Classe RacketController qui gère les contrôles et les mouvements de la raquette. La fonction isPress() détecte quelle touche est pressée et met à jour les booléens correspondants. Ensuite, la fonction racketMovement() détecte les booléens et déplace la raquette soir à droite soit à gauche. Enfin la méthode dash() active le dash si la barre d'espace est pressée.
- Classe BallController qui gère les mouvements et les collisions de la balle avec les bords de l'écran et la raquette. 
- Classe BallView héritant de LoadImages qui gère l'affichage de la balle dans le jeu. Le constructeur charge l'image en fonction du monde dans lequel on se trouve puis la méthode drawBall() la dessine si elle est trouvée. Elle dessine un cercle coloré sinon
- Classe BackgroundView héritant de LoadImages qui gère l'affichage de l'image de fond. Le constructeur charge l'image et la méthode drawBackground() la dessine en respectant la taille de l'écran de jeu. Elle dessine un fond noir si l'image n'a pas pu être chargée.

### Changed
- Retrait du chargement des images de la balle et du fond dans BreakOut
- Retrait des fonctions liées à la raquette et à la balle qui se trouvaient dans Level

## [Fractionnement du code partie 2 #38] 15-12-2024 - Luane
### Added
- Classe MenuPauseController qui contient la fonction configurePauseControl() qui permet de mettre le jeu en pause lorsqu'on appuie sur ECHAP
- Classe MainMenuView qui contient la fonction showMainMenu() qui permet de retourner au menu principal

### Changed
- Retrait des fonctions liées au menu pause qui se trouvaient dans BreakOut

## [Fractionnement du code partie 2 #38] 16-12-2024 - Luane
### Added
- Classe LevelMenuView permettant d'afficher le menu de sélection de niveaux et de gérer l'interaction avec les boutons
- Commentaires javadocs dans les classes Score et Raquette

## [BrickBonus] 16-12-2024 - Lea Charafeddine
### Added
- Ajout d'une fonctionnalité brique bonus dans la méthode setTab(int lvl) :

    Au maximum, deux briques sont choisies aléatoirement pour offrir une nouvelle balle au joueur.
    Au maximum, deux autres briques augmentent la vitesse et la taille de la balle.
    Les briques bonus ne peuvent pas être situées sur les deux premières rangées de briques.

- Fonctionnement des briques bonus :

    Pour les briques qui offrent une balle : un stock de balles a été créé. Lorsqu'une brique contenant une balle est détruite, une balle est ajoutée au stock.
    Lorsqu'une balle en jeu ne touche pas la raquette, une balle du stock remplace la balle et ce positionne a a la position de la balle par défaut.
    Le même principe s'applique à la gestion de la raquette pour refléter les changements.

## [Éditeur De Niveaux] 10-01-2025 - Lea Charafeddine
### Ajouté

  - Création de la classe LectureDeNiveaux qui contient une unique méthode pour lire le contenu d'un fichier décrivant un niveau donné en paramètre.
  - Les fichiers des niveaux contiennent uniquement une matrice 12*5 qui représente le jeu de briques : 0 → une résistance, 1 → deux résistances, 2 → trois résistances, 3 → brique bonus nouvelle balle, 4 → brique bonus vitesse ou taille.
  -Nouvelle méthode dans la classe Level pour setTab des niveaux lus par des fichiers.
  - Création d'une classe ÉditeurNiveaux qui contient une méthode pour l'écran d'éditeur où une grille 12*5 de boutons est présente. En dessous, une ligne de boutons représente le type de brique que le joueur peut sélectionner pour remplir la grille, et enfin un bouton "sauvegarder et jouer" où tous les changements que le joueur a apportés à la grille seront sauvegardés avec la méthode saveLevelFile dans la même classe dans un fichier unique pour les niveaux édités.
  - Une méthode est présente pour changer le type des briques selon la sélection du joueur.    
