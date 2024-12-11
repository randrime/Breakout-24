package org.openjfx;
import javafx.scene.paint.Color;

public class Bricks {
    private boolean exist;
    private Color color;
    private final double brickWidth ;
    private final double brickHeight ;
    private int resistance;
    //private boolean isBonus;
    private boolean isBonusBall;
    private boolean isBonusVitesseTaille;

    public Bricks(Color color, int resistance){
        this.exist = true;
        this.color = color;
        this.brickWidth = 80 ;
        this.brickHeight = 20 ;
        this.resistance = resistance;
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

    // ---------- COLLISION BALLE/BRIQUE ----------
    public void updateBrick(Level lvl){
        this.resistance -= 1;  // Diminuer la résistance à chaque coup
    
        if (this.resistance <= 0) {
            if (this.isBonusBall) {
                lvl.addBallToStock();
            }
            if (this.isBonusVitesseTaille){
                lvl.addVitesseTaille();
            }
            this.exist = false;
        } else {
            // Changer la couleur en fonction de la résistance restante
            if (this.color == Color.VIOLET) {
                this.color = Color.BLUE;
            } else if (this.color == Color.BLUE) {
                this.color = Color.WHITE;
            }
        }
    }
    

    
}

