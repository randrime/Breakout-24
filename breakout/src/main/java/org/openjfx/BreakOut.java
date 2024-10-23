package org.openjfx;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;

public class BreakOut extends Application {

    private static final int width = 1024;
	private static final int height = 768;
    private int racketWidth = 50;
    private int racketHeight = 20;
    private double racketXPos = width / 2.;
	private double racketYPos = height - 40;
    private int racketSpeed = 3;
    private double ballXPos = width / 2; // ball at the center at game start
    private double ballYPos = height / 2;
    private double ballYSpeed = 1.0;
	private double ballXSpeed = 1.0;
    private int ballSize = 10;    
    private boolean gameStarted = false;
    private final int brickRows = 5;
    private final int brickCols = 12;
    private final double brickWidth = 80;
    private final double brickHeight = 20;
    private Bricks[][] bricks = new Bricks[brickRows][brickCols];
    //ajout attribut pour stocker niveau dans lequel on se trouve
    private int currentLevel = 1; 
    private boolean leftPressed = false;
    private boolean rightPressed = false;
    private boolean spacePressed = false;
    private boolean dashInUse = false;
    private boolean dashCooldown = false;
    private boolean dashCooldownaux = false;
    private Color racketColor = Color.BLUE;
    private int racketDash = 3;
    private Score score = new Score();
    private MenuLevel levelSelection;
    public boolean gamePaused = false;
    private Pause menuPause;
    private Scene gameScene;

    private boolean stageCleared(){ //vérifie si le niveau est réussi
        for(int i =0; i<brickRows; i++){
            for(int j = 0; j<brickCols; j++){
                if(bricks[i][j].exist){
                    return false; //s'il reste des briques, on return false
                }
            }
        }
        return true; //si toutes les briques sont détruites on return true
    }

    private void nextLevel(){ //méthode pour passer au niveau suivant
        racketDash = 3;
        currentLevel++;

        initialBricks();; //on réaffiche les briques
        ballXSpeed += currentLevel; //on augmente la vitesse de la balle à chaque niveau
        ballYSpeed += currentLevel;

        ballXPos = width / 2; //reset position de la balle
        ballYPos = width / 2;
    }

    private void resetBricks(){ //méthode pour reset le tableau de briques
        bricks = new Bricks[brickRows][brickCols]; //on crée un nouveau tableau de briques
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                bricks[i][j] = new Bricks(Color.WHITE, 0);
                bricks[i][j].exist = true; // Toutes les briques sont présentes au début de chaque niveau
            }
        }
    }

    public void restartCurrentLevel(Stage stage) {
        startGame(stage, currentLevel); 
    }

    public int getCurrentLevel() {
        return this.currentLevel;
    }

    public double getWidth() {
        return this.width;
    }

    public double getHeight() {
        return this.height;
    }

    @Override
    public void start(Stage stage) throws Exception {

        // Création du menu
        MenuPrincipal menu = new MenuPrincipal();

        // Création d'une scène pour le menu
        Scene sceneMenu = new Scene(menu.getMenuBox(), width, height);
        stage.setScene(sceneMenu);
        stage.show();

        // Ajout du event handler pour quitter le jeu
        menu.getBoutonQuitter().setOnAction(e -> {
            System.exit(0); // Exit the JVM
        });

        // Ajout du gestionnaire d'événements pour le bouton Niveaux
        menu.getBoutonNiveaux().setOnAction(event -> {
        showLevelSelection(stage, sceneMenu);
        });

        // Modification du gestionnaire d'événements pour le bouton Jouer
        menu.getBoutonJouer().setOnAction(event -> { 
        startGame(stage, 1); // Commence le jeu au niveau 1 par défaut
    });
    }

    private void startGame(Stage stage, int level){
            currentLevel = level ;  
            Canvas canvas = new Canvas(width, height);
            GraphicsContext gc = canvas.getGraphicsContext2D();
            Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc)));
            tl.setCycleCount(Timeline.INDEFINITE);

            initialBricks();

            // Détecter les touches pressées
            Scene scene = new Scene(new StackPane(canvas));
            menuPause = new Pause(stage, this, scene);
            scene.setOnKeyPressed(e -> {
                switch (e.getCode()) {
                    case LEFT:
                        leftPressed = true;  // La touche gauche est maintenue
                        break;
                    case RIGHT:
                        rightPressed = true; // La touche droite est maintenue
                        break;
                    case SPACE:
                        spacePressed = true; // La touche espace est maintenue
                        break;
                    case ESCAPE: //échap pour mettre pause
                        if (gamePaused) {
                            gamePaused = false; //reprend le jeu
                            stage.setScene(scene); //retourne à la scène du jeu
                        } else {
                            gamePaused = true; //pause le jeu
                            Scene pauseScene = new Scene(menuPause.getPauseBox(), width, height);
                            stage.setScene(pauseScene); //retourne à la scène de jeu
                        }
                        break;
                    default:
                        break;
                }
            });

            scene.setOnKeyReleased(e -> {
                switch (e.getCode()) {
                    case LEFT:
                        leftPressed = false; // La touche gauche est relâchée
                        break;
                    case RIGHT:
                        rightPressed = false; // La touche droite est relâchée
                        break;
                    case SPACE:
                        spacePressed = false; // La touche espace est relâchée
                        break;
                    default:
                        break;
                }
            });

            canvas.setOnMouseClicked(e -> gameStarted = true); // Démarrer le jeu en cliquant

            stage.setWidth(width);
            stage.setHeight(height);
            stage.setTitle("Breakout - Niveau " + level);
            stage.setScene(scene);

            initialBricks();

            stage.setScene(scene);
            stage.show();
            tl.play();
        
    }

    //Fonction auxiliaire 
    private void showLevelSelection(Stage stage, Scene sceneMenu) {
        levelSelection = new MenuLevel();
        Scene levelScene = new Scene(levelSelection.getLevelBox(), width, height);
        stage.setScene(levelScene);
    
        // Gestionnaire d'événements pour les boutons de niveau
        for (int i = 0; i < levelSelection.getLevelButtons().length; i++) {
            final int level = i + 1;
            levelSelection.getLevelButtons()[i].setOnAction(e -> {
                startGame(stage, level);
            });
        }
    
        // Gestionnaire d'événements pour le bouton de retour
        levelSelection.getBtnRetour().setOnAction(e -> {
            stage.setScene(sceneMenu);
        });
    }


    private void run(GraphicsContext gc) {
        if(gamePaused){
            return;
        }
        if (leftPressed) {
            racketXPos -= racketSpeed; // Déplacement fluide vers la gauche
            if (racketXPos - racketWidth / 2 < 0) {
                racketXPos = racketWidth / 2; // Limite à gauche
            }
        }
        if (rightPressed) {
            racketXPos += racketSpeed; // Déplacement fluide vers la droite
            if (racketXPos + racketWidth / 2 > width) {
                racketXPos = width - racketWidth / 2; // Limite à droite
            }
        }
        if (spacePressed) {
            if (racketDash>0) {
                if(!dashInUse && !dashCooldown) {
                    spacePressed = false;
                    dashInUse = true;
                    racketDash--;
                    racketSpeed+=3;
                    racketColor = Color.GREEN;
                    Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(5), event -> {
                        racketSpeed -= 3;  // Rétablir la vitesse normale après 5 secondes
                        racketColor = Color.BLUE;
                        dashInUse = false;
                        dashCooldown = true;
                        dashCooldownaux = true;
                    }));
                    timeline.setCycleCount(1);  // On l'exécute une seule fois après 5 secondes
                    timeline.play();
                }
            }
        }
        if (dashCooldown) {
            if(dashCooldownaux) {
                dashCooldownaux = false;
                racketColor = Color.RED;
                Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(15), event -> {
                    dashCooldown = false;
                    racketColor = Color.BLUE;
                }));
                timeline.setCycleCount(1);  // On l'exécute une seule fois après 5 secondes
                timeline.play();
            }
        }

        // black background: TODO add better graphics using layers.
		gc.setFill(Color.BLACK); 
		gc.fillRect(0, 0, width, height);
		gc.setFill(Color.WHITE);
		gc.setFont(Font.font(25));
        gc.setFill(Color.WHITE);
        

		if(gameStarted) {
            gc.fillText("Score: " + score.getCurrentScore(), width/2, height/2);
            gc.fillText("Dash : " + racketDash, width/2, height/2+30);
			ballXPos+=ballXSpeed;
			ballYPos+=ballYSpeed;
			gc.fillOval(ballXPos, ballYPos, ballSize, ballSize);
            // collision mur
            miseEnPlaceBrique(gc); // leach : mise en place des brique selon leur couleur;
            for (int i = 0; i < brickRows; i++) {
                for (int j = 0; j < brickCols; j++) {
                    if (bricks[i][j].exist) {
                        double brickX = j * (brickWidth + 5);
                        double brickY = i * (brickHeight + 5);
            
                        if (ballXPos + ballSize >= brickX &&
                            ballXPos <= brickX + brickWidth &&
                            ballYPos + ballSize >= brickY &&
                            ballYPos <= brickY + brickHeight) {
                            // resistance de la brique
                            if(bricks[i][j].color == Color.WHITE || bricks[i][j].resistance==0 ){ //si blanche elle va ce casser
                                bricks[i][j].exist = false; 
                            }

                            else{ 
                                bricks[i][j].resistance-=1; 
                                if(bricks[i][j].color == Color.VIOLET){
                                    bricks[i][j].color = Color.BLUE;
                                }
                                else if(bricks[i][j].color == Color.BLUE){
                                    bricks[i][j].color = Color.WHITE;
                                }
                            } // diminuer la resistance de la bricks

                            ballYSpeed = -ballYSpeed; 
                            score.incrementScore(10);
                        }
                    }
                }
            }

            //code pour le score 
            gc.setFill(Color.WHITE);
            gc.setFont(Font.font(25));
            gc.fillText(" High Score: " + score.getHighScore(),100 , 50);


            if(stageCleared()){
                nextLevel();
            }
            
            if (ballXPos <= 0 || ballXPos >= width - ballSize) {
                ballXSpeed = -ballXSpeed; // Rebond horizontal
            }
            
            if (ballYPos <= 0) {
                ballYSpeed = -ballYSpeed; // Rebond vertical en haut de l'écran
            }
            
            if (ballYPos > height) {
                gameStarted = false; // Fin de partie si la balle dépasse l'écran en bas
            }
            // collision raquette
            if (ballYPos + ballSize >= racketYPos - racketHeight / 2 &&
                ballXPos + ballSize >= racketXPos - racketWidth / 2 &&
                ballXPos <= racketXPos + racketWidth / 2) {
    
                ballYSpeed = -ballYSpeed; // Rebond de la balle
                ballYPos = racketYPos - racketHeight / 2 - ballSize;
            }
            if (ballYPos > racketYPos)
                {
                    gameStarted=false;
                    for (int i = 0; i < brickRows; i++) {
                        for (int j = 0; j < brickCols; j++) {
                            bricks[i][j].exist = true; // Toutes les briques sont présentes au début
                        }
                    }
                    score.resetScore(); 
                }

		} else {
			gc.setStroke(Color.YELLOW);
			gc.setTextAlign(TextAlignment.CENTER);
			gc.strokeText("Click to Start", width / 2, height / 2);
			ballXPos = width / 2;
			ballYPos = height / 2;
		}

        gc.setFill(racketColor);
		gc.fillRect(racketXPos - racketWidth/2, racketYPos - racketHeight/2, racketWidth, racketHeight);
	}

    public void initialBricks(){ // leach: pour initialiser les bricks une seul fois au debut du jeu
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                int randomColor = (int)(Math.random()*3);
                Color color;
                int resistance;

                switch (randomColor) {
                    case 1:
                        color = Color.BLUE;
                        resistance = 1; // triple resistance
                        break;  
                    case 2:
                        color = Color.VIOLET;
                        resistance = 2; // double resistance
                        break;  

                    default:
                        color = Color.WHITE;
                        resistance = 0; // simple resistance
                        break;
                }
                bricks[i][j] = new Bricks(color, resistance);
            }
        }    
    }

    public void miseEnPlaceBrique(GraphicsContext gc){ // leach : mise en place des brique selon leur couleur;
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                if (bricks[i][j].exist) {
                    double brickX = j * (brickWidth + 5);
                    double brickY = i * (brickHeight + 5);
                    gc.setFill(bricks[i][j].color); // prendre la couleur de chaque brick
                    gc.fillRect(brickX, brickY, brickWidth, brickHeight);
                }
            }
        }
    }



    public static void main(String[] args) {
        launch(args);
    }

}
