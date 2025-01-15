// ---------- TOUT CE QUI PERMET D'AFFICHER ET DE METTRE A JOUR L'AFFICHAGE  ----------
package org.openjfx;

import org.openjfx.controller.BackgroundMusic;
import org.openjfx.controller.Keyboard;
import org.openjfx.controller.LectureNiveaux;
import org.openjfx.model.Level;
import org.openjfx.view.BackgroundView;
import org.openjfx.view.BallView;
import org.openjfx.view.BricksView;
import org.openjfx.view.LevelMenuView;
import org.openjfx.view.MainMenuView;
import org.openjfx.view.MenuLevel;
import org.openjfx.view.MenuOptions;
import org.openjfx.view.MenuPause;
import org.openjfx.view.MenuPrincipal;
import org.openjfx.view.MenuScore;
import org.openjfx.view.RacketView;
import org.openjfx.view.ScoreView;
import org.openjfx.view.gameOver;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.*;
import javafx.scene.canvas.*;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 * Classe principale du jeu BreakOut
 */
/**
 * Classe principale du jeu BreakOut
 */
public class BreakOut extends Application {

    /** Largeur de la fenetre de jeu */
    private static final int width = 1200;
    /** Hauteur de la fenetre de jeu */
	private static final int height = 968;
    /** Largeur du canvas de jeu */
    private static final int gameWidth = (width*85)/100 ;
    /** Position de la raquette en X */
    private static double racketXPos = width / 2.;
    /** Position de la raquette en Y */
	private double racketYPos = height - 40 ;
    /** Position de la balle en X */
    private static double ballXPos = gameWidth / 2 ;
    /** Position de la balle en Y */
    private static double ballYPos = height / 2 ;
    /** Indique si le jeu a commencé */
    private boolean gameStarted = false;
    /** Menu de selection de niveau */
    private MenuLevel levelSelection = new MenuLevel();
    /** Menu principal */
    private MenuPrincipal menu = new MenuPrincipal();
    /** Musique de fond */
    private BackgroundMusic bgMusic = new BackgroundMusic();
    /** Nouveau niveau */
    private Level level = new Level(bgMusic);
    /** Menu Options */
    private MenuOptions options = new MenuOptions(bgMusic);
    /** Scene du menu options */
    private Scene sceneOptions = new Scene(options.getMenuBox(), width, height);
    /** Menu de pause*/
    private MenuPause menuPause;
    /** Menu de pause après une nouvelle vie */
    private MenuPause menuPauseAfterNewLife;
    /** Menu de score */
    private MenuScore menuScore; 
    /** Menu de Game Over */
    private gameOver gameOver;
    /** Scene du menu principal */
    private Scene sceneMainMenu;
    /** Scene du jeu */
    private Scene sceneJeu;
    /** Timeline de jeu */
    private Timeline timeline;
    /** Canvas de background */
    private BackgroundView bgView;
    /** Canvas principal */
    private MainMenuView mainMenuView;
    /** VBox d'informations */
    private VBox infoColonne = new VBox(10);
    /** Clavier */
    private Keyboard keyboard;
    /** Menu de selection de niveau */
    private LevelMenuView levelMenuView = new LevelMenuView(width, height, levelSelection);
    /** Vue de la balle */
    private BallView ballView;
    

    /** Constructeur de la classe BreakOut */
    public BreakOut(){super();}

    /**
     * Fonction qui démarre l'application (initialise les éléments graphiques)
     * @param stage La scène du jeu
     */
    @Override
    public void start(Stage stage) throws Exception {
        menuPause = new MenuPause(
            bgMusic,
            () -> keyboard.resume(),
            this::restartLevel,
            () -> mainMenuView.showMainMenu(stage),
            () -> mainMenuView.showOptions(stage, options, sceneOptions, sceneJeu)
        );
        menuPauseAfterNewLife = new MenuPause(bgMusic, () -> keyboard.resume());
        menuScore = new MenuScore(level.getScore());
        sceneMainMenu = new Scene(menu.getMenuBox(), width, height);
        sceneMainMenu.getStylesheets().add("org/openjfx/styles.css");
        stage.setScene(sceneMainMenu);
        stage.show();
        bgMusic.playMenuMusic();

        this.mainMenuView = new MainMenuView(bgMusic, sceneMainMenu);
        menu.getBoutonQuitter().setOnAction(e -> {
            bgMusic.playSoundEffect("button");
            System.exit(0);
        });

        menu.getBoutonOptions().setOnAction(e -> {
            mainMenuView.showOptions(stage, options, sceneOptions, mainMenuView.getScene());
        });

        menu.getBoutonEditeur().setOnAction(e ->{
            bgMusic.playSoundEffect("button");
            showLevelEditor(stage);
        });

        menu.getBoutonNiveaux().setOnAction(event -> {
            bgMusic.playSoundEffect("button");
            MenuLevel.showLevelEditorBtn = LectureNiveaux.fileCheck();
            levelMenuView.showLevelSelection(bgMusic, stage, sceneMainMenu, this::startGame);
        });

        menu.getBoutonMeilleursScores().setOnAction(event->{bgMusic.playSoundEffect("button");showMenuScore(stage);}); 
        menu.getBoutonJouer().setOnAction(event -> {
            bgMusic.playSoundEffect("button");
            startGame(stage, 1);
        });
    }

    /**
     * Fonction qui démarre le jeu à un niveau donné
     * @param stage La scène du jeu
     * @param level Le niveau auquel démarrer le jeu
     */
    public void startGame(Stage stage, int level){
        gameStarted = false; 
        int levelActuelle;
        if(level>10 && level != 20){ levelActuelle = level-10; }
        else{ levelActuelle = level; }
        menuPause.hideMenu();
        menuPauseAfterNewLife.hideMenu();
        gameOver = new gameOver();
        gameOver.getStylesheets().add("org/openjfx/styles.css");
        gameOver.setStage(stage);
        this.level.setTab(level);
        this.level.getBall().resetToBallDefault();
        StackPane gameContent = new StackPane();
        Canvas canvas = new Canvas(gameWidth, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        // CODE POUR LA COLONNE D'INFO
        infoColonne.setPrefSize(width*0.15, height);
        Image backgroundImage = new Image("https://static.vecteezy.com/ti/vecteur-libre/p2/7233624-brique-noir-mur-texture-fond-brique-sombre-motif-bloc-pierre-structure-toile-de-fond-mur-brique-sombre-modele-realiste-abstrait-moderne-fond-d-ecran-conception-illustrationle-vectoriel.jpg");
        BackgroundImage bgImage = new BackgroundImage(backgroundImage, null, null, null, new BackgroundSize(100, 100, true, true, false, true));
        Background bgMenu = new Background(bgImage);
        infoColonne.setBackground(bgMenu);

        infoColonne.setStyle("-fx-padding: 15;");

        timeline = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc)));
        timeline.setCycleCount(Timeline.INDEFINITE);
        canvas.setOnMouseClicked(e -> {
            gameStarted = true;
            keyboard.setGameStarted(true);
            bgMusic.stopMenuMusic();
            if(!bgMusic.isMusicPlaying()){
                bgMusic.playSoundEffect("start");
                bgMusic.playBackgroundMusic(this.level);
            }
        });

        gameContent.getChildren().clear();
        gameContent.getChildren().addAll(infoColonne, canvas,menuPause);

        sceneJeu = new Scene(gameContent, width, height);
        stage.setScene(sceneJeu);
        this.keyboard = new Keyboard(this.level.getRaquette(),timeline, menuPause);
        keyboard.configurePauseControl(sceneJeu);
        stage.setTitle("Breakout");;
        keyboard.isPress(sceneJeu);

        Level gameLevel = new Level(bgMusic);
        gameLevel.initializeLevel(levelActuelle);

        stage.show();
        timeline.play();
    
        BricksView.loadBricksImages(this.level.worldLevel());
        RacketView.loadRacketImages(this.level.worldLevel());
        bgView = new BackgroundView(String.valueOf(this.level.worldLevel()), this.level.worldLevel(), width, height);
        ballView = new BallView(String.valueOf(this.level.worldLevel()), this.level.worldLevel());
    }

    /**
     * Fonction qui gère l'affichage et le fonctionnement du jeu
     * @param gc Le contexte graphique sur lequel dessiner
     */
    private void run(GraphicsContext gc) {
        // ---------- AFFICHAGE FENETRE JOUER ----------
		gc.setFill(Color.BLACK); 
		gc.fillRect(0, 0, width, height);
		gc.setFill(Color.WHITE);
		gc.setFont(Font.font(25));
        gc.setFill(Color.WHITE);
        
        if(menuPause.pausedProperty().get()) return;

		if(gameStarted) {
            bgView.drawBackground(gc);
            RacketView.drawRacket(gc, this.level.getRaquette(), racketXPos, gameWidth);
            keyboard.dash();
            ballView.drawBall(gc, ballXPos, ballYPos, this.level);
            racketXPos = keyboard.racketMovement(racketXPos, gameWidth); 
            ballXPos = this.level.getBall().ballMovementX(ballXPos, gameWidth) ;
            ballYPos = this.level.getBall().ballMovementY(ballYPos, ballXPos, racketXPos, racketYPos) ;
            BricksView.drawBricks(gc, this.level.getBricks(), this.level.getBricksRows(), this.level.getBricksCols(), this.level.getCurrentLevel());
            this.level.updateBrick(ballXPos, ballYPos);
            // CODE POUR LA COLONNE D'INFO
            infoColonne.getChildren().clear();
            ScoreView.drawScore(gc, this.level.getScore(), this.level.getCurrentLevel(), infoColonne);
            Label leveLabel = new Label("Niveau : "+level.getCurrentLevel()) ;
            Label dashLabel = new Label("Dash : "+level.getRaquette().getRacketDash()) ;
            Label stockball = new Label("Stock Ball : "  + this.level.getStockBall()) ;
            leveLabel.setStyle("-fx-text-fill: #00FF00;");
            dashLabel.setStyle("-fx-text-fill: #00FF00;");
            stockball.setStyle("-fx-text-fill: #00FF00;");
            infoColonne.getChildren().addAll(leveLabel, dashLabel, stockball) ;
            if(isGameOver()){
                GameOver();
                this.level.setCurrentLevel(this.level.getCurrentLevel());
            }
            else this.level.nextLevel() ;
        }
        else {
            gc.setStroke(Color.YELLOW);
            gc.setTextAlign(TextAlignment.CENTER);
            gc.strokeText("Cliquer pour démarrer", gameWidth / 2, height / 2);
            ballXPos = gameWidth / 2;
            ballYPos = height / 2;
        }
    }

    /**
     * Fonction qui vérifie si la partie est perdue
     * @return {@code true} si la partie est perdue, {@code false} sinon
     */
    public boolean isGameOver(){
        if ((ballYPos > height) || (ballYPos > racketYPos)) {
            if(this.level.getStockBall()>0){
                resetBallPos();
                resetRacketPos();
                this.level.removeBallFromStock();
                timeline.pause();
                menuPauseAfterNewLife.showPauseMenu();
                return false;
            }
            return true;
        }
        return false;   
    }

    /**
     * Fonction qui gère le cas de Game Over
     */
    public void GameOver(){
        gameStarted = false;
        resetBallPos();
        timeline.stop();
        bgMusic.playSoundEffect("over");
        gameOver.showGameOver(bgMusic, this.getLevelScore(), /*this::restartLevel2, */() -> mainMenuView.showMainMenu(gameOver.getStage()), this);

        gameOver.showGameOver(bgMusic, this.getLevelScore(), /*this::restartLevel2, */() -> mainMenuView.showMainMenu(gameOver.getStage()), this);
        Scene gameOverScene = new Scene(gameOver, width, height);
            
        gameOver.getStage().setScene(gameOverScene);
        this.level.getScore().resetScore();
        this.level.getBall().resetToBallDefault();
        bgMusic.stopMusic();
    }

    /**
     * Fonction qui reset la position de la balle
     */
    public static void resetBallPos(){
        ballXPos = gameWidth / 2;
        ballYPos = height / 2;
    }

    /**
     * Fonction qui reset la position de la raquette
     */
    public static void resetRacketPos(){racketXPos = gameWidth / 2;}

    /**
     * Fonction qui démarre le jeu à partir de l'éditeur de niveaux
     * @param stage La scène du jeu
     */
    public void playEditorLevel(Stage stage){startGame(stage,20);}

    /**
     * Fonction qui affiche le menu des meilleurs scores
     * @param stage La scène du jeu
     */
    private void showMenuScore(Stage stage) {
        menuScore = new MenuScore(this.level.getScore());
        Scene sceneScore = new Scene(menuScore.getScoreBox(), width, height);
        sceneScore.getStylesheets().add("org/openjfx/styles.css");
        stage.setScene(sceneScore);
        gameStarted = false;
        menuScore.getBtnRetour().setOnAction(e -> {
            bgMusic.playSoundEffect("button");
            stage.setScene(sceneMainMenu);
        });
    }

    /**
     * Fonction qui affiche l'éditeur de niveaux
     * @param stage La scène du jeu
     */
    private void showLevelEditor(Stage stage){
        EditeurNiveau editor = new EditeurNiveau();
        editor.show(stage, sceneMainMenu,this);
    } 

    /**
     * Fonction qui redémarre le niveau actuel
     */
    public void restartLevel(){
        bgMusic.stopMusic();
        menuPause.hideMenu();

        resetBallPos();
        this.level.getRaquette().resetDashAndCD();
        this.level.getRaquette().resetSpeed();
        resetRacketPos();
        this.level.setTab(this.level.getCurrentLevel());     
        this.level.getScore().resetScore();
        this.level.getBall().resetToBallDefault();

        gameStarted = false;
        timeline.play();
    }

    /**
     * Fonction lancant l'application
     * @param args Les arguments de la ligne de commande
     */
    public static void main(String[] args) {launch(args);}

    // GETTERS

    /**
     * Fonction qui retourne la largeur de la fenêtre
     * @return {@code width} La largeur de la fenêtre
     */
    public int getWidth(){ return width;}
    /**
     * Fonction qui retourne la hauteur de la fenêtre
     * @return {@code height} La hauteur de la fenêtre
     */
    public int getHeight(){ return height;}

    /**
     * Fonction qui retourne la position de la raquette en X
     * @return {@code racketXPos} La position de la raquette en X
     */
    public double getRaquetteXPos(){ return racketXPos;}

    /**
     * Fonction qui retourne la position de la raquette en Y
     * @return {@code racketYPos} La position de la raquette en Y
     */
    public double getRaquetteYPos(){ return this.racketYPos;}

    /**
     * Fonction qui retourne la position de la balle en X
     * @return {@code ballXPos} La position de la balle en X
     */
    public int getLevelScore(){ return this.level.getScore().getCurrentScore();}

    /**
     * Fonction qui retourne la position de la balle en X
     * @return {@code ballXPos} La position de la balle en X
     */
    public Level getLevel(){return this.level;} 
}
