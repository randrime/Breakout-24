package org.openjfx.view;

import org.openjfx.model.Score;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/**
 * Classe responsable de l'affichage du score sur l'écran de jeu
 */
public class ScoreView {

    /**
     * Constructeur de ScoreView (vide)
     */
    public ScoreView() {}

    /**
     * Dessine le score actuel et le meilleur score sur l'écran de jeu
     * @param gc Le contexte graphique sur lequel dessiner
     * @param score L'objet Score contenant les informations de score à afficher
     * @param level Le niveau actuel du jeu
     * @param width La largeur de la zone de dessin
     * @param height La hauteur de la zone de dessin
     */
    public static void drawScore(GraphicsContext gc, Score score, int level, VBox infoColonne) {
        Label highscoreLabel = new Label("Max Score : "+score.getHighScore(level)) ;
        Label scoreLabel = new Label("Score : " + score.getCurrentScore()) ;
        highscoreLabel.setStyle("-fx-text-fill: #00FF00;");
        scoreLabel.setStyle("-fx-text-fill: #00FF00;");
        infoColonne.getChildren().addAll(highscoreLabel,scoreLabel);
    }
}