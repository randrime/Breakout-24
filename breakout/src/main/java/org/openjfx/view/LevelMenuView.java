package org.openjfx.view;

import org.openjfx.model.MenuLevel;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Classe qui gère l'affichage du menu de la sélection de niveaux
 */
public class LevelMenuView {
    /** Largeur de la fenêtre */
    private final int width;
    /** Hauteur de la fenêtre */
    private final int height;
    /** Instance de MenuLevel */
    private final MenuLevel menuLevel;

    /**
     * Constructeur de LevelMenuView
     * 
     * @param width Largeur de la fenêtre
     * @param height Hauteur de la fenêtre
     */
    public LevelMenuView(int width, int height) {
        this.width = width;
        this.height = height;
        this.menuLevel = new MenuLevel();
    }

    /**
     * Affiche le menu de sélection de niveaux et configure les interactions avec les boutons
     * 
     * @param stage Le stage principal
     * @param sceneMenu La scène du menu principal
     * @param startHandler L'interface pour gérer le démarrage du jeu
     */
    public void showLevelSelection(Stage stage, Scene sceneMenu, StartHandler startHandler) {
        VBox levelBox = new VBox(); //on crée une nouvelle VBox pour ne pas utiliser la même pour plusieurs scènes

        levelBox.setAlignment(Pos.CENTER); //aligne tous les éléments de levelBox au centre
        levelBox.setPrefSize(width, height);
        levelBox.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

        Node menuLevelContent = menuLevel.getLevelBox();
        VBox.setVgrow(menuLevelContent, Priority.ALWAYS);

        levelBox.getChildren().add(menuLevel.getLevelBox()); //on ajoute le contenu de menulevel à vbox

        Scene levelScene = new Scene(levelBox, width, height);
        levelScene.getStylesheets().add("org/openjfx/styles.css");
        stage.setScene(levelScene);

        //configure les actions pour chaque bouton de niveau
        for (int i = 0; i < menuLevel.getLevelButtons().length; i++) {
            final int level = i + 1;
            menuLevel.getLevelButtons()[i].setOnAction(e -> startHandler.startGame(stage, level));
        }

        menuLevel.getBtnRetour().setOnAction(e -> stage.setScene(sceneMenu));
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
