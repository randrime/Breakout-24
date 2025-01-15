package org.openjfx.view;

import org.openjfx.controller.BackgroundMusic;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;


/**
 * Classe responsable de l'affichage du menu de pause
 */
public class MenuPause extends VBox{
    /** Booleen permettant de connaître l'état de jeu (exécution/pause) */
    private BooleanProperty isPaused = new SimpleBooleanProperty(false);
    private BackgroundMusic bgMusic;

    /**
     * Constructeur de la classe
     * Créé un menu de pause visuel
     * @param resumeAction Action à effectuer lors de la reprise du jeu
     * @param restartAction Action à effectuer lors du redémarrage du jeu
     * @param mainMenuAction Action à effectuer lors du retour au menu principal
     */
    public MenuPause(BackgroundMusic bgMusic, Runnable resumeAction, Runnable restartAction, Runnable mainMenuAction, Runnable optionsMenuAction){
        this.bgMusic = bgMusic;
        
        this.setStyle("-fx-background-color: rgba(0, 0, 0, 0.7); -fx-padding: 20;");
        VBox pauseBox = new VBox();
        pauseBox.setAlignment(Pos.CENTER);
        pauseBox.setSpacing(10);

        Button resumeBtn = new Button("Reprendre");
            resumeBtn.setOnAction(event->{
                bgMusic.playSoundEffect("button");
                isPaused.set(false);
                resumeAction.run();
        });

        Button restartBtn = new Button("Relancer");
            restartBtn.setOnAction(event->{
            bgMusic.playSoundEffect("button");
            isPaused.set(false);
            restartAction.run();
        });

        Button mainMenuBtn = new Button("Retour au menu");
            mainMenuBtn.setOnAction(event->{
            bgMusic.playSoundEffect("button");
            isPaused.set(false);
            mainMenuAction.run();
        });

        Button optionsBtn = new Button("Options");
        optionsBtn.setOnAction(event -> {
            isPaused.set(false);
            optionsMenuAction.run();
        });

        pauseBox.getChildren().addAll(resumeBtn, restartBtn, optionsBtn, mainMenuBtn);
        this.getChildren().add(pauseBox);
        this.setVisible(false);

        resumeBtn.getStyleClass().add("arcade-button");
        restartBtn.getStyleClass().add("arcade-button");
        mainMenuBtn.getStyleClass().add("arcade-button");
        optionsBtn.getStyleClass().add("arcade-button");
    }

    /**
     * Constructeur de la classe
     * Créé un menu de pause visuel
     * @param resumeAction Action à effectuer lors de la reprise du jeu
     */
    public MenuPause(BackgroundMusic bgMusic, Runnable resumeAction){
        this.setStyle("-fx-background-color: rgba(0, 0, 0, 0.7); -fx-padding: 20;");
        VBox pauseBox = new VBox();
        pauseBox.setAlignment(Pos.CENTER);
        pauseBox.setSpacing(10);
    
        Button resumeBtn = new Button("Reprendre");
        resumeBtn.setOnAction(event->{
            bgMusic.playSoundEffect("button");
            isPaused.set(false);
            resumeAction.run();
        });
        pauseBox.getChildren().addAll(resumeBtn);
        this.getChildren().add(pauseBox);
        this.setVisible(false);
    }

    /**
     * Getter de l'état de pause
     * @return {@code isPaused} L'état de pause
     */
    public BooleanProperty pausedProperty(){return isPaused;}

    /**
     * Affiche le menu de pause
     */
    public void showPauseMenu(){
        bgMusic.playSoundEffect("pause");
        this.setVisible(true);
        isPaused.set(true);
    }

    /**
     * Cache le menu de pause
     */
    public void hideMenu(){
        this.setVisible(false);
        isPaused.set(false);
    }
}
