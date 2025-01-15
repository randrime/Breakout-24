package org.openjfx.model;
import javafx.scene.paint.Color;

public class Bricks {
    private boolean exist;
    private Color color;
    private final double brickWidth ;
    private final double brickHeight ;
    private int resistance;
    private boolean isBonusBall;
    private boolean isBonusVitesseTaille;

    public Bricks(Color color, int resistance){
        this.exist = true;
        this.color = color;
        this.brickWidth = 80 ;
        this.brickHeight = 20 ;
        this.resistance = resistance;
        this.isBonusBall = false;
        this.isBonusVitesseTaille = false;
    }

    // ---------- GETTER ----------
    public boolean getExist(){return this.exist;}
    public Color getColor(){return this.color ;}
    public double getBrickWidth(){return this.brickWidth;}
    public double getBrickHeight(){return this.brickHeight;}
    public int getResistance(){return this.resistance;}
    public boolean getBonusBall(){return this.isBonusBall;}
    public boolean getBonusVitesseTaille(){return this.isBonusVitesseTaille;}

    // ---------- SETTER ----------
    public void setExist(boolean b){ this.exist=b;}
    public void setBonusBall(boolean b){ this.isBonusBall=b;}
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