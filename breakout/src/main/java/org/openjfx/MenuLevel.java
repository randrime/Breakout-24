package org.openjfx;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class MenuLevel {

    private VBox levelBox;
    private Button[] levelButtons;
    private Button btnRetour;
    private Button btnEditorLevel;
    static boolean showLevelEditorBtn=false;
    private Image backgroundImage;

    public MenuLevel() {
        this.levelBox = new VBox(20);
        this.levelBox.setPadding(new Insets(20));
        this.levelBox.setAlignment(Pos.CENTER);

        //Créer le titre 
        Label titleLabel = new Label("Séléction de niveaux ");
        titleLabel.setStyle("-fx-font-size: 50;");
        titleLabel.getStyleClass().add("titre-menu");

        //Créer une grille pour les boutons de niveaux  
        GridPane gridPane = new GridPane();
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        gridPane.setAlignment(Pos.CENTER);

        this.levelButtons = new Button[10];
        for (int i = 0; i < 10; i++) {
            this.levelButtons[i] = new Button("Niveau : " + (i + 1));
            gridPane.add(levelButtons[i], i % 5, i / 5); // 5 boutons par ligne
            levelButtons[i].getStyleClass().add("arcade-button");
        }

        //Bouton retour
        this.btnRetour = new Button("Retour au menu");
        btnRetour.getStyleClass().add("arcade-button");

        //Ajouter les éléments à la boîte principale 
        this.levelBox.getChildren().addAll(titleLabel, gridPane, btnRetour);

        // Ajouter un background à la VBox
        try {
            backgroundImage = new Image(getClass().getResource("/org/openjfx/images/Menu_briques.png").toExternalForm());
        } catch (Exception e) {
            backgroundImage = new Image("https://static.vecteezy.com/ti/vecteur-libre/p2/7233624-brique-noir-mur-texture-fond-brique-sombre-motif-bloc-pierre-structure-toile-de-fond-mur-brique-sombre-modele-realiste-abstrait-moderne-fond-d-ecran-conception-illustrationle-vectoriel.jpg");
        }
        BackgroundImage bgImage = new BackgroundImage(backgroundImage, null, null, null,
                new BackgroundSize(100, 100, true, true, false, true)); // Le dernier paramètre active le cover de la VBox
        Background bgMenu = new Background(bgImage);
        levelBox.setBackground(bgMenu);

    }
    //Accesseurs

    public VBox getLevelBox() {
        return this.levelBox;
    }

    public Button[] getLevelButtons() {
        return this.levelButtons;
    }

    public Button getBtnRetour() {
        return this.btnRetour;
    }
}
