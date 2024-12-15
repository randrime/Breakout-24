package org.openjfx.controller;

import org.openjfx.model.MenuPause;

import javafx.animation.Timeline;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class MenuPauseController {
    private final Timeline tl;
    private final MenuPause menuPause;
    private boolean gameStarted;

    public MenuPauseController(Timeline tl, MenuPause menuPause) {
        this.tl = tl;
        this.menuPause = menuPause;
        this.gameStarted = false;
    }
      //fonction pour afficher le menu PAUSE quand on appuie sur ECHAP
    public void configurePauseControl(Scene scene) {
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

    public void resume(){
        menuPause.hideMenu();
        tl.play();
    }
    
    public void setGameStarted(boolean started){
        this.gameStarted = started;
    }
}
