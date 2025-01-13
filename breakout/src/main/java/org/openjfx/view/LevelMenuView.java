package org.openjfx.view;

import org.openjfx.model.MenuLevel;

import javafx.scene.Scene;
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
    private final MenuLevel levelSelection;
    private boolean gameStarted;

    /**
     * Constructeur de LevelMenuView
     * 
     * @param width Largeur de la fenêtre
     * @param height Hauteur de la fenêtre
     */
    public LevelMenuView(int width, int height) {
        this.width = width;
        this.height = height;
        this.levelSelection = new MenuLevel();
    }

    /**
     * Affiche le menu de sélection de niveaux et configure les interactions avec les boutons
     * 
     * @param stage Le stage principal
     * @param sceneMenu La scène du menu principal
     * @param startHandler L'interface pour gérer le démarrage du jeu
     */
    public void showLevelSelection(Stage stage, Scene sceneMenu, StartHandler startHandler) {
         // Réinitialiser le contenu de la scène actuelle
        stage.getScene().setRoot(levelSelection.getLevelBox());
        
        // Ajout des styles et gestionnaires d'événements comme avant
        stage.getScene().getStylesheets().add("org/openjfx/styles.css");
        //Scene levelScene = new Scene(levelSelection.getLevelBox(), width, height);
        //levelScene.getStylesheets().add("org/openjfx/styles.css"); // Connecter le stylesheet à la VBox
        //stage.setScene(levelScene);
        gameStarted = false;
    
        // Gestionnaire d'événements pour les boutons de niveau aleatoires
        for (int i = 0; i < levelSelection.getLevelButtons().length; i++) {
            final int level = i + 1;
            levelSelection.getLevelButtons()[i].setOnAction(e -> {
                startHandler.startGame(stage, level);
            });
        }
        // Gestionnaire d'événements pour les boutons de niveau lu par des fichier
        for (int i=0; i< levelSelection.getSpecificLevelButtons().length; i++){
            final int level = i+11;
            levelSelection.getSpecificLevelButtons()[i].setOnAction(e -> {
                startHandler.startGame(stage,level);
            });
        }

        // si au moins un niveaux est deja cree par le joueur au paravent le bouton fait start game en lissant le fichier niveaux 20 qui contient le dernier niveaux editer par le joueur
        if(levelSelection.getShowEditorLevel()){
            levelSelection.getBtnEditeur().setOnAction(e -> {
            startHandler.startGame(stage,20);
        });
        }
    
        // Gestionnaire d'événements pour le bouton de retour
        levelSelection.getBtnRetour().setOnAction(e -> {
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
