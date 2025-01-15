package org.openjfx.view;

import org.openjfx.controller.BackgroundMusic;

import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Classe qui gère l'affichage du menu de la sélection de niveaux
 */
public class LevelMenuView {
    /** Instance de MenuLevel */
    private final MenuLevel levelSelection;
    // private boolean gameStarted;
    private Scene sceneLevel ;

    /**
     * Constructeur de LevelMenuView
     * @param width Largeur de la fenêtre
     * @param height Hauteur de la fenêtre
     * @param menuLevel Instance de MenuLevel
     */
    public LevelMenuView(int width, int height, MenuLevel menuLevel) {
        this.levelSelection = menuLevel;
        this.sceneLevel = new Scene(levelSelection.getLevelBox(), width, height) ;
    }

    /**
     * Affiche le menu de sélection de niveaux et configure les interactions avec les boutons
     * @param stage Le stage principal
     * @param sceneMenu La scène du menu principal
     * @param startHandler L'interface pour gérer le démarrage du jeu
     */
    public void showLevelSelection(BackgroundMusic bgMusic, Stage stage, Scene sceneMenu, StartHandler startHandler) {
        stage.setScene(sceneLevel);
        stage.getScene().getStylesheets().add("org/openjfx/styles.css");
        for (int i = 0; i < levelSelection.getLevelButtons().length; i++) {
            final int level = i + 1;
            levelSelection.getLevelButtons()[i].setOnAction(e -> {
                bgMusic.playSoundEffect("button");
                startHandler.startGame(stage, level);
            });
        }
        for (int i=0; i< levelSelection.getSpecificLevelButtons().length; i++){
            final int level = i+11;
            levelSelection.getSpecificLevelButtons()[i].setOnAction(e -> {
                bgMusic.playSoundEffect("button");
                startHandler.startGame(stage,level);
            });
        }
        if(levelSelection.getShowEditorLevel()){
            levelSelection.getBtnEditeur().setOnAction(e -> {
                bgMusic.playSoundEffect("button");
                startHandler.startGame(stage,20);
            });
        }
        levelSelection.getBtnRetour().setOnAction(e -> {
            bgMusic.playSoundEffect("button");
            stage.setScene(sceneMenu);
        });
    }

    /**
     * Interface pour gérer le démarrage du jeu en fonction du niveau choisi
     */
    public interface StartHandler {
        /**
         * Démarre le jeu au niveau choisi
         * 
         * @param stage Le stage principal
         * @param level Le niveau à lancer
         */
        void startGame(Stage stage, int level);
    }
}
