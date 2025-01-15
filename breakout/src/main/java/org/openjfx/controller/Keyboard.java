package org.openjfx.controller;

import org.openjfx.model.Racket;
import org.openjfx.view.MenuPause;

import javafx.animation.Timeline;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

/**
 * Classe qui gère les contrôles et les mouvements de la raquette
 */
public class Keyboard {
    private boolean leftPressed = false;
    private boolean rightPressed = false;
    private boolean spacePressed = false;
    private final Racket raquette;
    private final Timeline tl;
    private final MenuPause menuPause;
    private boolean gameStarted;

    /**
     * Constructeur de Keyboard
     * @param raquette La raquette à contrôler
     * @param tl La timeline du jeu
     * @param menuPause Le menu pause du jeu
     */
    public Keyboard(Racket raquette, Timeline tl, MenuPause menuPause){
        this.raquette = raquette;
        this.tl = tl;
        this.menuPause = menuPause;
        this.gameStarted = false;
    }

    /**
     * Détecte quelles touches sont pressées ou relâchées et
     * met à jour les booléens correspondants
     * @param scene La scène dans laquelle les événements de clavier sont détectés
     */
    public void isPress(Scene scene){
        scene.setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case LEFT -> leftPressed = true;
                case RIGHT -> rightPressed = true;
                case SPACE -> spacePressed = true;
                default -> {
                }
            }
        });
        scene.setOnKeyReleased(e -> {
            switch (e.getCode()) {
                case LEFT -> leftPressed = false;
                case RIGHT -> rightPressed = false;
                case SPACE -> spacePressed = false;
                default -> {
                }
            }
        });    
    }

    /**
     * Gère le mouvement horizontal de la raquette en fonction des touches pressées
     * @param racketXPos La position X actuelle de la raquette
     * @param width La largeur de l'écran, utilisée pour limiter les moments
     * @return La nouvelle position X de la raquette
     */
    public double racketMovement(double racketXPos, int width){
        if(leftPressed){return raquette.moveLeft(racketXPos) ;}
        else if(rightPressed){return raquette.moveRight(racketXPos, width) ;}
        else{return racketXPos;}
    }

    /**
     * Active le dash quand on appuie sur la barre d'espace.
     * Réinitialise le booléen spacePressed après l'action et applique le cooldown du dash.
     */
    public void dash(){
        if (spacePressed) {
            spacePressed = false ;
            raquette.dash();
        }
        raquette.cooldown();
    }

    /**
     * Configure un filtre d'événements sur la scène pour afficher le menu pause
     * lorsque la touche ÉCHAP est pressée
     * @param scene La scène sur laquelle appliquer le filtre d'événements
     */
    //fonction pour afficher le menu PAUSE quand on appuie sur ECHAP
    public void configurePauseControl(Scene scene) {
        scene.getStylesheets().add("org/openjfx/styles.css");
        scene.addEventFilter(KeyEvent.KEY_PRESSED, event -> { //ajout d'un filtre d'event
            if (event.getCode() == KeyCode.ESCAPE) {
                if(gameStarted){
                    if (!menuPause.pausedProperty().get()) { //si le jeu n'est pas en pause
                    //on stop la timeline et on affiche le menu
                        tl.pause(); 
                        menuPause.showPauseMenu();
                    }else{
                        event.consume();
                    }
                }          
                event.consume(); //empêche les autres gestionnaires de recevoir ECHAP   
            }                    //quand échap est pressée
        });
    }

     /**
     * Reprend le jeu en cachant le menu pause et en lançant la timeline
     */
    public void resume(){
        menuPause.hideMenu();
        tl.play();
    }
    
    /**
     * Définit si le jeu a commencé ou non
     * @param started {@code true} si le jeu a commencé, {@code false} sinon
     */
    public void setGameStarted(boolean started){
        this.gameStarted = started;
    }

}