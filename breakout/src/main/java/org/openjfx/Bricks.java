package org.openjfx;
import javafx.scene.paint.Color;

public class Bricks {
    private boolean exist;
    private Color color;
    private final double brickWidth ;
    private final double brickHeight ;
    private int resistance;
    private boolean isBonus;

    public Bricks(Color color, int resistance){
        this.exist = true;
        this.color = color;
        this.brickWidth = 80 ;
        this.brickHeight = 20 ;
        this.resistance = resistance;
        this.isBonus = false;
    }

    // ---------- GETTER ----------
    public boolean getExist(){return this.exist;}
    public Color getColor(){return this.color ;}
    public double getBrickWidth(){return this.brickWidth;}
    public double getBrickHeight(){return this.brickHeight;}
    public int getResistance(){return this.resistance;}
    public boolean getBonus(){return this.isBonus;}

    // ---------- SETTER ----------
    public void setExist(boolean b){ this.exist=b;}
    public void setBonus(){this.isBonus = true;}

    // ---------- COLLISION BALLE/BRIQUE ----------
    public void updateBrick(){
        // resistance de la brique
        if(this.isBonus && this.resistance == 0){
            //en attente de faire les briques qui donne des balles
        }
        /*else*/ if(this.color == Color.WHITE || this.resistance==0 ){ //si blanche elle va ce casser ou resistance 0 pour la brick bonus
            this.exist = false; 
        }else{  
            // diminuer la resistance de la bricks
            this.resistance-=1; 
            if(this.color == Color.VIOLET){
                this.color = Color.BLUE;
            }else if(this.color == Color.BLUE){
                this.color = Color.WHITE;
            }
        }
    }

    
}

