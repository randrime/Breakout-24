// ---------- TOUT CE QUI PERMET D'AFFICHER ET DE METTRE A JOUR L'AFFICHAGE  ----------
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
//import javafx.scene.text.TextAlignment;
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
    private double ballXPos = width / 2 ; // ball at the center at game start
    private double ballYPos = height / 2 ;

    // ---------- POSITION BRIQUES   ----------
    private double brickX = 0 ;
    private double brickY = 0;

    // ---------- ATTRIBUTS BREAKOUT ----------
    private boolean gameStarted = false;
    private Level l = new Level() ;
    // private Score score = new Score();
    
    // ---------- GETTER ----------
    public int getWidth(){ return width ; }
    public int getHeight(){ return height ; }

    public double getRaquetteXPos(){ return this.racketXPos ;}
    public double getRaquetteYPos(){ return this.racketYPos ;}

    @Override
    public void start(Stage stage) throws Exception {
        // --------------------------
        // ---------- MENU ----------
        // --------------------------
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

        // Ajout du event handler pour commencer le jeu
        menu.getBoutonJouer().setOnAction(event -> { 

            // ---------- FENETRE POUR JOUER ------------
            Canvas canvas = new Canvas(width, height);
            GraphicsContext gc = canvas.getGraphicsContext2D();
            Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc)));
            tl.setCycleCount(Timeline.INDEFINITE);

            canvas.setOnMouseClicked(e -> gameStarted = true); // Démarrer le jeu en cliquant

            stage.setWidth(width);
            stage.setHeight(height);
            stage.setTitle("Breakout");
            Scene scene = new Scene(new StackPane(canvas));
            stage.setScene(scene);

            // ---------- DETECTION SAISIE TOUCHE ----------
            l.isPress(scene);

            stage.show();
            tl.play();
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
            l.setNewColor(ballXPos, ballYPos) ;

        //     //code pour le score 
        //     gc.fillText("Score: " + score.getCurrentScore(), width/2, height/2);
        //     gc.setFill(Color.WHITE);
        //     gc.setFont(Font.font(25));
        //     gc.fillText(" High Score: " + score.getHighScore(),100 , 50);


        //     if(stageCleared()){
        //         nextLevel();
        //     }
            
        //     if (ballYPos > racketYPos){
        //         gameStarted=false;
        //         for (int i = 0; i < brickRows; i++) {
        //             for (int j = 0; j < brickCols; j++) {
        //                 bricks[i][j].exist = true; // Toutes les briques sont présentes au début
        //             }
        //         }
        //         score.resetScore(); 
        //     }

		} // else {
		// 	gc.setStroke(Color.YELLOW);
		// 	gc.setTextAlign(TextAlignment.CENTER);
		// 	gc.strokeText("Click to Start", width / 2, height / 2);
		// 	ballXPos = width / 2;
		// 	ballYPos = height / 2;
		// }

	}

    // ---------- FONCTIONS ----------
    // TODO : Reset du nombre de dash, de la position de la raquette, des briques et du score
    public void isGameOver(){
        if (ballYPos > height) {
            gameStarted = false; // Fin de partie si la balle dépasse l'écran en bas
            ballXPos = width / 2 ; // ball at the center at game start
            ballYPos = height / 2 ;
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

    public static void main(String[] args) {
        launch(args);
    }

}
