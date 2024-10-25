package org.openjfx;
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

    public boolean getExist(){return this.exist;}
    public Color getColor(){return this.color ;}
    public double getBrickWidth(){return this.brickWidth;}
    public double getBrickHeight(){return this.brickHeight;}
    public int getResistance(){return this.resistance;}

    

    
}

