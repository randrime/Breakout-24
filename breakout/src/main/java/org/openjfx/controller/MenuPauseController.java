package org.openjfx.controller;

import org.openjfx.model.MenuPause;

import javafx.animation.Timeline;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

/**
 * Classe qui contrôle l'affichage du menu pause, la reprise du jeu,
 * et configure les interactions liées à la touche ÉCHAP.
 */
public class MenuPauseController {
    /** La timeline du jeu. */
    private final Timeline tl;
    /** Le menu pause associé au contrôleur. */
    private final MenuPause menuPause;
    /** Indique si le jeu a commencé ou non. */
    private boolean gameStarted;

    /**
     * Constructeur de MenuPauseController.
     *
     * @param tl La timeline utilisée pour gérer le jeu
     * @param menuPause L'objet représentant le menu pause
     */
    public MenuPauseController(Timeline tl, MenuPause menuPause) {
        this.tl = tl;
        this.menuPause = menuPause;
        this.gameStarted = false;
    }

    /**
     * Configure un filtre d'événements sur la scène pour afficher le menu pause
     * lorsque la touche ÉCHAP est pressée
     *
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
     *
     * @param started {@code true} si le jeu a commencé, {@code false} sinon
     */
    public void setGameStarted(boolean started){
        this.gameStarted = started;
    }
}