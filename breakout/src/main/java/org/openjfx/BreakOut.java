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
    private double ballXPos = width / 2; // ball at the center at game start
    private double ballYPos = height / 2;
    private int ballYSpeed = 1;
	private int ballXSpeed = 1;
    private int ballSize = 10;    
    private boolean gameStarted = false;
    private final int brickRows = 5;
    private final int brickCols = 12;
    private final double brickWidth = 80;
    private final double brickHeight = 20;
    private Bricks[][] bricks = new Bricks[brickRows][brickCols];
    private int score = 0;



    @Override
    public void start(Stage stage) throws Exception {

        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc)));
		tl.setCycleCount(Timeline.INDEFINITE);
		canvas.setOnMouseMoved(e ->  racketXPos  = e.getX());
		canvas.setOnMouseClicked(e ->  gameStarted = true);
        stage.setWidth(width);
        stage.setHeight(height);
        stage.setTitle("Breakout");
        stage.setScene(new Scene(new StackPane(canvas)));
        initialBricks(); // remplacer par le code ci-dessous
        /*for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                bricks[i][j] = true; // Toutes les briques sont présentes au début
            }
        }*/ // lea ch : creation de la classe brick et c'est deja initialiser a true.
        
        stage.show();
        tl.play();
    }

    private void run(GraphicsContext gc) {
        // black background: TODO add better graphics using layers.
		gc.setFill(Color.BLACK); 
		gc.fillRect(0, 0, width, height);
		gc.setFill(Color.WHITE);
		gc.setFont(Font.font(25));
        gc.setFill(Color.WHITE);
        

		if(gameStarted) {
            gc.fillText("Score: " + score, width/2, height/2);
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
                                score +=10; 
                        }
                    }
                }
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
                ballYPos = racketYPos - racketHeight/2 - ballSize;
                }


            if (ballYPos > racketYPos)
                {
                    gameStarted=false;
                    for (int i = 0; i < brickRows; i++) {
                        for (int j = 0; j < brickCols; j++) {
                            bricks[i][j].exist = true; // Toutes les briques sont présentes au début
                        }
                    }
                    score = 0;
                }

		} else {
			gc.setStroke(Color.YELLOW);
			gc.setTextAlign(TextAlignment.CENTER);
			gc.strokeText("Click to Start", width / 2, height / 2);
			ballXPos = width / 2;
			ballYPos = height / 2;
		}
		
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
