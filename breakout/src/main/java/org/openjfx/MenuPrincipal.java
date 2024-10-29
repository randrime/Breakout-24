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


    public MenuPrincipal() {
        menuBox = new VBox(20);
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

        // Ajout des boutons dans la box du menu
        menuBox.getChildren().addAll(titleLabel, btnJouer, btnOption, btnMeilleursScores, btnQuitter);

        // Ajouter un background à la VBox
        Image backgroundImage = new Image("https://static.vecteezy.com/system/resources/previews/007/115/713/non_2x/the-old-vintage-black-brick-wall-background-with-lighting-decoration-and-dark-tone-style-for-background-design-concept-free-photo.jpg");
        BackgroundImage bgImage = new BackgroundImage(backgroundImage, null, null, null, 
        new BackgroundSize(100, 100, true, true, false, true)); // Le dernier paramètre active le cover de la VBox
        Background bgMenu = new Background(bgImage);
        menuBox.setBackground(bgMenu);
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

    public Button getMeilleursScores() {
        return btnMeilleursScores;
    }

    public Button getBoutonQuitter() {
        return btnQuitter;
    }
}
