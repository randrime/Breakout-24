// ---------- TOUT SUR LA MANIERE DONT LES OBJETS DOIVENT SE COMPORTER  ----------
package org.openjfx;

import java.io.IOException;
import java.util.List;

//import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

// import org.openjfx.Bricks;

// import javafx.scene.canvas.GraphicsContext;


public class Level { 

    // ---------- TOUCHE CLAVIER ----------
    private boolean leftPressed = false ;
    private boolean rightPressed = false ;
    private boolean spacePressed = false ;
    // ---------- LEVEL ----------
    // ---------- BRIQUES ----------
    private int brickRows ;
    private final int brickCols ;
    private Bricks[][] bricks ;
    private Ball[] stockBall; //le stock de balle actuelle
    private int ballEnStock; // combien de ball on a en stock
    // ---------- OBJETS ----------
    private Raquette r ;
    private Ball b ;
    private Score score ;
    // ---------- PROPRE A LEVEL ----------
    private int currentLevel ;
    // private int difficulté ;
    
    
   
    public Level(){
        this.leftPressed = false ;
        this.rightPressed = false ;
        this.spacePressed = false ;
        this.b = new Ball() ;
        this.r = new Raquette() ;
        this.brickCols = 12 ;
        this.brickRows = 5 ;
        this.bricks = new Bricks[brickRows][brickCols] ;
        setTab(currentLevel);
        this.score = new Score() ;
        this.currentLevel = 1;
        this.ballEnStock = 0;
    //     this.difficulté = difficulté() ;
    }

    // ---------- GETTER ----------
    public boolean getLeftPressed(){return leftPressed ;}
    public boolean getRightPressed(){return rightPressed ;}
    public boolean getSpacePressed(){return spacePressed ;}
    public Raquette getRaquette(){return this.r ;}
    public Ball getBall(){return this.b ;}
    public Bricks[][] getBricks(){return this.bricks;}
    public int getBricksCols(){return this.brickCols;}
    public int getBricksRows(){return this.brickRows;}
    public Score getScore(){return this.score;}
    public int getCurrentLevel(){return this.currentLevel;}
    public int getStockBall(){return this.ballEnStock;}

    // ---------- SETTER ----------
    public void setSpacePressed(boolean b){ this.spacePressed=b;}
    public void setLeftPressed(boolean b){ this.leftPressed=b;}
    public void setRightPressed(boolean b){ this.rightPressed=b;}
    public void setCurrentLevel(int i){this.currentLevel=i;}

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
    public double ballMovementX(double ballXPos, int width, BackgroundMusic soundEffect){
        if (ballXPos <= 0 || ballXPos >= width - b.getBallSize()) {
            soundEffect.playSoundEffect("ball"); // Son collision balle/mur ou balle/raquette
            b.collisionX();
        } 
        return b.ballMovementX(ballXPos) ;
    }

    public double ballMovementY(double ballYPos, double ballXPos, double racketXPos, double racketYPos, BackgroundMusic soundEffect){
        if (ballYPos <= 0 || isBallTouchingRacket(ballYPos, ballXPos, racketXPos, racketYPos)) {
            soundEffect.playSoundEffect("ball"); // Son collision balle/mur ou balle/raquette
            b.collisionY();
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

        // ---------- INITIALISATION TAB BRIQUES/GENERATION LVL ALEATOIRES ----------   
        public void setTab(int lvl) {
            if(lvl<=10){
                this.currentLevel = lvl;
                setTabLevelAleatoire(lvl);
            }
            else{
                if(lvl==20){
                    setTabLevelFichier(lvl);
                }
                else{
                    int levelActuelle = lvl-10;
                    this.currentLevel = levelActuelle;
                    setTabLevelFichier(levelActuelle);
                }
            }
        }

        //Pour set le tab avec le niveaux aleatoire 
        public void setTabLevelAleatoire(int lvl){

            int bonus_Count_Ball = (int)(Math.random()*2)+1; //pour avoir au maximum 2 brique bonus qui donne une balle dans un niveau
            int bonus_Count_Vitessetaille = (int)(Math.random()*2)+1; //pour avoir au maximum 2 brique bonus qui augmente la taille et la vitesse de la balle dans un niveau
            
            for (int i = 0; i < brickRows; i++) {
                for (int j = 0; j < brickCols; j++) {
                    int randomColor = (int)(Math.random() * 100);

                    if (bonus_Count_Ball>0 && randomColor < currentLevel *4 && i!= brickRows-1 && i!= brickRows-2) { // 4% de chance par niveau pour une brique de résistance 2 et pour i c'est pour ne pas avoir des bonus accessible facilement
                        
                        this.bricks[i][j] = new Bricks(Color.RED,2);
                        bonus_Count_Ball-=1;
                        this.bricks[i][j].setBonusBall(true);
                    } 
                    
                    else if (bonus_Count_Vitessetaille>0 && randomColor < currentLevel *4 && i!= brickRows-1 && i!= brickRows-2) { // 4% de chance par niveau pour une brique de résistance 2 et pour i c'est pour ne pas avoir des bonus accessible facilement
                        
                        this.bricks[i][j] = new Bricks(Color.RED,2); 
                        bonus_Count_Vitessetaille-=1;
                        this.bricks[i][j].setBonusVitesseTaille(true);
                    } 

                    else if (randomColor < currentLevel * 12) {  // 12% de chance par niveau pour une brique de résistance 2
            
                        this.bricks[i][j] = new Bricks(Color.VIOLET, 2);
                        this.bricks[i][j].setBonusBall(false);
                        this.bricks[i][j].setBonusVitesseTaille(false);
                    } 

                    else if (randomColor < currentLevel * 13 + (100 - currentLevel * 13) / 2) {
                        
                        this.bricks[i][j] = new Bricks(Color.BLUE, 1);
                        this.bricks[i][j].setBonusBall(false);
                        this.bricks[i][j].setBonusVitesseTaille(false);
                    } 
                    
                    else {
                        
                        this.bricks[i][j] = new Bricks(Color.WHITE, 0);
                        this.bricks[i][j].setBonusBall(false);
                        this.bricks[i][j].setBonusVitesseTaille(false);
                    }
                }
            }
            this.stockBall = new Ball[this.countBonusBall()]; //creation du tableau des balles de stock en fonction du nombre de balle possible pendant la partie
        }

        //Pour set le tab en lisant les donnees d'un fichier preremplie
        public void setTabLevelFichier(int lvl){
            String fichier = "src/main/resources/org/openjfx/fichierNiveaux/niveaux"+lvl+".txt";
            try {
                List<List<Integer>> niveau = LectureNiveaux.lireFichier(fichier);
                for (int i = 0; i < brickRows; i++) {
                    for (int j = 0; j < brickCols; j++) {
                        if(niveau.get(i).get(j) == 0){
                            this.bricks[i][j] = new Bricks(Color.WHITE,0);
                            this.bricks[i][j].setBonusBall(false);
                            this.bricks[i][j].setBonusVitesseTaille(false);
                        }
                        else if(niveau.get(i).get(j) == 1){
                            this.bricks[i][j] = new Bricks(Color.BLUE,1);
                            this.bricks[i][j].setBonusBall(false);
                            this.bricks[i][j].setBonusVitesseTaille(false);
                        }
                        else if(niveau.get(i).get(j) == 2){
                            this.bricks[i][j] = new Bricks(Color.VIOLET,2);
                            this.bricks[i][j].setBonusBall(false);
                            this.bricks[i][j].setBonusVitesseTaille(false);
                        }
                        else if(niveau.get(i).get(j) == 3){
                            this.bricks[i][j] = new Bricks(Color.RED,2);
                            this.bricks[i][j].setBonusBall(true);
                            this.bricks[i][j].setBonusVitesseTaille(false);
                        }
                        else if(niveau.get(i).get(j) == 4){
                            this.bricks[i][j] = new Bricks(Color.RED,2);
                            this.bricks[i][j].setBonusBall(false);
                            this.bricks[i][j].setBonusVitesseTaille(true);
                        }
                    }
                }
            } catch (IOException e) {
                System.out.println("Erreur dans la lecture du fichier");
                e.printStackTrace();
            }
        }
        //---------------- FONCTION POUR BRICK BONUS -------------------

        //Pour compter le nombre de balle possible dans la partie
        public int countBonusBall(){ 
            int count = 0;
            for (int i = 0; i < brickRows; i++) {
                for (int j = 0; j < brickCols; j++) {
                    if (bricks[i][j].getBonusBall() == true){
                        count++;
                    }
                }
            }
            return count;
        }

        // Pour ajouter une balle dans le stock
        public void addBallToStock(){
            for (int i=0; i<this.stockBall.length; i++){
                if(this.stockBall[i]== null){
                    this.stockBall[i] = new Ball(); 
                    this.ballEnStock +=1;
                    break;
                }
            }
        }

        // Pour enlever une balle du stock
        public void removeBallFromStock(){
            for (int i=0; i<this.stockBall.length; i++){
                if(this.stockBall[i]!= null){
                    this.stockBall[i] = null; 
                    this.ballEnStock -=1;
                    break;
                }
            }
        }

        // Pour augmenter la vitesse et la taille quand une brick bonus pour vitesse et taill est casse
        public void addVitesseTaille(){
            this.b.changeSpeed(0.5); //augmenter de 0.5
            this.b.changeSize(1); // augmenter de 1
        }  
        
    // ---------- UPDATE ATTRIBUTS QUAND COLLISION BALLE/BRIQUE ----------
    public void updateBrick(double ballXPos, double ballYPos, BackgroundMusic soundEffect){
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                if (bricks[i][j].getExist()) {
                    double brickX = j * (bricks[i][j].getBrickWidth() + 5);
                    double brickY = i * (bricks[i][j].getBrickHeight() + 5);
                    if (ballXPos + b.getBallSize() >= brickX &&
                        ballXPos <= brickX + bricks[i][j].getBrickWidth() &&
                        ballYPos + b.getBallSize() >= brickY &&
                        ballYPos <= brickY + bricks[i][j].getBrickHeight()) {
                            //Update de la brique bonus
                            bricks[i][j].updateBrick(this);
                            //Update de la balle
                            b.collisionY();
                            // Son joué
                            soundEffect.playSoundEffect("ball");
                            //Update du score
                            score.incrementScore(10, currentLevel);
                            //update de la difficulté
                            updateCurrentLevelDifficulty();
                    }
                }
            }
        }
    }
    
    // ---------- NEXT LEVEL ----------
    private boolean stageCleared(){ //vérifie si le niveau est réussi
        for(int i =0; i<brickRows; i++){
            for(int j = 0; j<brickCols; j++){
                if(bricks[i][j].getExist()){
                    return false; //s'il reste des briques, on return false
                }
            }
        }
        return true; //si toutes les briques sont détruites on return true
    }

    public void nextLevel(){ //méthode pour passer au niveau suivant
        if (stageCleared()) {
            currentLevel++;
            r.resetDashAndCD();
            setTab(currentLevel);
            b.setNextLevelSpeed() ;//on augmente la vitesse de la balle à chaque niveau
            b.changeSize(-0.2); // on diminue la taille a chaque niveau 
            b.changeColor(getColorForLevel(currentLevel));
            BreakOut.resetBallPos();
        } 
    }

    // --------- CURRENT LEVEL ----------

    public void updateCurrentLevelDifficulty(){
        int currentScore = score.getCurrentScore();
    
        if (currentScore % 350  == 0) {
            b.changeSpeed(-0.1); // Diminue légèrement la vitesse de la balle tous les 350 points
            r.changeSpeedRaq(-0.15); // Diminue légèrement la vitesse de la raquette en fonction de la balle tous les 350 points
        }
        
        if (currentScore % 250 == 0) {
            b.changeSize(-0.5); // Diminue la taille tous les 250 points car la taille diminue tres rapidement et elle diminue jusqu'a 10 max
            
        }
        
        if (currentScore % 150 == 0) {
            b.changePower(1); // Augmente la puissance tous les 150 points
        }
    }

    public Color getColorForLevel(int level) {
        switch (level) {
            case 1: return Color.WHITE;
            case 2: return Color.YELLOW;
            case 3: return Color.GREEN;
            case 4: return Color.BLUE;
            case 5: return Color.RED;
            case 6: return Color.ORANGE;
            case 7: return Color.PURPLE;
            case 8: return Color.PINK;
            case 9: return Color.CYAN;
            case 10: return Color.MAGENTA;
            default: return Color.WHITE;
        }
    }

    public void resetBall() {
        b.resetToBallDefault();
    }

    public void initializeLevel(int level) {
        this.currentLevel = level;
        // Initialize other properties based on the level
        setTab(level);
        b.setNextLevelSpeed();
        b.changeSize(-0.25);
        b.changeColor(getColorForLevel(level));
        BreakOut.resetBallPos();
    }

    // Déterminer le monde par rapport au niveau
    public int worldLevel() {
        if (currentLevel <= 3) {return 1;}
        else if (currentLevel <= 6) {return 2;}
        else if (currentLevel <= 9) {return 3;}
        else {return -1;}
    }

    // ---------- AFFICHAGE DES BRIQUES PAR RAPPORT AU MONDE ----------
    public void loadBricksImages(Image[] brickImages){
        try {
            brickImages[0] = new Image(getClass().getResource("/org/openjfx/images/world_" + worldLevel() + "/brick_low.png").toExternalForm()); 
            brickImages[1] = new Image(getClass().getResource("/org/openjfx/images/world_" + worldLevel() + "/brick_mid.png").toExternalForm());
            brickImages[2] = new Image(getClass().getResource("/org/openjfx/images/world_" + worldLevel() + "/brick_high.png").toExternalForm());
        } catch(Exception e) {
            brickImages[0] = new Image(getClass().getResource("/org/openjfx/images/world_2/brick_low.png").toExternalForm()); 
            brickImages[1] = new Image(getClass().getResource("/org/openjfx/images/world_1/brick_mid.png").toExternalForm());
            brickImages[2] = new Image(getClass().getResource("/org/openjfx/images/world_2/brick_high.png").toExternalForm());
        }
    }

    // ---------- AFFICHAGE DE LA RAQUETTE PAR RAPPORT AU MONDE ----------
    public void loadRacketImages(Image[] racketImages){
        try {
            racketImages[0] = new Image(getClass().getResource("/org/openjfx/images/world_" + worldLevel() + "/racket_basic.png").toExternalForm());
            racketImages[1] = new Image(getClass().getResource("/org/openjfx/images/world_" + worldLevel() + "/racket_dash.png").toExternalForm());
            racketImages[2] = new Image(getClass().getResource("/org/openjfx/images/world_" + worldLevel() + "/racket_cooldown.png").toExternalForm());
        } catch (Exception e) {
            racketImages[0] = new Image(getClass().getResource("/org/openjfx/images/world_1/racket_basic.png").toExternalForm());
            racketImages[1] = new Image(getClass().getResource("/org/openjfx/images/world_1/racket_dash.png").toExternalForm());
            racketImages[2] = new Image(getClass().getResource("/org/openjfx/images/world_1/racket_cooldown.png").toExternalForm());
        }
        
    }

    // ---------- AFFICHAGE DU BACKGROUND PAR RAPPORT AU MONDE ----------
    public Image loadBackground() {
        Image backgroundWorld;
        try {
            backgroundWorld = new Image(getClass().getResource("/org/openjfx/images/world_" + worldLevel() + "/background_world_" + worldLevel() + ".png").toExternalForm());
        } catch (Exception e) {
            backgroundWorld = new Image(getClass().getResource("/org/openjfx/images/world_1/background_world_1.png").toExternalForm());
        }
        return backgroundWorld;
    }

    // ---------- AFFICHAGE DE LA BALLE PAR RAPPORT AU MONDE ----------
    public Image loadBall() {
        Image ballWorld;
        try {
            ballWorld = new Image(getClass().getResource("/org/openjfx/images/world_" + worldLevel() + "/ball_world_" + worldLevel() +".png").toExternalForm());
        } catch (Exception e) {
            ballWorld = new Image(getClass().getResource("/org/openjfx/images/world_1/ball_world_1.png").toExternalForm());
        }
        return ballWorld;
    }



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

