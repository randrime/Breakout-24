package org.openjfx;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;

/**
 * Classe qui gère l'éditeur de niveaux
 */
public class EditeurNiveau {

    /** Nombre de lignes pour les boutons */
    private int rows = 5;
    /** Nombre de colonnes pour les boutons */
    private int cols = 12;
    /** Grille de boutons */
    private int[][] grid = new int[rows][cols];
    /** Tableau de boutons */
    private Button[][] buttons = new Button[rows][cols];
    /** Type actuel de brique */
    private int currentType = 1;

    /**
     * Constructeur de EditeurNiveau (vide)
     */
    public EditeurNiveau() {}

    /**
     * Affiche l'éditeur de niveaux
     * @param stage La fenêtre principale
     * @param sceneMenu La scène du menu principal
     * @param breakout L'instance de BreakOut
     */
    public void show(Stage stage, Scene sceneMenu, BreakOut breakout) {
        GridPane gridPane = new GridPane();
        gridPane.setHgap(5);
        gridPane.setVgap(5);
        gridPane.setAlignment(Pos.CENTER); 
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                //creation de boutons 
                Button btn = new Button();
                btn.setPrefSize(60, 40);
                btn.setStyle("-fx-background-color: white;");
                final int x = i; 
                final int y = j;
                btn.setOnAction(e -> {
                    grid[x][y] = currentType;
                    updateButtonStyle(btn, currentType);
                });
                buttons[i][j] = btn;
                gridPane.add(btn, j, i);
            }
        }
        HBox typeSelector = new HBox(10);
        typeSelector.setAlignment(Pos.CENTER);
        for (int i = 0; i <= 4; i++) {
            Button typeBtn = new Button("Type " + i);
            final int type = i;
            typeBtn.getStyleClass().add("arcade-button2");
            typeBtn.setOnAction(e -> currentType = type);
            typeSelector.getChildren().add(typeBtn);
        }
        Button saveButton = new Button("Sauvegarder et Jouer");
        saveButton.getStyleClass().add("arcade-button2");
        saveButton.setOnAction(e -> {

            //sauvegarder la partie dans un fichier texte pour pouvoir retanter sa chance une deuxieme fois 
            saveLevelFichier("src/main/resources/org/openjfx/fichierNiveaux/niveaux20.txt");
            breakout.playEditorLevel(stage);
        });
        Button backButton = new Button("Retour au menu");
        backButton.getStyleClass().add("arcade-button2");
        backButton.setOnAction(e -> stage.setScene(sceneMenu));
        VBox editorBox = new VBox(20, gridPane, typeSelector, saveButton, backButton);
        editorBox.setAlignment(Pos.CENTER);
        editorBox.setPadding(new javafx.geometry.Insets(20));
        Image backgroundImage = new Image("https://static.vecteezy.com/ti/vecteur-libre/p2/7233624-brique-noir-mur-texture-fond-brique-sombre-motif-bloc-pierre-structure-toile-de-fond-mur-brique-sombre-modele-realiste-abstrait-moderne-fond-d-ecran-conception-illustrationle-vectoriel.jpg");
        BackgroundImage bgImage = new BackgroundImage(
            backgroundImage,null,null,null,
            new BackgroundSize(100, 100, true, true, false, true)
        );
        Background bgMenu = new Background(bgImage);
        editorBox.setBackground(bgMenu);
        Scene editorScene = new Scene(editorBox, 1024, 968);
        editorScene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm()); // lier la styles sheet pour les boutons
        stage.setScene(editorScene);
    }

    /**
     * Mettre à jour le style d'un bouton
     * @param button Bouton à mettre à jour
     * @param t Type de brique
     */
    public void updateButtonStyle(Button button, int t) {
        // changement du type de boutons  
        switch (t) {
            case 0:
                button.setStyle("-fx-background-color: white;");
                break;
            case 1:
                button.setStyle("-fx-background-color: blue;");
                break;
            case 2:
                button.setStyle("-fx-background-color: violet;");
                break;
            case 3:
                button.setStyle("-fx-background-color: red;");
                break; 
            case 4:
                button.setStyle("-fx-background-color: red;");
                break;
            default:
                break;
        }
    }

    /**
     * Sauvegarder le niveau dans un fichier
     * @param file Nom du fichier
     */
    public void saveLevelFichier(String file) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) { // pour effacer tout le contenu ancien du fichier ou cree un nouveaux si il n'existe pas 
            for (int[] row : grid) {
                for (int cell : row) {
                    //lire le contenu du grid de l'editeur niveaux actuelle et ajouter casse par case la valeur dans le fichier pour le relire et cree la partie
                    writer.write(String.valueOf(cell));
                }
                // descendre a la ligne a chaque fin de lignes pour obtenir une matrice
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Setter pour la grille de l'éditeur de niveaux
     * @param i Ligne
     * @param j Colonne
     * @param g Valeur
     */
    public void setGrid(int i, int j, int g){
        this.grid[i][j] = g;
    }
    
}
