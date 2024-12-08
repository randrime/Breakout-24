package org.openjfx.view;

import org.openjfx.model.Bricks;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

/**
 * Classe qui gère l'affichage des briques dans le jeu.
 * Elle étend la classe LoadImages pour charger les images des briques
 */
public class BricksView extends LoadImages{
    /** Tableau contenant les images des différents types de briques. */
    private static Image[] brickImages;

    /**
     * Constructeur de BricksView
     * @param brickType Le type de brique à charger
     * @param world Le monde actuel du jeu
     */
    public BricksView(String brickType, int world) {
        super("/org/openjfx/images/world_" + world + "/brick_" + brickType + ".png");
    }

   /**
     * Charge les images de briques en fonction du monde
     * @param world Le monde actuel
     */
    public static void loadBricksImages(int world) {
        brickImages = new Image[3];
        String[] brickTypes = {"low", "mid", "high"};
    
        for (int i = 0; i < brickTypes.length; i++) {
            try {
                brickImages[i] = new BricksView(brickTypes[i], world).getImage();
            } catch (Exception e) {
                System.out.println("Erreur lors du chargement de l'image " + brickTypes[i] + " : " + e.getMessage());
                e.printStackTrace();
                // Utiliser une image par défaut si le chargement échoue
                brickImages[i] = new BricksView(brickTypes[i], 1).getImage();
            }
        }
    }

    /**
     * Dessine le tableau de briques sur le contexte graphique
     * @param gc Le contexte graphique sur lequel dessiner
     * @param bricks Le tableau 2D de briques à dessiner
     * @param rows Le nombre de lignes de briques
     * @param cols Le nombre de colonnes de briques
     * @param currentLevel Le niveau actuel du jeu
     */
    public static void drawBricks(GraphicsContext gc, Bricks[][] bricks, int rows, int cols, int currentLevel) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (bricks[i][j].getExist()) {
                    double brickX = j * (bricks[i][j].getBrickWidth() + 5);
                    double brickY = i * (bricks[i][j].getBrickHeight() + 5);
                    Color brickColor = bricks[i][j].getColor();
                    Image brickImage = null;

                    // Déterminer l'image de la brique en fonction du niveau et de la couleur
                    if (currentLevel <= 10) {
                        // pour le monde 1
                        if (brickColor == Color.WHITE) {
                            brickImage = brickImages[0];
                        } else if (brickColor == Color.BLUE) {
                            brickImage = brickImages[1];
                        } else if (brickColor == Color.VIOLET) {
                            brickImage = brickImages[2];
                        }
                    }

                    // Afficher l'image de la brique ou la couleur
                    if (brickImage != null) {
                        gc.drawImage(brickImage, brickX, brickY, bricks[i][j].getBrickWidth(), bricks[i][j].getBrickHeight());
                    } else {
                        gc.setFill(brickColor);
                        gc.fillRect(brickX, brickY, bricks[i][j].getBrickWidth(), bricks[i][j].getBrickHeight());
                    }
                }
            }
        }
    }


    /**
     * Getter de BricksView qui récupère les images de briques chargées
     * @return Tableau des images de briques
     */
    public static Image[] getBrickImages() {
        return brickImages;
    }
}
