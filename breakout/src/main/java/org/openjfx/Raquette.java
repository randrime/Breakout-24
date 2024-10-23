package main.java.org.openjfx;

// import javafx.animation.KeyFrame;
// import javafx.animation.Timeline;
// import javafx.scene.Scene;
// import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
// import javafx.util.Duration;

public class Raquette {
    
    private int racketWidth ;
    private int racketHeight ;
    private Color racketColor ;
    private int racketSpeed ;
    
    private boolean dashInUse ;
    private boolean dashCooldown ;
    private boolean dashCooldownaux ;
    private int racketDash ;
    

    public Raquette(){
        this.racketWidth = 50;
        this.racketHeight = 20;
        this.racketColor = Color.BLUE;
        this.racketSpeed = 3;
        this.dashInUse = false;
        this.dashCooldown = false;
        this.dashCooldownaux = false;
        this.racketDash = 3;
        
    }

    // ---------- GETTER ----------
    public int getRacketWidth(){ return racketWidth ;}
    public int getRacketHeight(){ return racketHeight ;}
    public Color getRacketColor(){ return racketColor ; }
    public int getRacketSpeed(){ return racketSpeed ;}
    public boolean getDashInUse(){return dashInUse ;}
    public boolean getDashCooldown(){return dashCooldown ;}
    public boolean getDashCooldownaux(){return dashCooldownaux ;}
    public int getRacketDash(){ return racketDash ;}

    // ---------- SETTER ----------
    public void setRacketColor(Color c){this.racketColor=c;} 
    public void setRacketSpeed(int i){this.racketSpeed=i;} 
    public void setDashInUse(boolean b){this.dashInUse=b;}
    public void setDashCooldown(boolean b){this.dashCooldown=b;} 
    public void setDashCooldownaux(boolean b){this.dashCooldownaux=b;} ;
    public void setRacketDash(int i){this.racketDash=i;}



    public double moveLeft(double racketXPos){
        // Limite à gauche
        if (racketXPos-this.racketWidth/2 < 0) {
            return this.racketWidth/2 ;
        }
        // Déplacement fluide vers la gauche
        return racketXPos - this.racketSpeed ;
    }
                     
    public double moveRight(double racketXPos, int width){
        // Limite à droite
        if (racketXPos+this.racketWidth/2 > width ) {
            return width - this.racketWidth/2;
        }
        // Déplacement fluide vers la droite
        return racketXPos + this.racketSpeed ;
    }




}
