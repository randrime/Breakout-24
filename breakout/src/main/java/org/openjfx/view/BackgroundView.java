package org.openjfx.view;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * Classe qui gère l'affichage de l'image de fond dans le jeu.
 * Elle étend la classe LoadImages pour charger l'image de fond.
 */
public class BackgroundView extends LoadImages{
    /** La largeur de l'écran de jeu. */
    private final int width;
    /** La hauteur de l'écran de jeu. */
    private final int height;

    /**
     * Constructeur de BackgroundView.
     * 
     * @param bg Le numéro de l'image de fond à charger
     * @param world Le monde actuel du jeu
     * @param width La largeur de l'écran de jeu
     * @param height La hauteur de l'écran de jeu
     */
    public BackgroundView(String bg, int world, int width, int height) {
        super("/org/openjfx/images/world_" + world + "/background_world_" + bg + ".png");
        this.width = width;
        this.height = height;
    }

    /**
     * Dessine le fond sur le contexte graphique donné.
     * Si une image de fond est chargée, elle est dessinée.
     * Sinon, un fond noir est dessiné.
     *
     * @param gc Le contexte graphique sur lequel dessiner le fond
     */
    public void drawBackground(GraphicsContext gc) {
        if (getImage() != null) {
            gc.drawImage(getImage(), 0, 0, width, height); // adapte l'image à la taille de la fenêtre
        } else {
            gc.setFill(Color.BLACK);
            gc.fillRect(0, 0, width, height);
        }
    }
}