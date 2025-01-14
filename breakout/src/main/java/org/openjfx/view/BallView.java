package org.openjfx.view;

import org.openjfx.model.Level;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

/**
 * Classe qui gère l'affichage de la balle dans le jeu.
 * Elle étend la classe LoadImages pour charger les images de la balle.
 */
public class BallView extends LoadImages{
    /**
     * Constructeur de BallView
     * @param ball L'image de la balle à charger
     * @param world Le monde actuel du jeu
     */
    public BallView(String ball, int world) {
        super("/org/openjfx/images/world_" + world + "/ball_world_" + ball + ".png");
    }

    /**
     * Dessine la balle sur le contexte graphique donné
     * @param gc Le contexte graphique sur lequel dessiner
     * @param ballXPos La position X de la balle
     * @param ballYPos La position Y de la balle
     * @param l Le niveau actuel
     */
    public void drawBall(GraphicsContext gc, double ballXPos, double ballYPos, Level l) {
            Image ballImage = getImage();
            if (ballImage != null) {
                gc.drawImage(ballImage, ballXPos, ballYPos, l.getBall().getBallSize(), l.getBall().getBallSize());
            } else {
                gc.setFill(l.getBall().getBallColor());
                gc.fillOval(ballXPos, ballYPos, l.getBall().getBallSize(), l.getBall().getBallSize());
            }
    }
}