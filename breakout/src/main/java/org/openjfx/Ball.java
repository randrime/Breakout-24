package org.openjfx;

public class Ball {
    private double ballYSpeed ;
	private double ballXSpeed ;
    private int ballSize ;  

    public Ball(){
        this.ballYSpeed = 1.0;
        this.ballXSpeed = 1.0;
        this.ballSize = 10;
    }

    // ---------- GETTER ----------
    public double getBallXSpeed(){ return this.ballXSpeed ;}
    public double getBallYSpeed(){ return this.ballYSpeed ;}
    public int getBallSize(){ return this.ballSize ;}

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

    // ---------- COLLISION BALLE/RAQUETTE ----------
    public double collisionRacket(double racketYPos, int racketHeight){
        return racketYPos - racketHeight / 2 - ballSize ;
    }

    // ---------- VITESSE NEXT LEVEL ----------
    public void setNLSpeed(){
        ballXSpeed+=0.2;
        ballYSpeed+=0.2;
    }
    
    public void resetSpeed(){
        this.ballXSpeed = 1.0;
        this.ballYSpeed = 1.0;
    }   
}

