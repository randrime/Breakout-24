package org.openjfx;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.VBox;

public class MenuPrincipal {

    private VBox menuBox;
    private Button btnJouer;
    private Button btnOption;
    private Button btnMeilleursScores;
    private Button btnQuitter;
    private Button btnNiveaux;
    private Button btnEditeur; // pour pouvoir editer un niveau

    public MenuPrincipal() {
        menuBox = new VBox(40);
        menuBox.setPadding(new Insets(20));
        menuBox.setAlignment(Pos.CENTER);

        // Créer le titre
        Label titleLabel = new Label("Casse-brique");
        titleLabel.setStyle("-fx-font-size: 36;");

        // Créer les boutons du menu
        btnJouer = new Button("Jouer");
        btnOption = new Button("Options");
        btnMeilleursScores = new Button("Meilleurs scores");
        btnQuitter = new Button("Quitter");
        btnNiveaux = new Button("Niveaux");
        btnEditeur = new Button("Editeur");
        Image image;

        // Ajout des boutons dans la box du menu
        menuBox.getChildren().addAll(titleLabel, btnJouer, btnOption, btnMeilleursScores, btnNiveaux, btnEditeur, btnQuitter);

        // Ajouter un background à la VBox
        try {
            image = new Image(getClass().getResource("/org/openjfx/images/Menu_briques.png").toExternalForm());
        } catch (Exception e) {
            image = new Image("https://static.vecteezy.com/ti/vecteur-libre/p2/7233624-brique-noir-mur-texture-fond-brique-sombre-motif-bloc-pierre-structure-toile-de-fond-mur-brique-sombre-modele-realiste-abstrait-moderne-fond-d-ecran-conception-illustrationle-vectoriel.jpg");
        }
        BackgroundImage bgImage = new BackgroundImage(image, null, null, null,
                new BackgroundSize(100, 100, true, true, false, true)); // Le dernier paramètre active le cover de la VBox
        Background bgMenu = new Background(bgImage);
        menuBox.setBackground(bgMenu);

        // Modifications du label
        titleLabel.setStyle("-fx-font-size: 100;" + "-fx-padding: 50;");
        // titleLabel.setStyle("-fx-padding: 50;");
        titleLabel.getStyleClass().add("titre-menu");
        menuBox.setMargin(titleLabel, new Insets(-100, 0, 0, 0)); // Réhausse le titre

        // Modifications des boutons
        btnJouer.getStyleClass().add("arcade-button");
        btnOption.getStyleClass().add("arcade-button");
        btnMeilleursScores.getStyleClass().add("arcade-button");
        btnQuitter.getStyleClass().add("arcade-button");
        btnNiveaux.getStyleClass().add("arcade-button");
        btnEditeur.getStyleClass().add("arcade-button");
    }

    public VBox getMenuBox() {
        return menuBox;
    }

    public Button getBoutonJouer() {
        return btnJouer;
    }

    public Button getBoutonOptions() {
        return btnOption;
    }

    public Button getBoutonMeilleursScores() {
        return btnMeilleursScores;
    }

    public Button getBoutonQuitter() {
        return btnQuitter;
    }

    public Button getBoutonNiveaux() {
        return btnNiveaux;
    }

    public Button getBoutonEditeur() {
        return btnEditeur;
    }
}
