// ---------- TOUT CE QUI PERMET D'AFFICHER ET DE METTRE A JOUR L'AFFICHAGE  ----------
package org.openjfx;

import java.io.File;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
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
	private static final int height = 968;

    // ---------- POSITION RAQUETTE ----------
    private double racketXPos = width / 2.;
	private double racketYPos = height - 40 ;

    // ---------- POSITION BALLE ----------
    private static double ballXPos = width / 2 ; // ball at the center at game start
    private static double ballYPos = height / 2 ;
    // ---------- POSITION BRIQUES   ----------
    private double brickX = 0 ;
    private double brickY = 0;

    // ---------- ATTRIBUTS BREAKOUT ----------
    private boolean gameStarted = false;

    private static Level l = new Level();
    private MenuLevel levelSelection = new MenuLevel() ;
    private MenuPrincipal menu = new MenuPrincipal();
    private MenuPause menuPause;
    private MenuPause menuPauseAfterNewLife;
    private MenuScore menuScore; 
    private gameOver gameOver;
    private Scene sceneMainMenu;
    private Scene sceneJeu;
    private Timeline tl;

    // ---------- ATTRIBUTS STYLE ----------
    private Image brickImage;
    private Image[] brickImages = new Image[4]; //tableau pour précharger les images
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
    public static Level getLevel(){return l;} 

    // ---------- FONCTIONS PRINCIPALES ----------
    @Override
    public void start(Stage stage) throws Exception {
        //charger l'image de fond

        //On initialise le menu pause
        menuPause = new MenuPause(
            this::resume,
            this::restartLevel,
            () -> showMainMenu(stage),
            () -> showOptions(stage, sceneJeu)
        );
        menuPauseAfterNewLife = new MenuPause(this::resume);
        
        //On initialise le menu High score
        menuScore = new MenuScore(l.getScore());

        // Création d'une scène pour le menu principal
        sceneMainMenu = new Scene(menu.getMenuBox(), width, height);
        sceneMainMenu.getStylesheets().add("org/openjfx/styles.css"); // Connecter le stylesheet à la VBox
        stage.setScene(sceneMainMenu);
        stage.show();
        bgMusic.playMenuMusic();

        // Création d'une scène pour le menu des options
        menu.getBoutonOptions().setOnAction(event -> {
            showOptions(stage, sceneMainMenu);
        });
        
        // Ajout du event handler pour quitter le jeu
        menu.getBoutonQuitter().setOnAction(e -> {
            bgMusic.playSoundEffect("button"); // Rajout du son lorsqu'on clique sur le bouton
            System.exit(0); // Exit the JVM
        });

        //Ajout du gestionnaire d'evenement pour le bouton d'editeur de niveaux 
        menu.getBoutonEditeur().setOnAction(e ->{
            showLevelEditor(stage);
        });

        // Ajout du gestionnaire d'événements pour le bouton Niveaux
        menu.getBoutonNiveaux().setOnAction(event -> {
            bgMusic.playSoundEffect("button"); // Rajout du son lorsqu'on clique sur le bouton

            // à chaque fois que le bouton niveaux est cliqué on vérifie si on peut afficher le bouton du niveaux editer
            MenuLevel.showLevelEditorBtn = fileCheck();

            // ---------- AFFICHAGE MENU LEVEL ---------- 
            showLevelSelection(stage, sceneMainMenu);
        });

        //Ajout du gestionnaire d'évènements pour le boutons "Meilleures scores"
        menu.getBoutonMeilleursScores().setOnAction(event->{
            //---------Affichage du menu Meilleurs scores-------
            showMenuScore(stage);
        }); 
        
        // Ajout du event handler pour commencer le jeu
        // Modification du gestionnaire d'événements pour le bouton Jouer
        menu.getBoutonJouer().setOnAction(event -> { 
            bgMusic.playSoundEffect("button"); // Rajout du son lorsqu'on clique sur le bouton
            startGame(stage, 1); // Commence le jeu au niveau 1 par défaut
        });
    }

    private void startGame(Stage stage, int level){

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

        // ---------- PROPRIETES INITIAL DE LA BALLE ----------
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
            bgMusic.stopMenuMusic();
            if(!bgMusic.isMusicPlaying()){
                bgMusic.playSoundEffect("start"); // Rajout du son lorsqu'on clique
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
        configurePauseControl(sceneJeu);
      
        stage.setTitle("Breakout");

        // ---------- DETECTION SAISIE TOUCHE ----------
        l.isPress(sceneJeu);

        Level gameLevel = new Level();
        gameLevel.initializeLevel(levelActuelle);

        stage.show();
        tl.play();

        /* ----- Remplacement par des fonctions dans Level -----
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
        */

        ballWorld = l.loadBall();
        backgroundWorld = l.loadBackground();
        l.loadBricksImages(brickImages);
        l.loadRacketImages(racketImages);
        // loadBricksImages(); Remplacement de la fonction par une fonction dans Level
        // loadRacketImages(); Remplacement de la fonciton par une fonciton dans Level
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
            if(l.getCurrentLevel() <= 10){ //background pour le monde 1
                if(backgroundWorld != null){
                    gc.drawImage(backgroundWorld, 0, 0, width, height); //adapte l'image à la taille de la fenêtre
                } else{
                    gc.setFill(Color.BLACK);
                    gc.fillRect(0, 0, width, height);
                }
            }
            
            // ---------- AFFICHAGE RAQUETTE ----------
            afficheRacket(gc);

            // ---------- MOUVEMENT DE LA RAQUETTE ----------
            racketXPos = l.racketMovement(racketXPos, width); 

            // ---------- DASH ET COOLDOWN DE LA RAQUETE ----------
            l.dash();
   
            // ---------- AFFICHAGE BALLE ----------
            if(l.getCurrentLevel() <= 10){ //balle pour le monde 1
                if(ballWorld != null){
                    gc.drawImage(ballWorld, ballXPos, ballYPos, l.getBall().getBallSize(), l.getBall().getBallSize());
                } else{
                    gc.setFill(l.getBall().getBallColor());
                    gc.fillOval(ballXPos, ballYPos, l.getBall().getBallSize(), l.getBall().getBallSize());
                }
            }
            
            // ---------- MOUVEMENT DE LA BALLE ----------
            ballXPos = l.ballMovementX(ballXPos,width, bgMusic) ;
            ballYPos = l.ballMovementY(ballYPos, ballXPos, racketXPos, racketYPos, bgMusic) ;

            // ---------- AFFICHAGE BRIQUES ----------
            this.afficheBricks(gc);

            // ---------- COLLISION BALLE/BRIQUES ----------
            l.updateBrick(ballXPos, ballYPos, bgMusic);

            // ---------- AFFICHAGE SCORE ----------
            gc.setFill(Color.WHITE);
            gc.fillText("Score: " + l.getScore().getCurrentScore(), width/2, height/2);
            gc.setFont(Font.font(25));
            gc.fillText(" High Score: " + l.getScore().getHighScore(l.getCurrentLevel()), 100, 50);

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

            gameOver.showGameOver(this.getLevelScore(), /*this::restartLevel2, */() -> showMainMenu(gameOver.getStage()));
            //pour le moment le bouton restart augmenta la vitesse aucune idee pourquoi donc attention ne cliquez pas sur restart
            Scene gameOverScene = new Scene(gameOver, width, height);
            
            gameOver.getStage().setScene(gameOverScene);
            l.getScore().resetScore();
            l.resetBall(); // Réinitialise les propriétés de la balle
            bgMusic.stopMusic();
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

                    
                Color brickColor = l.getBricks()[i][j].getColor();

                //On détermine en fonction du niveau et de la couleur
                if (l.getCurrentLevel() <= 10) {
                    // pour le monde 1
                    if (brickColor == Color.WHITE) {
                        brickImage = brickImages[0];
                    } else if (brickColor == Color.BLUE){
                        brickImage = brickImages[1];
                    } else if (brickColor == Color.VIOLET){
                        brickImage = brickImages[2];
                    } else if (brickColor == Color.RED){
                        brickImage = brickImages[3];
                    }
                    
                }
                
                // Afficher l'image de la brique
                if (brickImage != null) {
                    gc.drawImage(brickImage, brickX, brickY, l.getBricks()[i][j].getBrickWidth(), l.getBricks()[i][j].getBrickHeight());
                } else {
                    // Si l'image est null, afficher une brique colorée normalement
                    gc.setFill(brickColor);
                    gc.fillRect(brickX, brickY, l.getBricks()[i][j].getBrickWidth(), l.getBricks()[i][j].getBrickHeight());
                }

                }

                // Afficher l'image de la brique
                if (brickImage != null){
                    gc.drawImage(brickImage, brickX, brickY, l.getBricks()[i][j].getBrickWidth(), l.getBricks()[i][j].getBrickHeight());
                } else {
                    Color brickColor = l.getBricks()[i][j].getColor();
                    // Si l'image est null, afficher une brique colorée normalement
                    gc.setFill(brickColor);
                    gc.fillRect(brickX, brickY, l.getBricks()[i][j].getBrickWidth(), l.getBricks()[i][j].getBrickHeight());
                }

                }
            }
        }

    public void loadBricksImages(){
        if(l.getCurrentLevel() <= 10){
            try {
                brickImages[0] = new Image(getClass().getResource("/org/openjfx/images/world_" + String.valueOf(l.getCurrentLevel()) + "/brick_low.png").toExternalForm());
                brickImages[1] = new Image(getClass().getResource("/org/openjfx/images/world_" + String.valueOf(l.getCurrentLevel()) + "/brick_mid.png").toExternalForm());
                brickImages[2] = new Image(getClass().getResource("/org/openjfx/images/world_"+ String.valueOf(l.getCurrentLevel()) + "/brick_high.png").toExternalForm());
                brickImages[3] = new Image(getClass().getResource("/org/openjfx/images/world_"+ String.valueOf(l.getCurrentLevel()) + "/brick_bonus.png").toExternalForm());
            }
            catch(Exception e){
                brickImages[0] = new Image(getClass().getResource("/org/openjfx/images/world_1/brick_low.png").toExternalForm()); 
                brickImages[1] = new Image(getClass().getResource("/org/openjfx/images/world_1/brick_mid.png").toExternalForm());
                brickImages[2] = new Image(getClass().getResource("/org/openjfx/images/world_1/brick_high.png").toExternalForm());
                brickImages[3] = new Image(getClass().getResource("/org/openjfx/images/world_1/brick_bonus.png").toExternalForm());
            }
            
        }
    }

    public void afficheRacket(GraphicsContext gc){
        Color racketColor = l.getRaquette().getRacketColor();

        //on détermine en focntion de la couleur de la raquette
        if (racketColor == Color.BLUE) { //par défaut
            racketImage = racketImages[0];
        } else if (racketColor == Color.GREEN) { //en dash
            racketImage = racketImages[1];
        } else if (racketColor == Color.RED) { //en cooldown
            racketImage = racketImages[2];  
        }

        if (racketImage != null) {
            gc.drawImage(racketImage, racketXPos - l.getRaquette().getRacketWidth() / 2, 
                                    racketYPos - l.getRaquette().getRacketHeight() / 2,
                                    l.getRaquette().getRacketWidth(), l.getRaquette().getRacketHeight());
        } else {
            //si l'image n'est pas trouvée on affiche juste la couleur
            gc.setFill(racketColor);
            gc.fillRect(racketXPos - l.getRaquette().getRacketWidth() / 2, 
                        racketYPos - l.getRaquette().getRacketHeight() / 2,
                        l.getRaquette().getRacketWidth(), l.getRaquette().getRacketHeight());
        }

        //on affiche le texte dash
        gc.setFill(Color.WHITE);
        gc.fillText("Dash : " + l.getRaquette().getRacketDash(), width / 2, height / 2 + 30);
    }

    public void loadRacketImages(){
        if(l.getCurrentLevel() <= 10){
            try {
                racketImages[0] = new Image(getClass().getResource("/org/openjfx/images/world_" + String.valueOf(l.getCurrentLevel()) + "/racket_basic.png").toExternalForm());
                racketImages[1] = new Image(getClass().getResource("/org/openjfx/images/world_" + String.valueOf(l.getCurrentLevel()) + "/racket_dash.png").toExternalForm());
                racketImages[2] = new Image(getClass().getResource("/org/openjfx/images/world_" + String.valueOf(l.getCurrentLevel()) + "/racket_cooldown.png").toExternalForm());
            }
            catch(Exception e){
                racketImages[0] = new Image(getClass().getResource("/org/openjfx/images/world_1/racket_basic.png").toExternalForm());
                racketImages[1] = new Image(getClass().getResource("/org/openjfx/images/world_1/racket_dash.png").toExternalForm());
                racketImages[2] = new Image(getClass().getResource("/org/openjfx/images/world_1/racket_cooldown.png").toExternalForm());
            }
        }
    }

    // ---------- RESET DE LA POSITION DE LA BALLE ----------
    public static void resetBallPos(){
        ballXPos = width / 2; //reset position de la balle
        ballYPos = height / 2;
    }

    // ---------- RESET DE LA POSITION DE LA RAQUETTE --------
    public void resetRacketPos(){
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
        levelScene.getStylesheets().add("org/openjfx/styles.css"); // Connecter le stylesheet à la VBox
        stage.setScene(levelScene);
        gameStarted = false;
    
        // Gestionnaire d'événements pour les boutons de niveau aleatoires
        for (int i = 0; i < levelSelection.getLevelButtons().length; i++) {
            final int level = i + 1;
            levelSelection.getLevelButtons()[i].setOnAction(e -> {
                bgMusic.playSoundEffect("button"); // Rajout du son lorsqu'on clique sur le bouton
                startGame(stage, level);
            });
        }
        // Gestionnaire d'événements pour les boutons de niveau lu par des fichier
        for (int i=0; i< levelSelection.getSpecificLevelButtons().length; i++){
            final int level = i+11;
            levelSelection.getSpecificLevelButtons()[i].setOnAction(e -> {
                startGame(stage,level);
            });
        }

        // si au moins un niveaux est deja cree par le joueur au paravent le bouton fait start game en lissant le fichier niveaux 20 qui contient le dernier niveaux editer par le joueur
        if(levelSelection.getShowEditorLevel()){
            levelSelection.getBtnEditeur().setOnAction(e -> {
            startGame(stage,20);
        });
        }
    
        // Gestionnaire d'événements pour le bouton de retour
        levelSelection.getBtnRetour().setOnAction(e -> {
            bgMusic.playSoundEffect("button"); // Rajout du son lorsqu'on clique sur le bouton
            stage.setScene(sceneMenu);
        });
    }


    // --------- AFFICHAGE MENU OPTIONS ----------
    private void showOptions(Stage stage, Scene sceneMenu) {
        bgMusic.playSoundEffect("button");
        MenuOptions options = new MenuOptions(bgMusic);
        Scene optionsScene = new Scene(options.getMenuBox(), width, height);
        optionsScene.getStylesheets().add("org/openjfx/styles.css"); // Connecter le stylesheet à la VBox
        stage.setScene(optionsScene);
    
        // Gestionnaire d'événements pour le bouton de retour
        options.getBtnRetour().setOnAction(e -> {
            bgMusic.playSoundEffect("button"); // Rajout du son lorsqu'on clique sur le bouton
            stage.setScene(sceneMenu);
        });
    }

    //-----------------StartEditorLevel---------------------
    public void playEditorLevel(Stage stage){
        startGame(stage,20);
    }

    // --------- AFFICHAGE MENU PRINCIPAL ---------
    private void showMainMenu(Stage stage) {
        bgMusic.playSoundEffect("button"); // Jouer le son des boutons
        bgMusic.stopMusic();
        bgMusic.playMenuMusic();      
        stage.setScene(sceneMainMenu);
        gameStarted = false;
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
            bgMusic.playSoundEffect("button");
            bgMusic.stopMusic();
            menuPause.hideMenu(); //on ferme le menu pause

            resetBallPos();
            l.getRaquette().resetDashAndCD();
            l.getRaquette().resetColorAndSpeed();
            resetRacketPos();
            l.setTab(l.getCurrentLevel());     
            l.getScore().resetScore();
            l.resetBall();
            gameStarted = false;
            tl.play();
        }

        public void resume(){
            bgMusic.playSoundEffect("button");
            menuPause.hideMenu();
            tl.play();
        }

        //fonction pour afficher le menu PAUSE quand on appuie sur ECHAP
        private void configurePauseControl(Scene scene) {
            scene.getStylesheets().add("org/openjfx/styles.css"); // Connecter la scène au css
            scene.addEventFilter(KeyEvent.KEY_PRESSED, event -> { //ajout d'un filtre d'event
                if (event.getCode() == KeyCode.ESCAPE) {
                    if(gameStarted){
                        if (!menuPause.pausedProperty().get()) { //si le jeu n'est pas en pause
                        bgMusic.playSoundEffect("pause"); // On joue le son de mise en pause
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
