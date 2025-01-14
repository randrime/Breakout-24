package org.openjfx.model;
import javafx.scene.paint.Color;

public class Ball {
    private double ballYSpeed ;
	private double ballXSpeed ;
    private double ballSize ;
    private Color ballColor ; 
    private int ballPower ;   

    private static final double MIN_SPEED = 0.9;
    private static final double MAX_SPEED = 2.5;
    private static final int MIN_SIZE = 20;
    private static final int MAX_SIZE = 30;
    private static final int MIN_POWER = 1;
    private static final int MAX_POWER = 10; 
    
    public Ball(){
       resetToBallDefault(); 
    }

    // ---------- GETTER ----------
    public double getBallXSpeed(){ return this.ballXSpeed ;}
    public double getBallYSpeed(){ return this.ballYSpeed ;}
    public double getBallSize(){ return this.ballSize ;}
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
    public void changeSize(double nbr){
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
        setBallSize(25); //l'ancienne taille max etait de 25 mais puisq'on a une brick bonus qui augmente la taille dans le jeux j'ai changer la taille max pour 30.
        setBallPower(1);
        this.ballColor = Color.WHITE; 
    }

    // ---------- COLLISION BALLE/RAQUETTE ----------
    public double collisionRacket(double racketYPos, int racketHeight){
        return racketYPos - racketHeight / 2 - ballSize ;
    }
    // ---------- VITESSE NEXT LEVEL ----------
    public void setNextLevelSpeed(){ 
        changeSpeed(0.2);
    }

}

