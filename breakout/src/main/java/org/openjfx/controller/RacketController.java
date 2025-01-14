package org.openjfx.controller;

import org.openjfx.model.Raquette;

import javafx.scene.Scene;

/**
 * Classe qui gère les contrôles et les mouvements de la raquette
 */
public class RacketController {
    /** Indique si la flèche de gauche est pressée */
    private boolean leftPressed = false;
    /** Indique si la flèche de droite est pressée */
    private boolean rightPressed = false;
    /** Indique si la barre d'espace est pressée */
    private boolean spacePressed = false;
    /** Instance de la raquette à contrôler */
    private final Raquette racket;

    /**
     * Constructeur de RacketController
     * @param racket L'objet raquette associé au contrôleur
     */
    public RacketController(Raquette racket) {
        this.racket = racket;
    }

    /**
     * Détecte quelles touches sont pressées ou relâchées et
     * met à jour les booléens correspondants
     * @param scene La scène dans laquelle les événements de clavier sont détectés
     */
    public void isPress(Scene scene) {
        scene.setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case LEFT:
                    leftPressed = true; // La touche gauche est maintenue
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
                    break;
                default:
                    break;
            }
        });
    }
    

    // ---------- MOUVEMENT RAQUETTE ----------
    /**
     * Gère le mouvement horizontal de la raquette en fonction des touches pressées
     * 
     * @param racketXPosn La position X actuelle de la raquette
     * @param width La largeur de l'écran, utilisée pour limiter les moments
     * @return La nouvelle position X de la raquette
     */
    public double racketMovement(double racketXPos, int width){
        if(leftPressed){
            return racket.moveLeft(racketXPos) ;
        }
        if(rightPressed){
            return racket.moveRight(racketXPos, width) ;
        }
        else{
            return racketXPos;
        }
    }

    // ---------- DASH ----------
    /**
     * Active le dash quand on appuie sur la barre d'espace.
     * Réinitialise le booléen spacePressed après l'action et applique le cooldown du dash.
     */
    public void dash(){
        if (spacePressed) {
            spacePressed = false ;
            racket.dash() ; //Effectue l'action de dash
        }
        racket.cooldown(); //Applique le cooldown
    }
}