package org.openjfx.model;

/**
 * Classe qui représente les briques du jeu
 */
public class Bricks {

    /** L'existance de la brique */
    private boolean exist = true;
    /** La longueur de la brique */
    private final double brickWidth;
    /** La hauteur de la brique */
    private final double brickHeight;
    /** La résistance de la brique */
    private int resistance;
    /** Indique si la brique est un bonus de balle */
    private boolean isBonusBall = false;
    /** Indique si la brique est un bonus de vitesse et de taille */
    private boolean isBonusVitesseTaille = false;

    /**
     * Constructeur de la classe Bricks
     * @param resistance La résistance de la brique
     */
    public Bricks(int resistance){
        this.exist = true;
        this.brickWidth = 80 ;
        this.brickHeight = 20 ;
        this.resistance = resistance;
        this.isBonusBall = false;
        this.isBonusVitesseTaille = false;
    }

    /**
     * Met à jour la brique en fonction de la collision avec la balle et de ses attributs
     * @param lvl Le niveau actuel
     */
    public void updateBrick(Level lvl){
        this.resistance -= 1;
        if (this.resistance < 0) {
            if (this.isBonusBall) {lvl.addBallToStock();}
            if (this.isBonusVitesseTaille){lvl.addVitesseTaille();}
            this.exist = false;
        }
    }

    // GETTERS

    /**
     * Retourne si la brique existe
     * @return {@code exist} {@code true} si la brique existe, {@code false} sinon
     */
    public boolean getExist(){return this.exist;}

    /**
     * Retourne la largeur de la brique
     * @return {@code brickWidth} La largeur de la brique
     */
    public double getBrickWidth(){return this.brickWidth;}

    /**
     * Retourne la hauteur de la brique
     * @return {@code brickHeight} La hauteur de la brique
     */
    public double getBrickHeight(){return this.brickHeight;}
    
    /**
     * Retourne la résistance de la brique
     * @return {@code resistance} La résistance de la brique
     */
    public int getResistance(){return this.resistance;}

    /**
     * Retourne si la brique est un bonus de balle
     * @return {@code isBonusBall} {@code true} si la brique est un bonus de balle, {@code false} sinon
     */
    public boolean getBonusBall(){return this.isBonusBall;}

    /**
     * Retourne si la brique est un bonus de vitesse et de taille
     * @return {@code isBonusVitesseTaille} {@code true} si la brique est un bonus de vitesse et de taille, {@code false} sinon
     */
    public boolean getBonusVitesseTaille(){return this.isBonusVitesseTaille;}

    // SETTERS

    /**
     * Change l'existance de la brique
     * @param b La nouvelle existance de la brique
     */
    public void setExist(boolean b){ this.exist=b;}

    /**
     * Change la brique en bonus de balle ou non
     * @param b La nouvelle valeur de la brique
     */
    public void setBonusBall(boolean b){ this.isBonusBall=b;}

    /**
     * Change la brique en bonus de vitesse et de taille ou non
     * @param b La nouvelle valeur de la brique
     */
    public void setBonusVitesseTaille(boolean b){ this.isBonusVitesseTaille=b;}
    public void setColor(Color color) {this.color = color;}

    // ---------- COLLISION BALLE/BRIQUE ----------
    public void updateBrick(Level lvl){
        this.resistance -= 1;  // Diminuer la résistance à chaque coup
    
        if (this.resistance <= 0) {
            if (this.isBonusBall) {
                lvl.addBallToStock(); // si une brick a une resistance 0 et est une brick bonus ball on ajoute une balle dans le stock
            }
            if (this.isBonusVitesseTaille){
                lvl.addVitesseTaille(); //si une brick a une resistance 0 et est une brick bonus vitesse taille on augmente la vitesse et la taille de la balle
            }
            this.exist = false; // la brick n'existe plus
        } else {
            // Changer la couleur en fonction de la résistance restante
            if (this.color == Color.VIOLET) {
                this.color = Color.BLUE; // devient de resistance 2
            } else if (this.color == Color.BLUE) {
                this.color = Color.WHITE; // devient de resistance 1
            }
        }
    }  

}