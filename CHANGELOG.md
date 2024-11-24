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

### Fixed