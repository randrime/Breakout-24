package org.openjfx.view;

import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.*;

/**
 * Classe responsable de l'affichage du menu de niveau
 */
public class MenuLevel {

    /** Canvas de dessin */
    private VBox levelBox;
    /** Liste des boutons de niveau */
    private Button[] levelButtons;
    /** Liste des boutons de niveau spécifique */
    private Button[] specificLevelButtons;
    /** Bouton de retour */
    private Button btnRetour;
    /** Bouton pour accéder à l'éditeur de niveau */
    private Button btnEditorLevel;
    /** Booléen pour afficher ou non le bouton de l'éditeur de niveau */
    public static boolean showLevelEditorBtn=false;

    /**
     * Constructeur de la classe
     * Créé un menu de niveau visuel
     */
    public MenuLevel() {
        this.levelBox = new VBox(20);
        this.levelBox.setPadding(new Insets(20));
        this.levelBox.setAlignment(Pos.CENTER);
        Label titleLabel = new Label("Jouer en aléatoire");
        titleLabel.setStyle("-fx-font-size: 50;");
        titleLabel.getStyleClass().add("titre-menu");
        GridPane gridPane = new GridPane();
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        gridPane.setAlignment(Pos.CENTER);

        this.levelButtons = new Button[10];
        for (int i = 0; i < 10; i++) {
            this.levelButtons[i] = new Button("Niveau : " + (i + 1));
            gridPane.add(levelButtons[i], i % 5, i / 5);
            levelButtons[i].getStyleClass().add("arcade-button");
        }

        Label titleLabel2 = new Label("Selectionner un niveau");
        titleLabel2.setStyle("-fx-font-size: 50;");
        titleLabel2.getStyleClass().add("titre-menu"); 
        GridPane gridPane2 = new GridPane();
        gridPane2.setHgap(10);
        gridPane2.setVgap(10);
        gridPane2.setAlignment(Pos.CENTER);
        this.specificLevelButtons = new Button[10];
        for (int i = 0; i < 10; i++) {
            this.specificLevelButtons[i] = new Button("Niveau : " + (i + 1));
            gridPane2.add(specificLevelButtons[i], i % 5, i / 5);
            specificLevelButtons[i].getStyleClass().add("arcade-button");
        }
        this.btnRetour = new Button("Retour au menu");
        btnRetour.getStyleClass().add("arcade-button");
        this.btnEditorLevel = new Button("Personelle");
        btnEditorLevel.getStyleClass().add("arcade-button");
        if (showLevelEditorBtn) this.levelBox.getChildren().addAll(titleLabel, gridPane, titleLabel2, gridPane2, btnEditorLevel, btnRetour);
        else this.levelBox.getChildren().addAll(titleLabel, gridPane, titleLabel2, gridPane2, btnRetour);
        Image backgroundImage = new Image("https://static.vecteezy.com/ti/vecteur-libre/p2/7233624-brique-noir-mur-texture-fond-brique-sombre-motif-bloc-pierre-structure-toile-de-fond-mur-brique-sombre-modele-realiste-abstrait-moderne-fond-d-ecran-conception-illustrationle-vectoriel.jpg");
        BackgroundImage bgImage = new BackgroundImage(backgroundImage, null, null, null, new BackgroundSize(100, 100, true, true, false, true));
        Background bgMenu = new Background(bgImage);
        levelBox.setBackground(bgMenu);
    }


    // GETTERS

    /**
     * Getter pour le canvas de dessin
     * @return {@code levelBox} Le canvas de dessin
     */
    public VBox getLevelBox() {return this.levelBox;}
    /**
     * Getter pour les boutons de niveau
     * @return {@code levelButtons} Les boutons de niveau
     */
    public Button[] getLevelButtons() {return this.levelButtons;}
    /**
     * Getter pour les boutons de niveau spécifique
     * @return {@code specificLevelButtons} Les boutons de niveau spécifique
     */
    public Button[] getSpecificLevelButtons() {return this.specificLevelButtons;}
    /**
     * Getter pour le bouton de retour
     * @return {@code btnRetour} Le bouton de retour
     */
    public Button getBtnRetour() {return this.btnRetour;}
    /**
     * Getter pour le bouton de l'éditeur de niveau
     * @return {@code btnEditorLevel} Le bouton de l'éditeur de niveau
     */
    public Button getBtnEditeur() {return this.btnEditorLevel;}
    /**
     * Getter pour le booléen d'affichage du bouton de l'éditeur de niveau
     * @return {@code showLevelEditorBtn} Le booléen d'affichage du bouton de l'éditeur de niveau
     */
    public boolean getShowEditorLevel(){return showLevelEditorBtn;}

    // SETTERS

    /**
     * Setter pour le booléen d'affichage du bouton de l'éditeur de niveau
     * @param b Le booléen d'affichage du bouton de l'éditeur de niveau
     */
    public void setShowEditorLevel(boolean b) {showLevelEditorBtn = b;}
}
