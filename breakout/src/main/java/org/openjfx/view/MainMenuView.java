package org.openjfx.view;

import org.openjfx.model.BackgroundMusic;

import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainMenuView {
    private BackgroundMusic bgMusic;
    private Scene sceneMainMenu;
    private boolean gameStarted;
    
    public MainMenuView(BackgroundMusic bgMusic, Scene sceneMainMenu) {
        this.bgMusic = bgMusic;
        this.sceneMainMenu = sceneMainMenu;
        this.gameStarted = false;
    }

    public void showMainMenu(Stage stage) {
        bgMusic.stopMusic();
        stage.setScene(sceneMainMenu);
        gameStarted = false;
    }

    public void setGameStarted(boolean started) {
        this.gameStarted = started;
    }
}