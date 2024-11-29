// ---------- TOUT CE QUI PERMET D'AFFICHER ET DE METTRE A JOUR L'AFFICHAGE  ----------
package org.openjfx;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;

public class BreakOut extends Application {

    // ---------- TAILLE JEU ----------
    private static final int width = 1024;
	private static final int height = 768;

    // ---------- POSITION RAQUETTE ----------
    private static double racketXPos = width / 2.;
	private double racketYPos = height - 40 ;

    // ---------- POSITION BALLE ----------
    private static double ballXPos = width / 2 ; // ball at the center at game start
    private static double ballYPos = height / 2 ;

    // ---------- POSITION BRIQUES   ----------
    private double brickX = 0 ;
    private double brickY = 0;

    // ---------- ATTRIBUTS BREAKOUT ----------
    private boolean gameStarted = false;
    private Level l = new Level();
    private MenuLevel levelSelection = new MenuLevel() ;
    private MenuPrincipal menu = new MenuPrincipal();
    private MenuPause menuPause;
    private gameOver gameOver;
    private Scene sceneMainMenu;
    private Scene sceneJeu;
    private Timeline tl;

// ---------- ATTRIBUTS STYLE ----------
    private Image brickImage;
    private Image[] brickImages = new Image[3]; //tableau pour précharger les images
    private Image racketImage;
    private Image[] racketImages = new Image[3]; //tableau pour précharger les images
    private BackgroundMusic bgMusic = new BackgroundMusic();

    // ---------- ATTRIBUTS STYLE MONDE ----------
    private Image backgroundWorld;
    private Image ballWorld;


    // ---------- GETTER ----------
    public int getWidth(){ return width ; }
    public int getHeight(){ return height ; }
    public double getRaquetteXPos(){ return this.racketXPos ;}
    public double getRaquetteYPos(){ return this.racketYPos ;}
    public int getLevelScore(){ return l.getScore().getCurrentScore();}

    // ---------- FONCTIONS PRINCIPALES ----------
    @Override
    public void start(Stage stage) throws Exception {
        //On initialise le menu pause
        menuPause = new MenuPause(
            this::resume,
            this::restartLevel,
            () -> showMainMenu(stage)
        );
        
        // Création d'une scène pour le menu principal
        sceneMainMenu = new Scene(menu.getMenuBox(), width, height);
        stage.setScene(sceneMainMenu);
        stage.show();

        // Ajout du event handler pour quitter le jeu
        menu.getBoutonQuitter().setOnAction(e -> {
            System.exit(0); // Exit the JVM
        });

        // Ajout du gestionnaire d'événements pour le bouton Niveaux
        menu.getBoutonNiveaux().setOnAction(event -> {
            // ---------- AFFICHAGE MENU LEVEL ---------- 
            showLevelSelection(stage, sceneMainMenu);
        });
        
        // Ajout du event handler pour commencer le jeu
        // Modification du gestionnaire d'événements pour le bouton Jouer
        menu.getBoutonJouer().setOnAction(event -> { 
            startGame(stage, 1); // Commence le jeu au niveau 1 par défaut
        });
    }

    private void startGame(Stage stage, int level){
        // ---------- MASQUER LE MENU PAUSE --------
        menuPause.hideMenu();

        //Initialistion de GameOver
        gameOver = new gameOver();
        gameOver.setStage(stage);


        // ---------- SET LEVEL ----------
        l.setCurrentLevel(level);

        // ---------- PROPRIETES INITIAL DE LA BALLE ----------
        l.getBall().resetToBallDefault(); 
        l.getBall().changeColor(l.getColorForLevel(level));


        // ---------- FENETRE POUR JOUER ------------
        StackPane gameContent = new StackPane();
        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        tl = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc)));
        tl.setCycleCount(Timeline.INDEFINITE);

        canvas.setOnMouseClicked(e -> gameStarted = true);
        if(!bgMusic.isMusicPlaying()){
                bgMusic.playBackgroundMusic();
            }
        });


        //on vide gameContent
        gameContent.getChildren().clear();
        //on superpose menuPause sur canvas
        gameContent.getChildren().addAll(canvas,menuPause);

        //créer la scène de jeu
        sceneJeu = new Scene(gameContent, width, height);
        stage.setScene(sceneJeu);
        configurePauseControl(sceneJeu);
      
        stage.setTitle("Breakout");

        // ---------- DETECTION SAISIE TOUCHE ----------
        l.isPress(sceneJeu);

        l.isPress(sceneJeu);

        Level gameLevel = new Level();
        gameLevel.initializeLevel(level);

        stage.show();
        tl.play();
        try {
            backgroundWorld = new Image(getClass().getResource("/org/openjfx/images/world_" + String.valueOf(l.getCurrentLevel()) + "/background_world_" + String.valueOf(l.getCurrentLevel()) + ".png").toExternalForm());
        } catch (Exception e) {
            backgroundWorld = new Image(getClass().getResource("/org/openjfx/images/world_1/background_world_1.png").toExternalForm());
        }
        try {
            ballWorld = new Image(getClass().getResource("/org/openjfx/images/world_" + String.valueOf(l.getCurrentLevel()) + "/ball_world_" + String.valueOf(l.getCurrentLevel()) +".png").toExternalForm());
        } catch (Exception e) {
            ballWorld = new Image(getClass().getResource("/org/openjfx/images/world_1/ball_world_1.png").toExternalForm());
        }
        loadBricksImages();
        loadRacketImages();
    }



    private void run(GraphicsContext gc) {
        // black background: TODO add better graphics using layers.
		gc.setFill(Color.BLACK); 
		gc.fillRect(0, 0, width, height);
		gc.setFill(Color.WHITE);
		gc.setFont(Font.font(25));
        gc.setFill(Color.WHITE);
        
        if(menuPause.pausedProperty().get()){
          return;
        }

		if(gameStarted) {

            // ---------- AFFICHAGE RAQUETTE ----------
            gc.setFill(l.getRaquette().getRacketColor());
            gc.fillRect(racketXPos - l.getRaquette().getRacketWidth()/2, racketYPos - l.getRaquette().getRacketHeight()/2, l.getRaquette().getRacketWidth(), l.getRaquette().getRacketHeight());
            gc.setFill(Color.WHITE);
            gc.fillText("Dash : " + l.getRaquette().getRacketDash(), width/2, height/2+30);

            // ---------- MOUVEMENT DE LA RAQUETTE ----------
            racketXPos = l.racketMovement(racketXPos, width); 

            // ---------- DASH ET COOLDOWN DE LA RAQUETE ----------
            l.dash();
   
            // ---------- AFFICHAGE BALLE ----------
            gc.fillOval(ballXPos, ballYPos, l.getBall().getBallSize(), l.getBall().getBallSize());

            // ---------- MOUVEMENT DE LA BALLE ----------
            ballXPos = l.ballMovementX(ballXPos,width) ;
            ballYPos = l.ballMovementY(ballYPos, ballXPos, racketXPos, racketYPos) ;

            // ---------- AFFICHAGE BRIQUES ----------
            this.afficheBricks(gc);

            // ---------- COLLISION BALLE/BRIQUES ----------
            l.updateBrick(ballXPos, ballYPos);

            // ---------- AFFICHAGE SCORE ----------
            gc.setFill(Color.WHITE);
            gc.fillText("Score: " + l.getScore().getCurrentScore(), width/2, height/2);
            gc.setFont(Font.font(25));
            gc.fillText(" High Score: " + l.getScore().getHighScore(),100 , 50);

            // ---------- GAME OVER ET UPDATE LE LEVEL ----------
            if(isGameOver()){
                System.out.println(l.getCurrentLevel());
                GameOver();
                l.setCurrentLevel(l.getCurrentLevel());
            }
            else{
                // ---------- NEXT LEVEL ----------
            l.nextLevel() ;
            }

		} else {
			gc.setStroke(Color.YELLOW);
			gc.setTextAlign(TextAlignment.CENTER);
			gc.strokeText("Click to Start", width / 2, height / 2);
			ballXPos = width / 2;
			ballYPos = height / 2;
		}

	}

    public static void main(String[] args) {
        launch(args);
    }


    // ---------- FONCTIONS ANNEXE ----------
    // TODO : Reset du nombre de dash, de la position de la raquette et des briques
    public boolean isGameOver(){
        if ((ballYPos > height) || (ballYPos > racketYPos)) {
            return true;
        }
        return false;   
    }
    public void GameOver(){
            gameStarted = false; // Fin de partie si la balle dépasse l'écran en bas
            resetBallPos();
            tl.stop();
            gameOver.showGameOver(this.getLevelScore(), this::restartLevel2, () -> showMainMenu(gameOver.getStage()));
            
            Scene gameOverScene = new Scene(gameOver, width, height);
            
            gameOver.getStage().setScene(gameOverScene);
            
            l.getScore().resetScore();

    }

    //---------- MISE EN PLACE DES BRIQUE SELON LEUR COULEUR-------------
    public void afficheBricks(GraphicsContext gc){
        for (int i = 0; i < l.getBricksRows(); i++) {
            for (int j = 0; j < l.getBricksCols(); j++) {
                if (l.getBricks()[i][j].getExist()) {
                    brickX = j * (l.getBricks()[i][j].getBrickWidth()+ 5);
                    brickY = i * (l.getBricks()[i][j].getBrickHeight() + 5);
                    gc.setFill(l.getBricks()[i][j].getColor()); // prendre la couleur de chaque brick
                    gc.fillRect(brickX, brickY, l.getBricks()[i][j].getBrickWidth(), l.getBricks()[i][j].getBrickHeight());
                }
            }
        }
    }

    // ---------- RESET DE LA POSITION DE LA BALLE ----------
    public static void resetBallPos(){
        ballXPos = width / 2; //reset position de la balle
        ballYPos = height / 2;
    }

    // ---------- RESET DE LA POSITION DE LA RAQUETTE --------
    public static void resetRacketPos(){
        racketXPos = width / 2.;
    }

    //----------- RESET DE SCENE POUR GAME OVER -----------
    public void setScene(Scene scene){
        Stage primStage = (Stage) sceneJeu.getWindow();
        primStage.setScene(scene);
    }

    // ---------- AFFICHAGE MENU LEVEL ---------- 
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

    // --------- AFFICHAGE MENU PRINCIPAL ---------
    public void showMainMenu(Stage stage) {    
       stage.setScene(sceneMainMenu);
       gameStarted = false;

    }

    public void resetAll(){
        gameStarted = false;
        l.getRaquette().resetDashAndCD();
        l.getRaquette().resetColorAndSpeed();
        resetRacketPos();
        l.setTab();     
        l.getScore().resetScore();
    }
    

    //---------FONCTIONS POUR LE MENU PAUSE---------
        public void restartLevel(){
            menuPause.hideMenu(); //on ferme le menu pause
            resetAll();
            gameStarted = false;
            tl.play();
        }

        public void restartLevel2(){
            resetAll();
            tl.play();

            Stage stage = gameOver.getStage();
            startGame(stage, l.getCurrentLevel());
        }

        public void resume(){
            menuPause.hideMenu();
            tl.play();
        }

        //fonction pour afficher le menu PAUSE quand on appuie sur ECHAP
        private void configurePauseControl(Scene scene) {
            scene.addEventFilter(KeyEvent.KEY_PRESSED, event -> { //ajout d'un filtre d'event
                if (event.getCode() == KeyCode.ESCAPE) {
                    if(gameStarted){
                        if (!menuPause.pausedProperty().get()) { //si le jeu n'est pas en pause
                        //on stop la timeline et on affiche le menu
                            tl.pause(); 
                            menuPause.showPauseMenu();
                        }else{
                            event.consume();
                        }
                    }          
                    event.consume(); //empêche les autres gestionnaires de recevoir ECHAP   
                }                    //quand échap est pressée
            });
        }
}
