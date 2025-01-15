package org.openjfx.view;

import org.openjfx.model.Racket;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

/**
 * Classe qui gère l'affichage de la raquette dans le jeu.
 * Elle étend la classe LoadImages pour charger les images de la raquette.
 */
public class RacketView extends LoadImages{
    /** Tableau contenant les images des différents états (normal, dash, cooldown) de la raquette */
    private static Image[] racketImages;

    /**
     * Constructeur de RacketView
     * @param racketType L'état de la raquette à charger
     * @param world Le monde actuel du jeu
     */
    public RacketView(String racketType, int world) {
        super("/org/openjfx/images/world_" + world + "/racket_" + racketType + ".png");
    }

   /**
     * Charge les images de la raquette en fonction du monde
     * @param world Le monde actuel
     */
    public static void loadRacketImages(int world) {
        racketImages = new Image[3];
        String[] racketTypes = {"basic", "dash", "cooldown"};

        for (int i = 0; i < racketTypes.length; i++) {
            try {
                racketImages[i] = new RacketView(racketTypes[i], world).getImage();
            } catch (Exception e) {
                System.out.println("Erreur lors du chargement des images de la raquette : " + e.getMessage());
                racketImages[i] = new RacketView(racketTypes[i], 1).getImage();
            }
        }
    }

    /**
     * Dessine la raquette sur le contexte graphique donné
     * @param gc Le contexte graphique sur lequel dessiner
     * @param racket L'objet raquette à dessiner
     * @param racketXPos La position X de la raquette
     * @param width La largeur de l'écran
     */
    public static void drawRacket(GraphicsContext gc, Racket racket, double racketXPos, int width) {
        Image racketImage = null;
        if (racket.getDashInUse()) racketImage = racketImages[1];
        else if (racket.getDashCooldown()) racketImage = racketImages[2];
        else racketImage = racketImages[0];
    
        double racketYPos = gc.getCanvas().getHeight() - racket.getRacketHeight() - 30;
    
        if (racketImage != null) gc.drawImage(racketImage, racketXPos - racket.getRacketWidth() / 2, racketYPos, racket.getRacketWidth(), racket.getRacketHeight());
        else gc.fillRect(racketXPos - racket.getRacketWidth() / 2, racketYPos, racket.getRacketWidth(), racket.getRacketHeight());
        gc.setFill(Color.WHITE);
        gc.fillText("Dash : " + racket.getRacketDash(), width / 2, gc.getCanvas().getHeight() - 360);
    }

    /**
     * Getter pour les images de raquettes chargées
     * @return {@code racketImages} Les images de la raquette
     */
    public static Image[] getRacketImages() {
        return racketImages;
    }
}
