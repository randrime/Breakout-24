package org.openjfx;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class EditeurNiveau {
    private int rows = 5; // nombre lignes de boutons
    private int cols = 12; // nombre de boutons sur chaque ligne
    private int[][] grid = new int[rows][cols]; // le grid qui contient tout les boutons
    private Button[][] buttons = new Button[rows][cols]; // tableau de bouton
    private int currentType = 1; // le type de brick de base est blanc

    public void show(Stage stage, Scene sceneMenu, BreakOut breakout) {
        // GridPane pour la grille de boutons
        GridPane gridPane = new GridPane();
        gridPane.setHgap(5); // separaion entre les collones
        gridPane.setVgap(5); // separaion entre les lignes
        gridPane.setAlignment(Pos.CENTER); 

        // remplir la grille avec des boutons
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                //creation de boutons 
                Button btn = new Button();
                btn.setPrefSize(60, 40);
                btn.setStyle("-fx-background-color: white;"); // type de base brick de couleur blanche (resistance 0)
                final int x = i; 
                final int y = j;
                btn.setOnAction(e -> {
                    grid[x][y] = currentType;
                    updateButtonStyle(btn, currentType); // a chaque fois que le boutons est cliquez (l'emplacement de la brique) on mettra le type selectionner a ce moment donner
                });

                //lier le boutons cree dans la grid
                buttons[i][j] = btn;
                gridPane.add(btn, j, i);
            }
        }

        // Sélecteur de type
        HBox typeSelector = new HBox(10);
        typeSelector.setAlignment(Pos.CENTER);
        for (int i = 0; i <= 4; i++) {
            Button typeBtn = new Button("Type " + i);
            final int type = i;
            typeBtn.getStyleClass().add("arcade-button2");

            // le type actuelle change quand on clique sur un des boutons des types 
            typeBtn.setOnAction(e -> currentType = type);
            typeSelector.getChildren().add(typeBtn);
        }

        // Boutons "Sauvegarder et Jouer" et "Retour au menu"
        Button saveButton = new Button("Sauvegarder et Jouer");
        saveButton.getStyleClass().add("arcade-button2");
        saveButton.setOnAction(e -> {

            //sauvegarder la partie dans un fichier texte pour pouvoir retanter sa chance une deuxieme fois 
            saveLevelFichier();

            //Commencer la partie cree
            breakout.playEditorLevel(stage);
        });

        Button backButton = new Button("Retour au menu");
        backButton.getStyleClass().add("arcade-button2");
        backButton.setOnAction(e -> stage.setScene(sceneMenu));

        // mettre tous les éléments dans une VBox
        VBox editorBox = new VBox(20, gridPane, typeSelector, saveButton, backButton);
        editorBox.setAlignment(Pos.CENTER);
        editorBox.setPadding(new javafx.geometry.Insets(20));

        // creation du backgroud
        Image backgroundImage = new Image("https://static.vecteezy.com/ti/vecteur-libre/p2/7233624-brique-noir-mur-texture-fond-brique-sombre-motif-bloc-pierre-structure-toile-de-fond-mur-brique-sombre-modele-realiste-abstrait-moderne-fond-d-ecran-conception-illustrationle-vectoriel.jpg");
        BackgroundImage bgImage = new BackgroundImage(
            backgroundImage,null,null,null,
            new BackgroundSize(100, 100, true, true, false, true)
        );
        Background bgMenu = new Background(bgImage);

        //ajout du background a la vbox de l'editeur
        editorBox.setBackground(bgMenu);


        // Créer et afficher la scène
        Scene editorScene = new Scene(editorBox, 1024, 968);
        editorScene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm()); // lier la styles sheet pour les boutons
        stage.setScene(editorScene);
    }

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

    public void saveLevelFichier() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src/main/resources/org/openjfx/fichierNiveaux/niveaux20.txt"))) { // pour effacer tout le contenu ancien du fichier ou cree un nouveaux si il n'existe pas encore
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
}
