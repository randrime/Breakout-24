package org.openjfx.view;

import org.openjfx.model.Score;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.*;

/**
 * Classe responsable de l'affichage du menu des scores
 */
public class MenuScore {
    /** Canvas de dessin */
    private VBox scoreBox;
    /** Bouton de retour */
    private Button btnRetour;
    /** Score */
    private Score score;

    /**
     * Constructeur de la classe
     * Créé un menu de scores visuel
     * @param score Score
     */
    public MenuScore(Score score) {
        this.score = score;
        this.scoreBox = new VBox(20);
        this.scoreBox.setAlignment(Pos.CENTER);
        Label titleLabel = new Label("Meilleurs scores");
        titleLabel.setStyle("-fx-font-size: 50;");
        titleLabel.getStyleClass().add("titre-menu");
        GridPane scoresGrid = new GridPane();
        scoresGrid.getStyleClass().add("score-grid");
        scoresGrid.setAlignment(Pos.CENTER);
        Label niveauHeader = new Label("Niveaux");
        Label scoreHeader = new Label("Scores");
        niveauHeader.getStyleClass().add("score-header");
        scoreHeader.getStyleClass().add("score-header");
        scoresGrid.addRow(0, niveauHeader, scoreHeader);
        int[] highScores = score.getAllHighScores();
        for (int i = 0; i < highScores.length; i++) {
            Label niveauLabel = new Label("Niveau  " + (i + 1));
            Label scoreLabel = new Label(String.valueOf(highScores[i]));
            niveauLabel.getStyleClass().add("score-cell-level");
            scoreLabel.getStyleClass().add("score-cell");
            niveauLabel.setAlignment(Pos.CENTER);
            scoreLabel.setAlignment(Pos.CENTER);
            niveauLabel.setMaxWidth(Double.MAX_VALUE);
            scoreLabel.setMaxWidth(Double.MAX_VALUE);
            scoresGrid.addRow(i + 1, niveauLabel, scoreLabel);
        }

        int maxScore = MaxHighScore(highScores);
        Label maxScoreLabel = new Label("MEILLEUR");
        Label maxScoreValueLabel = new Label(String.valueOf(maxScore));
        maxScoreLabel.getStyleClass().add("score-cell-best");
        maxScoreValueLabel.getStyleClass().add("score-cell-best");
        maxScoreLabel.setAlignment(Pos.CENTER);
        maxScoreValueLabel.setAlignment(Pos.CENTER);
        maxScoreLabel.setMaxWidth(Double.MAX_VALUE);
        maxScoreValueLabel.setMaxWidth(Double.MAX_VALUE);
        scoresGrid.addRow(highScores.length + 1, new Label(""), new Label(""));
        scoresGrid.addRow(highScores.length + 2, maxScoreLabel, maxScoreValueLabel);
        ScrollPane scrollPane = new ScrollPane(scoresGrid);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefViewportHeight(400);
        scrollPane.getStyleClass().add("score-scroll-pane");
        titleLabel.setStyle("-fx-font-size: 60px; -fx-padding: 20px 0;");
        scoresGrid.setMaxWidth(600);
        scoresGrid.setHgap(20);
        scoresGrid.setVgap(10);
        scrollPane.setPrefViewportHeight(500);
        scrollPane.setMaxWidth(620);
        this.scoreBox.setPadding(new javafx.geometry.Insets(20, 0, 20, 0));
        this.btnRetour = new Button("Retour au menu");
        btnRetour.getStyleClass().add("arcade-button");
        this.scoreBox.getChildren().addAll(titleLabel, scrollPane, btnRetour);     
        Image backgroundImage;
        try {
           backgroundImage = new Image("https://static.vecteezy.com/ti/vecteur-libre/p2/7233624-brique-noir-mur-texture-fond-brique-sombre-motif-bloc-pierre-structure-toile-de-fond-mur-brique-sombre-modele-realiste-abstrait-moderne-fond-d-ecran-conception-illustrationle-vectoriel.jpg", true);
           BackgroundImage bgImage = new BackgroundImage(backgroundImage, null, null, null,
           new BackgroundSize(100, 100, true, true, false, true));
           scoreBox.setBackground(new Background(bgImage));
        } catch (Exception e) {
           System.out.println("Image d'arrière-plan introuvable : " + e.getMessage());
           e.printStackTrace();
        }
    } 

    /**
     * Méthode pour trouver le meilleur score
     * @param scores Tableau de scores
     * @return Meilleur score
     */
    public int MaxHighScore(int[] scores) {
        if (scores == null || scores.length == 0) return 0;
        int max = scores[0];
        for (int score : scores) {
            if (score > max) max = score;
        }
        return max;
    }
       

    // GETTERS

    /** Getter pour le canvas de dessin
     * @return {@code} Le canvas de dessin
     */
    public VBox getScoreBox() { return this.scoreBox; }
    
    /** Getter le bouton de retour
     * @return {@code btnRetour} Le bouton de retour
     */
    public Button getBtnRetour() { return this.btnRetour; }
    
    /** Getter pour le score
     * @return {@code score} Le score
     */
    public Score getScore() { return this.score; }
}



