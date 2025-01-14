package org.openjfx.view;

import javafx.scene.image.Image;

/**
 * Classe abstraite pour charger des images.
 * Cette classe fournit une base pour le chargement d'images
 */
public abstract class LoadImages {
     /** L'image chargée. */
    private Image image;
    
    /**
     * Constructeur pour charger une image à partir d'un chemin donné.
     * Si le chargement échoue, une image par défaut est chargée.
     *
     * @param path Le chemin de l'image à charger
     */
    public LoadImages(String path) {
        try {
            this.image = new Image(getClass().getResource(path).toExternalForm());
        } catch (Exception e) {
            System.err.println("Error loading image: " + path);
            this.image = null;
        }
    }

    /**
     *Getter de LoadImages pour récupérer l'image chargée
     * @return L'image chargée ou l'image par défaut si le chargement a échoué.
     */
    public Image getImage() {
        return image;
    }
}
