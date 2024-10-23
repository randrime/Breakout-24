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
import main.java.org.openjfx.Level;
import main.java.org.openjfx.Raquette;

public class BreakOut extends Application {

    // ---------- TAILLE JEU ----------
    private static final int width = 1024;
	private static final int height = 768;

    // ---------- POSITION RAQUETTE ----------
    private double racketXPos = width / 2.;
	private double racketYPos = height - 40 ;


    private boolean gameStarted = false;
    private Level l = new Level() ;
    
    // private Score score = new Score();
    
    public int getWidth(){ return width ; }
    public int getHeight(){ return height ; }

    public double getRaquetteXPos(){ return this.racketXPos ;}
    public double getRaquetteYPos(){ return this.racketYPos ;}

    public void handleRacketMovement() {
        if (l.getLeftPressed()) {
            racketXPos = l.getRaquette().moveLeft(racketXPos) ;
        }
        if (l.getRightPressed()) {
            racketXPos = l.getRaquette().moveRight(racketXPos,width);
        }
        // if (l.getSpacePressed()) {
        //     if (l.getRaquette().getRacketDash()>0) {
        //         if(!l.getRaquette().getDashInUse() && !l.getRaquette().getDashCooldown()) {
        //             l.getRaquette().setSpacePressed(false);
        //             l.getRaquette().setDashInUse(true);
        //             l.getRaquette().setRacketDash(l.getRaquette().getRacketDash()-1);
        //             l.getRaquette().setRacketSpeed(l.getRaquette().getRacketSpeed()+3);
        //             l.getRaquette().setRacketColor(Color.GREEN);
        //             Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(5), event -> {
        //                 l.getRaquette().setRacketSpeed(l.getRaquette().getRacketSpeed()-3);  // Rétablir la vitesse normale après 5 secondes
        //                 l.getRaquette().setRacketColor(Color.BLUE);
        //                 l.getRaquette().setDashInUse(false);
        //                 l.getRaquette().setDashCooldown(true);
        //                 l.getRaquette().setDashCooldownaux(true);
        //             }));
        //             timeline.setCycleCount(1);  // On l'exécute une seule fois après 5 secondes
        //             timeline.play();
        //         }
        //     }
        // }
        // if (l.getRaquette().getDashCooldown()) {
        //     if(l.getRaquette().getDashCooldownaux()) {
        //         l.getRaquette().setDashCooldownaux(false) ;
        //         l.getRaquette().setRacketColor(Color.RED);
        //         Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(15), event -> {
        //             l.getRaquette().setDashCooldown(false);
        //             l.getRaquette().setRacketColor(Color.BLUE);
        //         }));
        //         timeline.setCycleCount(1);  // On l'exécute une seule fois après 5 secondes
        //         timeline.play();
        //     }
        // }
    }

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

            // initialBricks();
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

            handleRacketMovement();  

        //     gc.fillText("Score: " + score.getCurrentScore(), width/2, height/2);
        //     gc.fillText("Dash : " + racketDash, width/2, height/2+30);
		// 	// ballXPos+=ballXSpeed;
		// 	// ballYPos+=ballYSpeed;
		// 	// gc.fillOval(ballXPos, ballYPos, ballSize, ballSize);
        //     // collision mur
        //     miseEnPlaceBrique(gc); // leach : mise en place des brique selon leur couleur;
        //     setNewColor() ;

        //     //code pour le score 
        //     gc.setFill(Color.WHITE);
        //     gc.setFont(Font.font(25));
        //     gc.fillText(" High Score: " + score.getHighScore(),100 , 50);


        //     if(stageCleared()){
        //         nextLevel();
        //     }
            
        //     handleBallMovement() ;
            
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

    public static void main(String[] args) {
        launch(args);
    }

}
