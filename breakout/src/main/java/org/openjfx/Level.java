// ---------- TOUT SUR LA MANIERE DONT LES OBJETS DOIVENT SE COMPORTER  ----------
package main.java.org.openjfx;

import javafx.stage.Stage;
import javafx.scene.Scene;

// import org.openjfx.Bricks;

// import javafx.scene.canvas.GraphicsContext;
// import javafx.scene.paint.Color;

public class Level { 

    // ---------- TOUCHE CLAVIER ----------
    private boolean leftPressed = false ;
    private boolean rightPressed = false ;
    private boolean spacePressed = false ;

    // ---------- BRIQUES ----------
    // private int brickRows ;
    // private final int brickCols ;
    // private Bricks[][] bricks ;

    // ---------- LEVEL ----------
    private Raquette r ;
    private Ball b ;
    // private int difficulté ;
    // private int currentLevel = 1;
    // private Score score = new Score();
   
    public Level(){
        this.leftPressed = false ;
        this.rightPressed = false ;
        this.spacePressed = false ;
        this.b = new Ball() ;
        this.r = new Raquette() ;
    //     this.brickCols = 12 ;
    //     this.brickRows = 5;
    //     this.bricks = new Bricks[brickRows][brickCols] ;
    //     this.difficulté = difficulté() ;
    }

    // ---------- GETTER ----------
    public boolean getLeftPressed(){return leftPressed ;}
    public boolean getRightPressed(){return rightPressed ;}
    public boolean getSpacePressed(){return spacePressed ;}
    public Raquette getRaquette(){return this.r ;}
    public Ball getBall(){return this.b ;}

    // ---------- SETTER ----------
    public void setSpacePressed(boolean b){ this.spacePressed=b;}
    public void setLeftPressed(boolean b){ this.leftPressed=b;}
    public void setRightPressed(boolean b){ this.rightPressed=b;}

    // Détecter les touches pressées
    public void isPress(Scene scene){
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
                default:
                    break;
            }
        });    
    }

    // ---------- MOUVEMENT RAQUETTE ----------
    public double racketMovement(double racketXPos, int width){
        if(leftPressed){
            return r.moveLeft(racketXPos) ;
        }
        if(rightPressed){
            return r.moveRight(racketXPos, width) ;
        }
        else{
            return racketXPos;
        }
    }

    // ---------- DASH ----------
    public void dash(){
        if (spacePressed) {
            spacePressed = false ;
            r.dash() ;
        }
        r.cooldown();
    }

    // ---------- MOUVEMENT BALL ----------
    public double ballMovementX(double ballXPos, int width){
        if (ballXPos <= 0 || ballXPos >= width - b.getBallSize()) {
            b.collisionX();
        } 
        return b.ballMovementX(ballXPos) ;
    }

    public double ballMovementY(double ballYPos, double ballXPos, double racketXPos, double racketYPos){
        if (ballYPos <= 0) {
            b.collisionY() ;
        } 
        if (isBallTouchingRacket(ballYPos, ballXPos, racketXPos, racketYPos)) {
            b.collisionY();
            return b.collisionRacket(racketYPos, r.getRacketHeight()) ;
        }
        return b.ballMovementY(ballYPos) ;
    }

    // private boolean isBallTouchingRacket(double ballYPos, double ballXPos, double racketXPos, double racketYPos){
    //     return ballYPos + b.getBallSize() >= racketYPos - r.getRacketHeight() / 2 &&
    //            ballXPos + b.getBallSize() >= racketXPos - r.getracketWidth() / 2 &&                
    //            ballXPos <= racketXPos + r.getRacketWidth() / 2 ;
    // }

    // TODO : Amélioration des collisions, c'est juste temporaire
    private boolean isBallTouchingRacket(double ballYPos, double ballXPos, double racketXPos, double racketYPos){
        boolean collisionY = ballYPos + b.getBallSize() >= racketYPos - r.getRacketHeight() / 2 &&
                             ballYPos <= racketYPos + r.getRacketHeight() / 2;
        boolean collisionX = ballXPos + b.getBallSize() >= racketXPos - r.getRacketWidth() / 2 &&
                             ballXPos <= racketXPos + r.getRacketWidth() / 2;
    
        return collisionY && collisionX;
    }
    




    

    // private boolean stageCleared(){ //vérifie si le niveau est réussi
    //     for(int i =0; i<brickRows; i++){
    //         for(int j = 0; j<brickCols; j++){
    //             if(bricks[i][j].exist){
    //                 return false; //s'il reste des briques, on return false
    //             }
    //         }
    //     }
    //     return true; //si toutes les briques sont détruites on return true
    // }

    // private void nextLevel(){ //méthode pour passer au niveau suivant
    //     racketDash = 3;
    //     currentLevel++;

    //     initialBricks();; //on réaffiche les briques
    //     ballXSpeed += currentLevel; //on augmente la vitesse de la balle à chaque niveau
    //     ballYSpeed += currentLevel;

    //     ballXPos = width / 2; //reset position de la balle
    //     ballYPos = width / 2;
    // }

    // private void resetBricks(){ //méthode pour reset le tableau de briques
    //     bricks = new Bricks[brickRows][brickCols]; //on crée un nouveau tableau de briques
    //     for (int i = 0; i < brickRows; i++) {
    //         for (int j = 0; j < brickCols; j++) {
    //             bricks[i][j] = new Bricks(Color.WHITE, 0);
    //             bricks[i][j].exist = true; // Toutes les briques sont présentes au début de chaque niveau
    //         }
    //     }
    // }

    // public void miseEnPlaceBrique(GraphicsContext gc){ // leach : mise en place des brique selon leur couleur;
    //     for (int i = 0; i < brickRows; i++) {
    //         for (int j = 0; j < brickCols; j++) {
    //             if (bricks[i][j].exist) {
    //                 double brickX = j * (brickWidth + 5);
    //                 double brickY = i * (brickHeight + 5);
    //                 gc.setFill(bricks[i][j].color); // prendre la couleur de chaque brick
    //                 gc.fillRect(brickX, brickY, brickWidth, brickHeight);
    //             }
    //         }
    //     }
    // }

    // public void initialBricks(){ // leach: pour initialiser les bricks une seul fois au debut du jeu
    //     for (int i = 0; i < brickRows; i++) {
    //         for (int j = 0; j < brickCols; j++) {
    //             int randomColor = (int)(Math.random()*3);
    //             Color color;
    //             int resistance;

    //             switch (randomColor) {
    //                 case 1:
    //                     color = Color.BLUE;
    //                     resistance = 1; // triple resistance
    //                     break;  
    //                 case 2:
    //                     color = Color.VIOLET;
    //                     resistance = 2; // double resistance
    //                     break;  

    //                 default:
    //                     color = Color.WHITE;
    //                     resistance = 0; // simple resistance
    //                     break;
    //             }
    //             bricks[i][j] = new Bricks(color, resistance);
    //         }
    //     }    
    // }

    // public void setNewColor(){
    //     for (int i = 0; i < brickRows; i++) {
    //         for (int j = 0; j < brickCols; j++) {
    //             if (bricks[i][j].exist) {
    //                 double brickX = j * (brickWidth + 5);
    //                 double brickY = i * (brickHeight + 5);
        
    //                 if (ballXPos + ballSize >= brickX &&
    //                     ballXPos <= brickX + brickWidth &&
    //                     ballYPos + ballSize >= brickY &&
    //                     ballYPos <= brickY + brickHeight) {
    //                     // resistance de la brique
    //                     if(bricks[i][j].color == Color.WHITE || bricks[i][j].resistance==0 ){ //si blanche elle va ce casser
    //                         bricks[i][j].exist = false; 
    //                     }

    //                     else{ 
    //                         bricks[i][j].resistance-=1; 
    //                         if(bricks[i][j].color == Color.VIOLET){
    //                             bricks[i][j].color = Color.BLUE;
    //                         }
    //                         else if(bricks[i][j].color == Color.BLUE){
    //                             bricks[i][j].color = Color.WHITE;
    //                         }
    //                     } // diminuer la resistance de la bricks

    //                     ballYSpeed = -ballYSpeed; 
    //                     score.incrementScore(10);
    //                 }
    //             }
    //         }
    //     }
    // }

    // // private int difficulté(){
    // //     return (int)((Math.random()*5)+1) ;
    // // }

    // // private void easyLevel(){
    // //     brickRows = (double)(Math.random()*10)+1;
    // //     for (int i = 0; i < brickRows; i++) {
    // //         for (int j = 0; j < brickCols; j++) {
    // //             int temp = (int)(Math.random()*3) ;
    // //             if(temp!=0){
    // //                 bricks[i][j].exist = true;
    // //             }   
    // //         }
    // //     }
    // // }

    // // private void hardLevel(int d){
    // //     brickRows = 12 ;
    // //     bricks[i][j].exist = true;
    // //     switch (d) {
    // //         case 3:
    // //             for (int i = 0; i < brickRows; i++) {
    // //                 for (int j = 0; j < brickCols; j++) {
    // //                     int temp = (int)(Math.random()*2) ;
    // //                     if(temp!=0){
    // //                         bricks[i][j].resistance = 0 ;
    // //                     } else{
    // //                         bricks[i][j].resistance = 1 ;
    // //                     }
    // //                 }
    // //             }
    // //             break;
    // //         case 4:
    // //             for (int i = 0; i < brickRows; i++) {
    // //                 for (int j = 0; j < brickCols; j++) {
    // //                     int temp = (int)(Math.random()*10) ;
    // //                     if(temp<=3){
    // //                         bricks[i][j].resistance = 0 ;
    // //                     } else if (temps<=6){
    // //                         bricks[i][j].resistance = 1 ;
    // //                     } else {
    // //                         bricks[i][j].resistance = 2 ;
    // //                     }
    // //                 }
    // //             }
    // //             break;
    // //         case 5:
    // //         for (int i = 0; i < brickRows; i++) {
    // //             for (int j = 0; j < brickCols; j++) {
    // //                 int temp = (int)(Math.random()*10) ;
    // //                 if(temp==0){
    // //                     bricks[i][j].resistance = 0 ;
    // //                 } else if (temps<=4){
    // //                     bricks[i][j].resistance = 1 ;
    // //                 } else {
    // //                     bricks[i][j].resistance = 2 ;
    // //                 }
    // //             }
    // //         }
    // //             break;
    // //         default:
    // //             break;
    // //     }
    // //     for (int i = 0; i < brickRows; i++) {
    // //         for (int j = 0; j < brickCols; j++) {
    // //             int temp = (int)(Math.random()*3) ;
    // //             if(temp!=0){
    // //                 bricks[i][j].exist = true;
    // //             }   
    // //         }
    // //     }
    // // }

    // // private void level(){
    // //     switch (difficulté) {
    // //         case 1:
    // //             easyLevel();
    // //             break;
    // //         case 2:
    // //             for (int i = 0; i < brickRows; i++) {
    // //                 for (int j = 0; j < brickCols; j++) {
    // //                     bricks[i][j].exist = true;
    // //                     bricks[i][j] = new Bricks(Color.WHITE, 0);
    // //                 }
    // //             }
    // //         default:
    // //             hardLevel(difficulté);
    // //             break;
    // //     }
    // // }

}

