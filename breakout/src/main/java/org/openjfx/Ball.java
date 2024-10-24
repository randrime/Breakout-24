package main.java.org.openjfx;

public class Ball {
    private double ballYSpeed ;
	private double ballXSpeed ;
    private int ballSize ;  

    public Ball(){
        this.ballYSpeed = 1.0;
        this.ballXSpeed = 1.0;
        this.ballSize = 10;
    }

    public double getBallXSpeed(){ return this.ballXSpeed ;}
    public double getBallYSpeed(){ return this.ballYSpeed ;}
    public int getBallSize(){ return this.ballSize ;}

    public double ballMovementX(double ballXPos){
        return ballXPos+ballXSpeed;
    }

    public void collisionX(){
        this.ballXSpeed=-ballXSpeed;
    }

    public double ballMovementY(double ballYPos){
        return ballYPos+ballYSpeed ;
    }

    public void collisionY(){
        this.ballYSpeed=-ballYSpeed;
    }

    public double collisionRacket(double racketYPos, int racketHeight){
        return racketYPos - racketHeight / 2 - ballSize ;
    }


    // public void handleBallMovement(){
    //     if (ballYPos > height) {
    //         gameStarted = false; // Fin de partie si la balle dépasse l'écran en bas
    //     }
    // }

    
}
