package org.openjfx;
import javafx.scene.paint.Color;

public class Ball {
    private double ballYSpeed ;
	private double ballXSpeed ;
    private int ballSize ;  
    private Color ballColor ; 
    private int ballPower ; 

 private static final double MIN_SPEED = 0.5;
    private static final double MAX_SPEED = 10.0;
    private static final int MIN_SIZE = 5;
    private static final int MAX_SIZE = 25;
    private static final int MIN_POWER = 1;
    private static final int MAX_POWER = 10;

    public Ball(){
        this.ballYSpeed = 1.0;
        this.ballXSpeed = 1.0;
        this.ballSize = 10;

        resetToBallDefault();
    }

    // ---------- GETTER ----------
    public double getBallXSpeed(){ return this.ballXSpeed ;}
    public double getBallYSpeed(){ return this.ballYSpeed ;}
    public int getBallSize(){ return this.ballSize ;}
    public Color getBallColor(){ return this.ballColor;}
    public int getBallPower(){ return this.ballPower;}

    // ---------- SETTER -----------
    public void setBallXSpeed(double speed){ this.ballXSpeed = Math.max(MIN_SPEED, Math.min(speed, MAX_SPEED));}
    public void setBallYSpeed(double speed){ this.ballYSpeed = Math.max(MIN_SPEED, Math.min(speed, MAX_SPEED));}
    public void setBallSize(int size){ this.ballSize = Math.max(MIN_SIZE, Math.min(size, MAX_SIZE));}
    public void setBallPower(int power){ this.ballPower = Math.max(MIN_POWER, Math.min(power, MAX_POWER));}



    // ---------- MVT BALLE EN X ----------
    public double ballMovementX(double ballXPos){
        return ballXPos+ballXSpeed;
    }
    public void collisionX(){
        this.ballXSpeed=-ballXSpeed;
    }

    // ---------- MVT BALLE EN Y ----------
    public double ballMovementY(double ballYPos){
        return ballYPos+ballYSpeed ;
    }
    public void collisionY(){
        this.ballYSpeed=-ballYSpeed;
    }

 // ---------- METHODE POUR MODIFIER LES ATTRIBUTS -----------

    // VITESSE : 
    public void changeSpeed(double nbr){
        this.ballXSpeed += nbr ; 
        this.ballYSpeed += nbr; 
        //vérifier que la vitesse soit dans l'intervalle limite
        this.ballXSpeed = Math.max(MIN_SPEED, Math.min(ballXSpeed, MAX_SPEED));
        this.ballYSpeed = Math.max(MIN_SPEED, Math.min(ballYSpeed, MAX_SPEED));
    }

    // TAILLE :
    public void changeSize(int nbr){
        this.ballSize += nbr; 
         //vérifier que la vitesse soit dans l'intervalle limite
        this.ballSize = Math.max(MIN_SIZE, Math.min(ballSize, MAX_SIZE));
    }

    // PUISSANCE : 
    public void changePower(int nbr){
        this.ballPower += nbr;
        ballPower = Math.max(MIN_POWER, Math.min(ballPower, MAX_POWER));
    }

    // COULEUR : 
    public void changeColor(Color newcolor){
        this.ballColor = newcolor ; 
    }

    //----------- CONFIGURER LES ATTRIBUTS DE LA BALLE -----------
    public void setLevelProperties(double speed, int size, int power){
        setBallXSpeed(speed);
        setBallYSpeed(speed);
        setBallSize(size);
        setBallPower(power);
    }

    public void resetToBallDefault(){
        setBallXSpeed(1.5);
        setBallYSpeed(1.5);
        setBallSize(MAX_SIZE);
        setBallPower(1);
        this.ballColor = Color.WHITE; 
    }

    public void setNextLevelSpeed(){ 
        changeSpeed(1.0);
    }

    // ---------- COLLISION BALLE/RAQUETTE ----------
    public double collisionRacket(double racketYPos, int racketHeight){
        return racketYPos - racketHeight / 2 - ballSize ;
    }

    // ---------- VITESSE NEXT LEVEL ----------
    public void setNLSpeed(){
        ballXSpeed+=0.2;
        ballYSpeed+=0.2;
    }
       
}

