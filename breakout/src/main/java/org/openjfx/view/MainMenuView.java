package org.openjfx.view;

import org.openjfx.model.BackgroundMusic;

import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Classe qui gère l'affichage du menu principal
 */
public class MainMenuView {
    /** La musique de fond */
    private final BackgroundMusic bgMusic;
    /** La scène du menu principal */
    private final Scene sceneMainMenu;
    /** Indique si le jeu a commencé ou non */
    private boolean gameStarted;
    
    /**
     * Constructeur de MainMenuView
     * 
     * @param bgMusic La musique de fond du jeu
     * @param sceneMainMenu La scène du menu principal
     */
    public MainMenuView(BackgroundMusic bgMusic, Scene sceneMainMenu) {
        this.bgMusic = bgMusic;
        this.sceneMainMenu = sceneMainMenu;
        this.gameStarted = false;
    }

    /**
     * Affiche le menu principal et arrête la musique de fond
     * 
     * @param stage {@code true} si le jeu a commencé, {@code false} sinon
     */
    public void showMainMenu(Stage stage) {
        bgMusic.stopMusic();
        stage.setScene(sceneMainMenu);
        gameStarted = false;
    }
}