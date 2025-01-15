package org.openjfx.view;

import org.openjfx.model.Score;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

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
    public static void drawScore(GraphicsContext gc, Score score, int level, double width, double height) {
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(25));
        gc.fillText("Score : " + score.getCurrentScore(), width / 2, height / 2);
        gc.fillText("Max Score : " + score.getHighScore(level), 100, 50);
    }
}