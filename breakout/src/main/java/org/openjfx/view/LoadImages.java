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
            return;
        } catch (Exception e) {
            path = path.substring(0, 26) + "1" + path.substring(27, path.length());
        }
        this.image = new Image(getClass().getResource(path).toExternalForm());
    }

    /**
     *Getter de LoadImages pour récupérer l'image chargée
     * @return {@code image} L'image chargée ou l'image par défaut si le chargement a échoué.
     */
    public Image getImage() {return image;}
}
