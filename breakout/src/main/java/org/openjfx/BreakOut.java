// ---------- TOUT CE QUI PERMET D'AFFICHER ET DE METTRE A JOUR L'AFFICHAGE  ----------
package org.openjfx;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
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
    private Level l = new Level() ;
    private MenuLevel levelSelection = new MenuLevel() ;
    private MenuPrincipal menu = new MenuPrincipal();
    
    // ---------- GETTER ----------
    public int getWidth(){ return width ; }
    public int getHeight(){ return height ; }
    public double getRaquetteXPos(){ return this.racketXPos ;}
    public double getRaquetteYPos(){ return this.racketYPos ;}

    // ---------- FONCTIONS PRINCIPALES ----------
    @Override
    public void start(Stage stage) throws Exception {
        // ---------- MENU ----------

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
            // ---------- AFFICHAGE MENU LEVEL ---------- 
            showLevelSelection(stage, sceneMenu);
        });
        
        // Ajout du event handler pour commencer le jeu
        // Modification du gestionnaire d'événements pour le bouton Jouer
        menu.getBoutonJouer().setOnAction(event -> { 
            startGame(stage, 1); // Commence le jeu au niveau 1 par défaut
        });

        
    }

    private void startGame(Stage stage, int level){
        // ---------- SET LEVEL ----------
        l.setCurrentLevel(level);

        // ---------- FENETRE POUR JOUER ------------
        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc)));
        tl.setCycleCount(Timeline.INDEFINITE);

        canvas.setOnMouseClicked(e -> gameStarted = true); 
        
        stage.setWidth(width);
        stage.setHeight(height);
        stage.setTitle("Breakout");
        Scene scene = new Scene(new StackPane(canvas));
        stage.setScene(scene);

        // ---------- DETECTION SAISIE TOUCHE ----------
        l.isPress(scene);
        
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

        // ---------- AFFICHAGE FENETRE JOUER ----------
		gc.setFill(Color.BLACK); 
		gc.fillRect(0, 0, width, height);
		gc.setFill(Color.WHITE);
		gc.setFont(Font.font(25));
        gc.setFill(Color.WHITE);
        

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

            // ---------- GAME OVER ----------
            // TODO : tout ce qui est en rapport avec le gameover
            isGameOver();

            // ---------- AFFICHAGE BRIQUES ----------
            this.afficheBricks(gc);

            // ---------- COLLISION BALLE/BRIQUES ----------
            l.updateBrick(ballXPos, ballYPos);

            // ---------- AFFICHAGE SCORE ----------
            gc.setFill(Color.WHITE);
            gc.fillText("Score: " + l.getScore().getCurrentScore(), width/2, height/2);
            gc.setFont(Font.font(25));
            gc.fillText(" High Score: " + l.getScore().getHighScore(),100 , 50);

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
        }
    }

    // leach : mise en place des brique selon leur couleur;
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
        ballYPos = width / 2;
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

    

}
