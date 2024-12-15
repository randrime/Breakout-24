// ---------- TOUT CE QUI PERMET D'AFFICHER ET DE METTRE A JOUR L'AFFICHAGE  ----------
package org.openjfx;

import org.openjfx.controller.BallController;
import org.openjfx.controller.MenuPauseController;
import org.openjfx.controller.RacketController;
import org.openjfx.model.BackgroundMusic;
import org.openjfx.model.Ball;
import org.openjfx.model.Level;
import org.openjfx.model.MenuLevel;
import org.openjfx.model.MenuPause;
import org.openjfx.model.MenuPrincipal;
import org.openjfx.view.BackgroundView;
import org.openjfx.view.BallView;
import org.openjfx.view.BricksView;
import org.openjfx.view.MainMenuView;
import org.openjfx.view.RacketView;
import org.openjfx.view.ScoreView;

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
    private Scene sceneMainMenu;
    private Scene sceneJeu;
    private Timeline tl;
    private BackgroundView bgView;
    private MainMenuView mainMenuView;
    private RacketController racketController;
    private MenuPauseController pauseController;
    // ---------- ATTRIBUTS BALLE ----------
    private Ball ball;
    private BallView ballView;
    private BallController ballController;

    // ---------- ATTRIBUTS STYLE ----------
    private BackgroundMusic bgMusic = new BackgroundMusic();

    // ---------- GETTER ----------
    public int getWidth(){ return width ; }
    public int getHeight(){ return height ; }
    public double getRaquetteXPos(){ return this.racketXPos ;}
    public double getRaquetteYPos(){ return this.racketYPos ;}

    // ---------- FONCTIONS PRINCIPALES ----------
    @Override
    public void start(Stage stage) throws Exception {
        //On initialise le menu pause
        menuPause = new MenuPause(
            () -> pauseController.resume(),
            this::restartLevel,
            () -> mainMenuView.showMainMenu(stage)
        );

        // Création d'une scène pour le menu principal
        sceneMainMenu = new Scene(menu.getMenuBox(), width, height);
        sceneMainMenu.getStylesheets().add("org/openjfx/styles.css"); // Connecter le stylesheet à la VBox
        stage.setScene(sceneMainMenu);
        stage.show();

        this.mainMenuView = new MainMenuView(bgMusic, sceneMainMenu);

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
        gameStarted = false;
        // ---------- MASQUER LE MENU PAUSE --------
        menuPause.hideMenu();

        // ---------- SET LEVEL ----------
        l.setTab(level);

        // ---------- PROPRIETES INITIALES DE LA BALLE ----------
        l.getBall().resetToBallDefault(); 
        l.getBall().changeColor(l.getColorForLevel(level));

        // ---------- FENETRE POUR JOUER ------------
        StackPane gameContent = new StackPane();
        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        tl = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc)));
        tl.setCycleCount(Timeline.INDEFINITE);

        canvas.setOnMouseClicked(e -> {
            gameStarted = true;
            pauseController.setGameStarted(true);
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
        this.pauseController = new MenuPauseController(tl, menuPause);
        pauseController.configurePauseControl(sceneJeu);
      
        stage.setTitle("Breakout");

        racketController = new RacketController(l.getRaquette());
        ballController = new BallController(l.getBall(), l.getRaquette());

        // ---------- DETECTION SAISIE TOUCHE ----------
        racketController.isPress(sceneJeu);

        Level gameLevel = new Level();
        gameLevel.initializeLevel(level);

        stage.show();
        tl.play();
    
        BricksView.loadBricksImages(l.getCurrentLevel());
        RacketView.loadRacketImages(l.getCurrentLevel());
        bgView = new BackgroundView(String.valueOf(l.getCurrentLevel()), l.getCurrentLevel(), width, height);
        ballView = new BallView(String.valueOf(l.getCurrentLevel()), l.getCurrentLevel());
    }

    private void run(GraphicsContext gc) {  
        // ---------- AFFICHAGE FENETRE JOUER ----------
		gc.setFill(Color.BLACK); 
		gc.fillRect(0, 0, width, height);
		gc.setFill(Color.WHITE);
		gc.setFont(Font.font(25));
        gc.setFill(Color.WHITE);
        
        if(menuPause.pausedProperty().get()){
          return;
        }

		if(gameStarted) {
            // ---------- AFFICHAGE BACKGROUND ----------
            bgView.drawBackground(gc);
            
            // ---------- AFFICHAGE RAQUETTE ----------
            RacketView.drawRacket(gc, l.getRaquette(), racketXPos, width);

            // ---------- DASH ET COOLDOWN DE LA RAQUETE ----------
            racketController.dash();
   
            // ---------- AFFICHAGE BALLE ----------
            ballView.drawBall(gc, ballXPos, ballYPos, l);

            // ---------- MOUVEMENT DE LA RAQUETTE ----------
            racketXPos = racketController.racketMovement(racketXPos, width); 

            // ---------- MOUVEMENT DE LA BALLE ----------
            ballXPos = ballController.ballMovementX(ballXPos,width) ;
            ballYPos = ballController.ballMovementY(ballYPos, ballXPos, racketXPos, racketYPos) ;
             
            // ---------- GAME OVER ----------
            // TODO : tout ce qui est en rapport avec le gameover
            isGameOver();

            // ---------- AFFICHAGE BRIQUES ----------
            BricksView.drawBricks(gc, l.getBricks(), l.getBricksRows(), l.getBricksCols(), l.getCurrentLevel());

            // ---------- COLLISION BALLE/BRIQUES ----------
            l.updateBrick(ballXPos, ballYPos);

            // ---------- AFFICHAGE SCORE ----------
            ScoreView.drawScore(gc, l.getScore(), width, height);

            // ---------- NEXT LEVEL ----------
            l.nextLevel() ;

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
    public void isGameOver(){
        if ((ballYPos > height) || (ballYPos > racketYPos)) {
            gameStarted = false; // Fin de partie si la balle dépasse l'écran en bas
            resetBallPos();
            l.getScore().resetScore();
            ballController.resetBall(); // Réinitialise les propriétés de la balle
            bgMusic.stopMusic();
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

    // ---------- AFFICHAGE MENU LEVEL ---------- 
    private void showLevelSelection(Stage stage, Scene sceneMenu) {
        MenuLevel levelSelection = new MenuLevel();
        Scene levelScene = new Scene(levelSelection.getLevelBox(), width, height);
        levelScene.getStylesheets().add("org/openjfx/styles.css"); // Connecter le stylesheet à la VBox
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

    //---------FONCTIONS POUR LE MENU PAUSE---------
        public void restartLevel(){
            bgMusic.stopMusic();
            menuPause.hideMenu(); //on ferme le menu pause

            resetBallPos();
            l.getRaquette().resetDashAndCD();
            l.getRaquette().resetColorAndSpeed();
            resetRacketPos();
            l.setTab(l.getCurrentLevel());     
            l.getScore().resetScore();
            ballController.resetBall();

            gameStarted = false;
            tl.play();
        }
}
