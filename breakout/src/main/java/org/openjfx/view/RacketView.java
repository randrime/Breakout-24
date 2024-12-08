package org.openjfx.view;

import org.openjfx.model.Raquette;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

/**
 * Classe qui gèrel'affichage de la raquette dans le jeu.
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
                // Utiliser une image par défaut si le chargement échoue
                racketImages[i] = new RacketView(racketTypes[i], 1).getImage();
            }
        }
    }

    /**
     * Dessine la raquette sur le contexte graphique donné
     * @param gc Le contexte graphique sur lequel dessiner
     * @param raquette L'objet raquette à dessiner
     * @param width La largeur de la raquette
     * @param height La hauteur de la raquette
     */
    public static void drawRacket(GraphicsContext gc, Raquette raquette, double width, double height) {
        Color racketColor = raquette.getRacketColor();
        Image racketImage = null;
        
        // Déterminer l'image de la raquette en fonction de son état
        if (raquette.getDashInUse()) {
            racketImage = racketImages[1]; // Image pour le dash
        } else if (raquette.getDashCooldown()) {
            racketImage = racketImages[2]; // Image pour le cooldown
        } else {
            racketImage = racketImages[0]; // Image de base
        }

        double racketXPos = width / 2; // Vous devrez ajuster ceci selon votre logique de positionnement
        double racketYPos = height - raquette.getRacketHeight() - 10; // 10 pixels du bas de l'écran

        if (racketImage != null) {
            gc.drawImage(racketImage, 
                         racketXPos - raquette.getRacketWidth() / 2, 
                         racketYPos,
                         raquette.getRacketWidth(), 
                         raquette.getRacketHeight());
        } else {
            // Si l'image n'est pas trouvée, on affiche juste la couleur
            gc.setFill(racketColor);
            gc.fillRect(racketXPos - raquette.getRacketWidth() / 2, 
                        racketYPos,
                        raquette.getRacketWidth(), 
                        raquette.getRacketHeight());
        }

        // Afficher le texte dash
        gc.setFill(Color.WHITE);
        gc.fillText("Dash : " + raquette.getRacketDash(), width / 2, height - 30);
    }

    /**
     * Getter de RacketView qui récupère les images de raquettes chargées
     * @return Images de la raquette
     */
    public static Image[] getRacketImages() {
        return racketImages;
    }
}
