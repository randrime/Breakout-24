package org.openjfx.view;

import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.*;

/**
 * Classe responsable de l'affichage du menu principal
 */
public class MenuPrincipal {

    /** Le canvas de dessin */
    private VBox menuBox;
    /** Bouton pour jouer */
    private Button btnJouer;
    /** Bouton pour les options */
    private Button btnOption;
    /** Bouton pour les meilleurs scores */
    private Button btnMeilleursScores;
    /** Bouton pour quitter */
    private Button btnQuitter;
    /** Bouton pour les niveaux */
    private Button btnNiveaux;
    /** Bouton pour l'éditeur */
    private Button btnEditeur;

    /**
     * Constructeur initialisant les éléments graphiques du menu principal
     */
    public MenuPrincipal() {
        menuBox = new VBox(40);
        menuBox.setPadding(new Insets(20));
        menuBox.setAlignment(Pos.CENTER);
        Label titleLabel = new Label("Casse-brique");
        titleLabel.setStyle("-fx-font-size: 36;");
        btnJouer = new Button("Jouer");
        btnOption = new Button("Options");
        btnMeilleursScores = new Button("Meilleurs scores");
        btnQuitter = new Button("Quitter");
        btnNiveaux = new Button("Niveaux");
        btnEditeur = new Button("Editeur");
        menuBox.getChildren().addAll(titleLabel, btnJouer, btnOption, btnMeilleursScores, btnNiveaux, btnEditeur, btnQuitter);
        Image backgroundImage = new Image("https://static.vecteezy.com/ti/vecteur-libre/p2/7233624-brique-noir-mur-texture-fond-brique-sombre-motif-bloc-pierre-structure-toile-de-fond-mur-brique-sombre-modele-realiste-abstrait-moderne-fond-d-ecran-conception-illustrationle-vectoriel.jpg");
        BackgroundImage bgImage = new BackgroundImage(backgroundImage, null, null, null, new BackgroundSize(100, 100, true, true, false, true));
        Background bgMenu = new Background(bgImage);
        menuBox.setBackground(bgMenu);
        titleLabel.setStyle("-fx-font-size: 100;");
        titleLabel.getStyleClass().add("titre-menu");
        VBox.setMargin(titleLabel, new Insets(-200, 0, 0, 0));
        btnJouer.getStyleClass().add("arcade-button");
        btnOption.getStyleClass().add("arcade-button");
        btnMeilleursScores.getStyleClass().add("arcade-button");
        btnQuitter.getStyleClass().add("arcade-button");
        btnNiveaux.getStyleClass().add("arcade-button");
        btnEditeur.getStyleClass().add("arcade-button");
    }

    // GETTERS

    /**
     * Getter pour le canvas du menu
     * @return {@code menuBox} Le canvas du menu
     */
    public VBox getMenuBox() {return menuBox;}

    /**
     * Getter pour le bouton jouer
     * @return {@code btnJouer} Le bouton jouer
     */
    public Button getBoutonJouer() {return btnJouer;}

    /**
     * Getter pour le bouton options
     * @return {@code btnOption} Le bouton options
     */
    public Button getBoutonOptions() {return btnOption;}

    /**
     * Getter pour le bouton meilleurs scores
     * @return {@code btnMeilleursScores} Le bouton meilleurs scores
     */
    public Button getBoutonMeilleursScores() {return btnMeilleursScores;}

    /**
     * Getter pour le bouton quitter
     * @return {@code btnQuitter} Le bouton quitter
     */
    public Button getBoutonQuitter() {return btnQuitter;}

    /**
     * Getter pour le bouton niveaux
     * @return {@code btnNiveaux} Le bouton niveaux
     */
    public Button getBoutonNiveaux() {return btnNiveaux;}

    /**
     * Getter pour le bouton editeur
     * @return {@code btnEditeur} Le bouton editeur
     */
    public Button getBoutonEditeur() {return btnEditeur;}

}