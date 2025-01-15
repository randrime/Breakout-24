package org.openjfx.model;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class MenuPause extends VBox{
    private BooleanProperty isPaused = new SimpleBooleanProperty(false);
    private final BackgroundMusic bgMusic;

    public MenuPause(BackgroundMusic bgMusic, Runnable resumeAction, Runnable restartAction, Runnable mainMenuAction, Runnable optionMenuAction){
        this.bgMusic = bgMusic;
        this.setStyle("-fx-background-color: rgba(0, 0, 0, 0.7); -fx-padding: 20;");
        
        VBox pauseBox = new VBox();
        pauseBox.setAlignment(Pos.CENTER);
        pauseBox.setSpacing(10);
    
        //bouton pour reprendre le jeu
       Button resumeBtn = new Button("Resume");
       resumeBtn.setOnAction(event->{
        bgMusic.playSoundEffect("button");
        isPaused.set(false);
        resumeAction.run();
       });

       //bouton pour relancer la partie
       Button restartBtn = new Button("Restart");
       restartBtn.setOnAction(event->{
        bgMusic.playSoundEffect("button");
        isPaused.set(false);
        restartAction.run();
       });

       Button mainMenuBtn = new Button("Main Menu");
       mainMenuBtn.setOnAction(event->{
        bgMusic.playSoundEffect("button");
        isPaused.set(false);
        mainMenuAction.run();
       });

       Button optionsBtn = new Button("Options");
       optionsBtn.setOnAction(event -> {
        isPaused.set(false);
        optionMenuAction.run();
       });

       //ajouter les boutons au menu
       pauseBox.getChildren().addAll(resumeBtn, restartBtn, optionsBtn, mainMenuBtn);
       this.getChildren().add(pauseBox);
       this.setVisible(false); //menu caché par défaut

       resumeBtn.getStyleClass().add("arcade-button");
       restartBtn.getStyleClass().add("arcade-button");
       mainMenuBtn.getStyleClass().add("arcade-button");
       optionsBtn.getStyleClass().add("arcade-button");
    }

    public MenuPause(BackgroundMusic bgMusic, Runnable resumeAction){
        this.bgMusic = bgMusic;
        
        this.setStyle("-fx-background-color: rgba(0, 0, 0, 0.7); -fx-padding: 20;");
        VBox pauseBox = new VBox();
        pauseBox.setAlignment(Pos.CENTER);
        pauseBox.setSpacing(10);
    
        //bouton pour reprendre le jeu
       Button resumeBtn = new Button("Resume");
       resumeBtn.setOnAction(event->{
        bgMusic.playSoundEffect("button");
        isPaused.set(false);
        resumeAction.run();
       });
       pauseBox.getChildren().addAll(resumeBtn);
       this.getChildren().add(pauseBox);
       this.setVisible(false); //menu caché par défaut
    }

    public BooleanProperty pausedProperty(){
        return isPaused;
    }

    public void showPauseMenu(){
        this.setVisible(true);
        isPaused.set(true);
    }

    public void hideMenu(){
        this.setVisible(false);
        isPaused.set(false);
    }
}
