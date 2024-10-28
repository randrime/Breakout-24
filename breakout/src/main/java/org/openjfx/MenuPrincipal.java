package org.openjfx;


import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class MenuPrincipal {
    private VBox menuBox;
    private Button btnJouer;
    private Button btnOption;
    private Button btnMeilleursScores;
    private Button btnQuitter;
    private Button btnNiveaux ; 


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
        btnNiveaux = new Button("Niveaux"); 

        // Ajout des boutons dans la box du menu
        menuBox.getChildren().addAll(titleLabel, btnJouer, btnOption, btnMeilleursScores, btnNiveaux, btnQuitter);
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
    
    public Button getBoutonNiveaux(){
        return btnNiveaux ; 
    }

}
