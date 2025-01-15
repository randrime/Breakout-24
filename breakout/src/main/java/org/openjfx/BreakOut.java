// ---------- TOUT CE QUI PERMET D'AFFICHER ET DE METTRE A JOUR L'AFFICHAGE  ----------
package org.openjfx;

import java.io.File;

import org.openjfx.controller.BallController;
import org.openjfx.controller.MenuPauseController;
import org.openjfx.controller.RacketController;
import org.openjfx.model.BackgroundMusic;
import org.openjfx.model.Ball;
import org.openjfx.model.Level;
import org.openjfx.model.MenuLevel;
import org.openjfx.model.MenuOptions;
import org.openjfx.model.MenuPause;
import org.openjfx.model.MenuPrincipal;
import org.openjfx.model.MenuScore;
import org.openjfx.model.gameOver;
import org.openjfx.view.BackgroundView;
import org.openjfx.view.BallView;
import org.openjfx.view.BricksView;
import org.openjfx.view.LevelMenuView;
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
	private static final int height = 968;

    // ---------- POSITION RAQUETTE ----------
    private static double racketXPos = width / 2.;
	private double racketYPos = height - 40 ;

    // ---------- POSITION BALLE ----------
    private static double ballXPos = width / 2 ; // ball at the center at game start
    private static double ballYPos = height / 2 ;

    // ---------- POSITION BRIQUES   ----------
    private double brickX = 0 ;
    private double brickY = 0;
    
    // ---------- ATTRIBUTS STYLE ----------
    private BackgroundMusic bgMusic = new BackgroundMusic();

    // ---------- ATTRIBUTS BREAKOUT ----------
    private boolean gameStarted = false;
    private Level l = new Level();
    private MenuLevel levelSelection = new MenuLevel() ;
    private MenuPrincipal menu = new MenuPrincipal();
    private MenuPause menuPause;
    private MenuPause menuPauseAfterNewLife;
    private MenuScore menuScore; 
    private gameOver gameOver;
    private Scene sceneMainMenu;
    private MenuOptions options = new MenuOptions(bgMusic);
    private Scene sceneOptions = new Scene(options.getMenuBox(), width, height);
    private Scene sceneJeu;
    private Timeline tl;
    private BackgroundView bgView;
    private MainMenuView mainMenuView;
    private RacketController racketController;
    private MenuPauseController pauseController;
    private LevelMenuView levelMenuView = new LevelMenuView(width, height, levelSelection, bgMusic);
    // ---------- ATTRIBUTS BALLE ----------
    private Ball ball;
    private BallView ballView;
    private BallController ballController;

    // ---------- GETTER ----------
    public int getWidth(){ return width ; }
    public int getHeight(){ return height ; }
    public double getRaquetteXPos(){ return this.racketXPos ;}
    public double getRaquetteYPos(){ return this.racketYPos ;}
    public int getLevelScore(){ return l.getScore().getCurrentScore();}
    public Level getLevel(){return l;} 

    // ---------- FONCTIONS PRINCIPALES ----------
    @Override
    public void start(Stage stage) throws Exception {
        //On initialise le menu pause
        menuPause = new MenuPause(
            bgMusic,
            () -> pauseController.resume(),
            this::restartLevel,
            () -> mainMenuView.showMainMenu(stage),
            () -> mainMenuView.showOptions(stage, options, sceneOptions, sceneJeu)
        );
        menuPauseAfterNewLife = new MenuPause(bgMusic, () -> pauseController.resume());
        
        //On initialise le menu High score
        menuScore = new MenuScore(l.getScore());

        // Création d'une scène pour le menu principal
        sceneMainMenu = new Scene(menu.getMenuBox(), width, height);
        sceneMainMenu.getStylesheets().add("org/openjfx/styles.css"); // Connecter le stylesheet à la VBox
        stage.setScene(sceneMainMenu);
        stage.show();
        bgMusic.playMenuMusic();

        this.mainMenuView = new MainMenuView(bgMusic, sceneMainMenu);

        // Création d'une scène pour le menu des options
        menu.getBoutonOptions().setOnAction(event -> {
            mainMenuView.showOptions(stage, options, sceneOptions, mainMenuView.getScene());
        });

        // Ajout du event handler pour quitter le jeu
        menu.getBoutonQuitter().setOnAction(e -> {
            bgMusic.playSoundEffect("button");
            System.exit(0); // Exit the JVM
        });
        

        //Ajout du gestionnaire d'evenement pour le bouton d'editeur de niveaux 
        menu.getBoutonEditeur().setOnAction(e ->{
            bgMusic.playSoundEffect("button");
            showLevelEditor(stage);
        });

        // Ajout du gestionnaire d'événements pour le bouton Niveaux
        menu.getBoutonNiveaux().setOnAction(event -> {
            bgMusic.playSoundEffect("button");
            // a chaque fois que le bouton niveaux est ciquer on verifie si on peut afficher le bouton du niveaux editer
            MenuLevel.showLevelEditorBtn = fileCheck();

            // ---------- AFFICHAGE MENU LEVEL ----------
            levelMenuView.showLevelSelection(stage, sceneMainMenu, this::startGame);
        });

        //Ajout du gestionnaire d'évènements pour le boutons "Meilleures scores"
        menu.getBoutonMeilleursScores().setOnAction(event->{
            bgMusic.playSoundEffect("button");
            //---------Affichage du menu Meilleurs scores-------
            showMenuScore(stage);
        }); 
        
        // Ajout du event handler pour commencer le jeu
        // Modification du gestionnaire d'événements pour le bouton Jouer
        menu.getBoutonJouer().setOnAction(event -> { 
            bgMusic.playSoundEffect("button");
            startGame(stage, 1); // Commence le jeu au niveau 1 par défaut
        });
    }

    private void startGame(Stage stage, int level){
        gameStarted = false;
        // pour avoir le bon level. si le level donner est superieure a 10 le niveaux doit etre lu par un fichier sinon il est generer aleatoirement 
        int levelActuelle;
        if(level>10 && level != 20){ levelActuelle = level-10; }
        else{ levelActuelle = level; }

        // ---------- MASQUER LE MENU PAUSE --------
        menuPause.hideMenu();
        menuPauseAfterNewLife.hideMenu();
        //Initialistion de GameOver
        gameOver = new gameOver();
        gameOver.getStylesheets().add("org/openjfx/styles.css"); // Connecter le stylesheet à la VBox
        gameOver.setStage(stage);

        // ---------- SET LEVEL ----------
        l.setTab(level);

        // ---------- PROPRIETES INITIALES DE LA BALLE ----------
        l.getBall().resetToBallDefault();
        l.getBall().changeColor(l.getColorForLevel(levelActuelle));

        // ---------- FENETRE POUR JOUER ------------
        StackPane gameContent = new StackPane();
        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        tl = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc)));
        tl.setCycleCount(Timeline.INDEFINITE);

        canvas.setOnMouseClicked(e -> {
            gameStarted = true;
            pauseController.setGameStarted(true);
            bgMusic.stopMenuMusic();
            if(!bgMusic.isMusicPlaying()){
                bgMusic.playBackgroundMusic(l);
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
        gameLevel.initializeLevel(levelActuelle);

        stage.show();
        tl.play();
    
        BricksView.loadBricksImages(l.worldLevel());
        RacketView.loadRacketImages(l.worldLevel());
        bgView = new BackgroundView(String.valueOf(l.worldLevel()), l.worldLevel(), width, height);
        ballView = new BallView(String.valueOf(l.worldLevel()), l.worldLevel());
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

            // ---------- AFFICHAGE BRIQUES ----------
            BricksView.drawBricks(gc, l.getBricks(), l.getBricksRows(), l.getBricksCols(), l.getCurrentLevel());

            // ---------- COLLISION BALLE/BRIQUES ----------
            l.updateBrick(ballXPos, ballYPos);

            // ---------- AFFICHAGE SCORE ----------
            ScoreView.drawScore(gc, l.getScore(), l.getCurrentLevel(), width, height);

            // ---------- AFFICHAGE BALL EN STOCK -----------
            gc.setFill(Color.WHITE);
            gc.fillText("Stock Ball: " + l.getStockBall(), width/2, height/2+60);

            //-----------RETENTER DE JOUER-------------

            // ---------- GAME OVER ET UPDATE LE LEVEL ----------
            if(isGameOver()){
                GameOver();
                l.setCurrentLevel(l.getCurrentLevel());
            }
            else{
            // ---------- NEXT LEVEL ----------
            l.nextLevel() ;


		} 

        }else {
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

    //---------- FONCTION POUR GAMEOVER ----------
    //voir si jeu gameOver
    public boolean isGameOver(){
        if ((ballYPos > height) || (ballYPos > racketYPos)) {
            if(l.getStockBall()>0){ // si une balle est presente dans le stock
                resetBallPos(); // on repositione la balle
                resetRacketPos(); // on repositione la raquette
                l.removeBallFromStock(); // on enleve une balle du stock actuelle de balle
                tl.pause(); // on arrete le timeline
                menuPauseAfterNewLife.showPauseMenu(); // Pour le moment le menu pausse ne s'affiche pas donc pour continuer apres avec une nouvelle balle presser sur Esc et faire resume
                return false; // ce n'est pas gameOver c'est une nouvelle vie
            }
            return true;
        }
        return false;   
    }

    public void GameOver(){
            gameStarted = false; // Fin de partie si la balle dépasse l'écran en bas
            resetBallPos();
            tl.stop();

            gameOver.showGameOver(this.getLevelScore(), /*this::restartLevel2, */() -> mainMenuView.showMainMenu(gameOver.getStage()));
            //pour le moment le bouton restart augmenta la vitesse aucune idee pourquoi donc attention ne cliquez pas sur restart
            Scene gameOverScene = new Scene(gameOver, width, height);
            
            gameOver.getStage().setScene(gameOverScene);
            l.getScore().resetScore();
            ballController.resetBall(); // Réinitialise les propriétés de la balle
            bgMusic.stopMusic();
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

    //-----------------StartEditorLevel---------------------
    public void playEditorLevel(Stage stage){
        startGame(stage,20);
    }

    // --------- AFFICHAGE MENU MEILLEURS SCORE --------
    private void showMenuScore(Stage stage) {
        menuScore = new MenuScore(l.getScore());
        Scene sceneScore = new Scene(menuScore.getScoreBox(), width, height);
        sceneScore.getStylesheets().add("org/openjfx/styles.css");
        stage.setScene(sceneScore);
        gameStarted = false;
    
        // Gestionnaire d'événements pour le bouton de retour
        menuScore.getBtnRetour().setOnAction(e -> {
            bgMusic.playSoundEffect("button");
            stage.setScene(sceneMainMenu);
        });
    }

    private void showLevelEditor(Stage stage){
        EditeurNiveau editor = new EditeurNiveau();
        editor.show(stage, sceneMainMenu,this);
    }



    public void resetAll(){
        resetBallPos();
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

        // --------------VERIFIER SI LE FICHIER D"EDITEUR EST PRESENT------------
        public boolean fileCheck(){
            String file = "src/main/resources/org/openjfx/fichierNiveaux/niveaux20.txt";
            File filecheck = new File(file);
            if(filecheck.exists()){
                return true;
            }
            return false;
    } 
}
