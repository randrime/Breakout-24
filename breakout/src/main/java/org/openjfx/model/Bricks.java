package org.openjfx.model;
import javafx.scene.paint.Color;

public class Bricks {
    private boolean exist;
    private Color color;
    private final double brickWidth ;
    private final double brickHeight ;
    private int resistance;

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

    // ---------- SETTER ----------
    public void setExist(boolean b){ this.exist=b;}

    // ---------- COLLISION BALLE/BRIQUE ----------
    public void updateBrick(){
        // resistance de la brique
        if(this.color == Color.WHITE || this.resistance==0 ){ //si blanche elle va ce casser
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

