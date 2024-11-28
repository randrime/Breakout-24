package org.openjfx;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class MenuScore {
    // Attributs de la classe
    private VBox scoreBox;
    private Button btnRetour;
    private Score score;

    // Getters
    public VBox getScoreBox() { return this.scoreBox; }
    public Button getBtnRetour() { return this.btnRetour; } // Correction : getBtnRetour au lieu de getbtnRetour
    public Score getScore() { return this.score; }

    // Constructeur
    public MenuScore(Score score) {
        this.score = score;
        
        // Création de la VBox principale
        this.scoreBox = new VBox(20);
        this.scoreBox.setPadding(new Insets(20));
        this.scoreBox.setAlignment(Pos.CENTER);

        // Création du titre
        Label titleLabel = new Label("Meilleurs scores"); // Correction : "Meilleurs scores" au pluriel
        titleLabel.setFont(Font.font(50));
        titleLabel.getStyleClass().add("titre-menu");

        // Création de la VBox pour les scores
        VBox scoresVBox = new VBox(10);
        scoresVBox.setAlignment(Pos.CENTER);

        // Récupération et affichage des meilleurs scores
        int[] highScores = score.getAllHighScores();
        for (int i = 0; i < highScores.length; i++) {
            Label scoreLabel = new Label("Niveau " + (i + 1) + ": " + highScores[i]);
            scoreLabel.setFont(Font.font(20));
            scoresVBox.getChildren().add(scoreLabel);
        }

        // Création d'un ScrollPane pour permettre le défilement si nécessaire
        ScrollPane scrollPane = new ScrollPane(scoresVBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefViewportHeight(400);

        // Création du bouton de retour
        this.btnRetour = new Button("Retour au menu");
        btnRetour.getStyleClass().add("arcade-button");

        // Ajout de tous les éléments à la VBox principale
        this.scoreBox.getChildren().addAll(titleLabel, scrollPane, btnRetour);
    }
}