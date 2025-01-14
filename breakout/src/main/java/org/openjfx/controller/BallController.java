package org.openjfx.controller;

import org.openjfx.model.Ball;
import org.openjfx.model.Raquette;

/**
 * Classe qui gère les mouvements et les collisions de la balle
 */
public class BallController {
    /** Instance de la balle */
    private final Ball ball;
    /** Instance de la raquette pour gérer les collisions */
    private final Raquette racket;

    /**
     * Constructeur de BallController
     * 
     * @param ball L'objet ball associé au contrôleur
     * @param racket L'objet raquette associé au contrôleur
     */
    public BallController(Ball ball, Raquette racket) {
        this.ball = ball;
        this.racket = racket;
      
    }

    // ---------- MOUVEMENT BALL ----------

    /**
     * Gère le mouvement horizontal de la balle en détectant les collisions
     * avec les bords de l'écran
     * 
     * @param ballXPos La position X actuelle de la balle
     * @param width La largeur de l'écran de jeu
     * @return La nouvelle position X de la balle
     */
    public double ballMovementX(double ballXPos, int width){
        if (ballXPos <= 0 || ballXPos >= width - ball.getBallSize()) {
            ball.collisionX();
        } 
        return ball.ballMovementX(ballXPos) ;
    }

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
            ball.collisionY();
        }
        return ball.ballMovementY(ballYPos) ;
    }

    /**
     * Vérifie si la balle entre en collision avec la raquette
     *
     * @param ballYPos La position actuelle Y de la balle
     * @param ballXPos La position actuelle X de la balle
     * @param racketXPos La position actuelle X de la raquette
     * @param racketYPos La position actuelle Y de la raquette
     * @return {@code true} si la balle touche la raquette, {@code false} sinon
     */
    // TODO : Amélioration des collisions, c'est juste temporaire
    private boolean isBallTouchingRacket(double ballYPos, double ballXPos, double racketXPos, double racketYPos){
        boolean collisionY = ballYPos + ball.getBallSize() >= racketYPos - racket.getRacketHeight() / 2 &&
                             ballYPos <= racketYPos + racket.getRacketHeight() / 2;
        boolean collisionX = ballXPos + ball.getBallSize() >= racketXPos - racket.getRacketWidth() / 2 &&
                             ballXPos <= racketXPos + racket.getRacketWidth() / 2;
    
        return collisionY && collisionX;
    }

    /**
     * Réinitialise la couleur, vitesse, puissance et la taille de la balle
     */
    public void resetBall() {
        ball.resetToBallDefault();
    }
}