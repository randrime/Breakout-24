package org.openjfx.model;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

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
        this.scoreBox.setAlignment(Pos.CENTER);

        // Création du titre
        Label titleLabel = new Label("Meilleurs scores"); // Correction : "Meilleurs scores" au pluriel
        titleLabel.setStyle("-fx-font-size: 50;");
        titleLabel.getStyleClass().add("titre-menu");
        

        // -----------------------------TABLEAUX HIGHSCORES PAR NIVEAUX -------------------------------------------


        //Création d'un tableau 
        GridPane scoresGrid = new GridPane();
        scoresGrid.getStyleClass().add("score-grid");
        scoresGrid.setAlignment(Pos.CENTER);

         // En-têtes du tableau
         Label niveauHeader = new Label("Niveaux");
         Label scoreHeader = new Label("Scores");
         niveauHeader.getStyleClass().add("score-header");
         scoreHeader.getStyleClass().add("score-header");
         scoresGrid.addRow(0, niveauHeader, scoreHeader);

        // Récupération et affichage des meilleurs scores
        int[] highScores = score.getAllHighScores();
        for (int i = 0; i < highScores.length; i++) {
            Label niveauLabel = new Label("Niveau  " + (i + 1));
            Label scoreLabel = new Label(String.valueOf(highScores[i]));
            niveauLabel.getStyleClass().add("score-cell-level");
            scoreLabel.getStyleClass().add("score-cell");
            
            // Centrer le texte dans les labels
            niveauLabel.setAlignment(Pos.CENTER);
            scoreLabel.setAlignment(Pos.CENTER);
    
            // Faire en sorte que les labels prennent toute la largeur de leur cellule
            niveauLabel.setMaxWidth(Double.MAX_VALUE);
            scoreLabel.setMaxWidth(Double.MAX_VALUE);
    
            // Ajouter les labels au GridPane
            scoresGrid.addRow(i + 1, niveauLabel, scoreLabel);
            
            
        }
        
        //------------------------------------------------------------------------------------



        // ---------------------------------- MAX DES HIGHSCORES -----------------------------

        // Calcul du score maximum
        int maxScore = MaxHighScore(highScores);

        
        // Ajouter une ligne pour le score maximum
        Label maxScoreLabel = new Label("MEILLEUR");
        Label maxScoreValueLabel = new Label(String.valueOf(maxScore));
        maxScoreLabel.getStyleClass().add("score-cell-best");
        maxScoreValueLabel.getStyleClass().add("score-cell-best");

        // Centrer le texte dans les labels
        maxScoreLabel.setAlignment(Pos.CENTER);
        maxScoreValueLabel.setAlignment(Pos.CENTER);

        // Faire en sorte que les labels prennent toute la largeur de leur cellule
        maxScoreLabel.setMaxWidth(Double.MAX_VALUE);
        maxScoreValueLabel.setMaxWidth(Double.MAX_VALUE);

        // Ajouter une ligne vide pour la séparation
        scoresGrid.addRow(highScores.length + 1, new Label(""), new Label(""));
       
        // Ajouter la ligne du score maximum
        scoresGrid.addRow(highScores.length + 2, maxScoreLabel, maxScoreValueLabel);
        

        // ---------------------------------------------------------------------------------------




        // Création d'un ScrollPane pour permettre le défilement si nécessaire
        ScrollPane scrollPane = new ScrollPane(scoresGrid);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefViewportHeight(400);
        scrollPane.getStyleClass().add("score-scroll-pane");

        // Ajuster la taille et le style du titre
        titleLabel.setStyle("-fx-font-size: 60px; -fx-padding: 20px 0;");

        // Ajuster la taille du GridPane
        scoresGrid.setMaxWidth(600);
        scoresGrid.setHgap(20); // Espacement horizontal entre les colonnes
        scoresGrid.setVgap(10); // Espacement vertical entre les lignes

        // Ajuster la taille du ScrollPane
        scrollPane.setPrefViewportHeight(500);
        scrollPane.setMaxWidth(620);

        // Ajouter un padding au scoreBox
        this.scoreBox.setPadding(new javafx.geometry.Insets(20, 0, 20, 0));

        // Création du bouton de retour
        this.btnRetour = new Button("Retour au menu");
        btnRetour.getStyleClass().add("arcade-button");

        // Ajout de tous les éléments à la VBox principale
        this.scoreBox.getChildren().addAll(titleLabel, scrollPane, btnRetour);

        // Ajouter un background à la VBox       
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

    //Calcul du Highscore max 
    public int MaxHighScore(int[] scores) {
        if (scores == null || scores.length == 0) return 0;
        int max = scores[0];
        for (int score : scores) {
            if (score > max) max = score;
        }
        return max;
    }
    
}



