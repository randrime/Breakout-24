package org.openjfx.model;

import org.openjfx.controller.BackgroundMusic;

/**
 * Classe qui représente la balle
 */
public class Ball {

    /** La direction Y */
    private double ballYSpeed;
    /** La direction X */
	private double ballXSpeed;
    /** La taille de la balle */
    private double ballSize;
    /** La puissance de la balle */
    private int ballPower;
    /** Le niveau actuel */
    private Level level;

    /** La vitesse minimale */
    private static final double MIN_SPEED = 0.9;
    /** La vitesse maximale */
    private static final double MAX_SPEED = 2.5;
    /** La taille minimale */
    private static final int MIN_SIZE = 20;
    /** La taille maximale */
    private static final int MAX_SIZE = 30;
    /** La puissance minimale */
    private static final int MIN_POWER = 1;
    /** La puissance maximale */
    private static final int MAX_POWER = 10; 
    private BackgroundMusic bgMusic;
    
    /**
     * Constructeur de la classe Ball
     * @param level Le niveau actuel
     */
    public Ball(Level level, BackgroundMusic bgMusic){
        this.bgMusic = bgMusic;
        this.level = level;
        resetToBallDefault(); 
    }

    /**
     * Fais avancer la balle sur l'axe horizontal en fonction de sa vitesse
     * @param ballXPos La position Y actuelle de la balle
     * @return La nouvelle position Y de la balle
     */
    public double ballMovementX(double ballXPos){return ballXPos+ballXSpeed;}

    /**
     * Gère le mouvement horizontal de la balle en détectant les collisions avec les bordures de l'écran
     * 
     * @param ballXPos La position X actuelle de la balle
     * @param width La largeur de l'écran de jeu
     * @return La nouvelle position X de la balle
     */
    public double ballMovementX(double ballXPos, int width){
        if (ballXPos <= 0 || ballXPos >= width - this.getBallSize()) this.collisionX();
        return this.ballMovementX(ballXPos) ;
    }

    /**
     * Inverse la direction de la balle en X lors d'une collision
     */
    public void collisionX(){
        bgMusic.playSoundEffect("ball");
        this.ballXSpeed=-ballXSpeed;
    }

    // pour les tests
    public void collisionXtest(){
        this.ballXSpeed=-ballXSpeed;
    }

    public void collisionYtest(){
        this.ballYSpeed=-ballYSpeed;
    }

    /**
     * Fais avancer la balle sur l'axe vertical en fonction de sa vitesse
     * @param ballYPos La position Y actuelle de la balle
     * @return La nouvelle position Y de la balle
     */
    public double ballMovementY(double ballYPos){return ballYPos+ballYSpeed;}

    /**
     * Gère le mouvement vertical de la balle en détectant les les collisions avec les bords
     * de l'écran et avec la raquette
     * 
     * @param ballYPos La position X actuelle de la balle
     * @param ballXPos La position Y actuelle de la balle
     * @param racketXPos La position X actuelle de la raquette
     * @param racketYPos La position Y actuelle de la raquette
     * @return La nouvelle position Y de la balle
     */
    public double ballMovementY(double ballYPos, double ballXPos, double racketXPos, double racketYPos){
        if (ballYPos <= 0 || isBallTouchingRacket(ballYPos, ballXPos, racketXPos, racketYPos)) {
            this.collisionY();
        }
        return this.ballMovementY(ballYPos) ;
    }

    /**
     * Inverse la direction de la balle en Y lors d'une collision
     */
    public void collisionY(){
        bgMusic.playSoundEffect("ball");
        this.ballYSpeed=-ballYSpeed;
    }

    /**
     * Change la vitesse de la balle en respectant les limites
     * @param nbr La valeur à ajouter à la vitesse de la balle
     */
    public void changeSpeed(double nbr){
        this.ballXSpeed += nbr ; 
        this.ballYSpeed += nbr; 
        this.ballXSpeed = Math.max(MIN_SPEED, Math.min(ballXSpeed, MAX_SPEED));
        this.ballYSpeed = Math.max(MIN_SPEED, Math.min(ballYSpeed, MAX_SPEED));
    }

    /**
     * Change la taille de la balle en respectant les limites
     * @param nbr La valeur à ajouter à la taille de la balle
     */
    public void changeSize(double nbr){
        this.ballSize += nbr; 
        this.ballSize = Math.max(MIN_SIZE, Math.min(ballSize, MAX_SIZE));
    }

    /**
     * Change la puissance de la balle en respectant les limites
     * @param nbr La valeur à ajouter à la puissance de la balle
     */
    public void changePower(int nbr){
        this.ballPower += nbr;
        ballPower = Math.max(MIN_POWER, Math.min(ballPower, MAX_POWER));
    }

    /**
     * Change les paramètres de la balle en fonction du niveau actuel
     * @param speed La vitesse de la balle
     * @param size La taille de la balle
     * @param power La puissance de la balle
     */
    public void setLevelProperties(double speed, int size, int power){
        setBallXSpeed(speed);
        setBallYSpeed(speed);
        setBallSize(size);
        setBallPower(power);
    }

    /**
     * Remet les attributs de la balle à leur valeur par défaut
     */
    public void resetToBallDefault(){
        setBallXSpeed(1.5);
        setBallYSpeed(1.5);
        setBallSize(25);
        setBallPower(1);
    }

    /**
     * Gère la collision de la balle avec la raquette
     * @param racketYPos La position Y actuelle de la raquette
     * @param racketHeight La hauteur de la raquette
     * @return La nouvelle position Y de la balle
     */
    public double collisionRacket(double racketYPos, int racketHeight){return racketYPos - racketHeight / 2 - ballSize ;}
    
    /**
     * Change la vitesse de la balle pour le prochain niveau
     */
    public void setNextLevelSpeed(){changeSpeed(0.2);}

     /**
     * Vérifie si la balle entre en collision avec la raquette
     *
     * @param ballYPos La position actuelle Y de la balle
     * @param ballXPos La position actuelle X de la balle
     * @param racketXPos La position actuelle X de la raquette
     * @param racketYPos La position actuelle Y de la raquette
     * @return {@code true} si la balle touche la raquette, {@code false} sinon
     */
    private boolean isBallTouchingRacket(double ballYPos, double ballXPos, double racketXPos, double racketYPos){
        boolean collisionY = ballYPos + this.getBallSize() >= racketYPos - level.getRaquette().getRacketHeight() / 2 && ballYPos <= racketYPos + level.getRaquette().getRacketHeight() / 2;
        boolean collisionX = ballXPos + this.getBallSize() >= racketXPos - level.getRaquette().getRacketWidth() / 2 && ballXPos <= racketXPos + level.getRaquette().getRacketWidth() / 2;
        return collisionY && collisionX;
    }

    // GETTERS

    /**
     * Retourne la direction de la balle en X
     * @return {@code ballXSpeed} La direction de la balle en X
     */
    public double getBallXSpeed(){ return this.ballXSpeed;}

    /**
     * Retourne la direction de la balle en Y
     * @return {@code ballYSpeed} La direction de la balle en Y
     */
    public double getBallYSpeed(){ return this.ballYSpeed;}

    /**
     * Retourne la taille de la balle
     * @return {@code ballSize} La taille de la balle
     */
    public double getBallSize(){ return this.ballSize;}

    /**
     * Retourne la puissance de la balle
     * @return {@code ballPower} La puissance de la balle
     */
    public int getBallPower(){ return this.ballPower;}

    // SETTERS

    /**
     * Change la direction de la balle en X
     * @param speed La nouvelle direction de la balle en X
     */
    public void setBallXSpeed(double speed){ this.ballXSpeed = Math.max(MIN_SPEED, Math.min(speed, MAX_SPEED));}

    /**
     * Change la direction de la balle en Y
     * @param speed La nouvelle direction de la balle en Y
     */
    public void setBallYSpeed(double speed){ this.ballYSpeed = Math.max(MIN_SPEED, Math.min(speed, MAX_SPEED));}

    /**
     * Change la taille de la balle
     * @param size La nouvelle taille de la balle
     */
    public void setBallSize(int size){ this.ballSize = Math.max(MIN_SIZE, Math.min(size, MAX_SIZE));}

    /**
     * Change la puissance de la balle
     * @param power La nouvelle puissance de la balle
     */
    public void setBallPower(int power){ this.ballPower = Math.max(MIN_POWER, Math.min(power, MAX_POWER));}

}

