package org.openjfx.view;

import org.openjfx.controller.BackgroundMusic;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.VBox;

public class MenuOptions {
    private VBox menuBox;
    private Button btnRetour;
    private Slider backgroundMusicVolumeSlider;
    private Slider soundEffectsVolumeSlider;

    public MenuOptions(BackgroundMusic bgMusic) {
        // VBox
        menuBox = new VBox(40);
        menuBox.setPadding(new Insets(20));
        menuBox.setAlignment(Pos.CENTER);

        // Créer le titre
        Label titleLabel = new Label("Options");
        titleLabel.setStyle("-fx-font-size: 36;");

        // Créer le bouton retour
        btnRetour = new Button("Retour");

        // Créer les sliders
        backgroundMusicVolumeSlider = new Slider(0, 1, bgMusic.getBackgroundMusicVolume());
        soundEffectsVolumeSlider = new Slider(0, 1, bgMusic.getSoundEffectVolume());

        // Modifier le volume de la musique de fond
        backgroundMusicVolumeSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            bgMusic.setBackgroundMusicVolume(newValue.doubleValue());
        });

        // Modifier le volume des effets sonores
        soundEffectsVolumeSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            bgMusic.setSoundEffectVolume(newValue.doubleValue());
        });

        // Créer les labels pour les sliders
        Label bgVolumeLabel = new Label("Volume musique de fond");
        Label seVolumeLabel = new Label("Volume des effets sonores");

        // Configurer les sliders
        backgroundMusicVolumeSlider.setShowTickLabels(true);
        backgroundMusicVolumeSlider.setShowTickMarks(true);
        soundEffectsVolumeSlider.setShowTickLabels(true);
        soundEffectsVolumeSlider.setShowTickMarks(true);

        // Ajouter les éléments à la Vbox
        menuBox.getChildren().addAll(
            titleLabel, bgVolumeLabel, backgroundMusicVolumeSlider, 
            seVolumeLabel, soundEffectsVolumeSlider, btnRetour
        );


        // ---------- STYLE  ----------

        // Ajouter un background à la VBox
        Image image;
        try {
            image = new Image(getClass().getResource("/org/openjfx/images/Menu_briques.png").toExternalForm());
        } catch (Exception e) {
            image = new Image("https://static.vecteezy.com/ti/vecteur-libre/p2/7233624-brique-noir-mur-texture-fond-brique-sombre-motif-bloc-pierre-structure-toile-de-fond-mur-brique-sombre-modele-realiste-abstrait-moderne-fond-d-ecran-conception-illustrationle-vectoriel.jpg");
        }
        BackgroundImage bgImage = new BackgroundImage(image, null, null, null,
                new BackgroundSize(100, 100, true, true, false, true)); // Le dernier paramètre active le cover de la VBox
        Background bgMenu = new Background(bgImage);
        menuBox.setBackground(bgMenu);

        // Modifications des label
        titleLabel.setStyle("-fx-font-size: 80;");
        titleLabel.getStyleClass().add("titre-menu");
        //menuBox.setMargin(titleLabel, new Insets(-200, 0, 0, 0)); // Réhausse le titre
        bgVolumeLabel.setStyle("-fx-font-size: 25;");
        bgVolumeLabel.getStyleClass().add("titre-menu");
        seVolumeLabel.setStyle("-fx-font-size: 25;");
        seVolumeLabel.getStyleClass().add("titre-menu");

        // Modifications du bouton
        btnRetour.getStyleClass().add("arcade-button");

        // Sliders
        backgroundMusicVolumeSlider.getStyleClass().add("slider");
        soundEffectsVolumeSlider.getStyleClass().add("slider");
    }

    // getters
    public VBox getMenuBox() {
        return menuBox;
    }

    public Button getBtnRetour() {
        return btnRetour;
    }
}