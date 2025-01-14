package org.openjfx.model;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.paint.Color;
import javafx.util.Duration;

/**
* Classe qui représente la raquette
*/
public class Raquette {
    /** Largeur de la raquette */
    private int racketWidth ;
    /** Hauteur de la raquette */
    private int racketHeight ;
    /** Couleur de la raquette */
    private Color racketColor ;
    private double racketSpeed;
    private double racketSpeedMin;
    private double racketSpeedMax;

    
    /** Indique si la raquette est en dash */
    private boolean dashInUse ;
    /** Indique si le dash racharge */
    private boolean dashCooldown ;
    private boolean dashCooldownaux ;
    /** Indique le nombre de dash disponibles */
    private int racketDash ;
    
    /** 
     * Constructeur de Raquette.
     * Initialise les propriétés de la raquettes
    */
    public Raquette(){
        this.racketWidth = 50;
        this.racketHeight = 20;
        this.racketColor = Color.BLUE;
        this.racketSpeed = 5;
        this.racketSpeedMin = 1;
        this.racketSpeedMax = 5;
        this.dashInUse = false;
        this.dashCooldown = false;
        this.dashCooldownaux = false;
        this.racketDash = 3;
        
    }

    // ---------- GETTER ----------
    public int getRacketWidth(){ return racketWidth ;}
    public int getRacketHeight(){ return racketHeight ;}
    public Color getRacketColor(){ return racketColor ; }
    public double getRacketSpeed(){ return racketSpeed ;}
    public boolean getDashInUse(){return dashInUse ;}
    public boolean getDashCooldown(){return dashCooldown ;}
    public boolean getDashCooldownaux(){return dashCooldownaux ;}
    public int getRacketDash(){ return racketDash ;}

    // ---------- SETTER ----------
    public void setRacketColor(Color c){this.racketColor=c;} 
    public void setRacketSpeed(double i){this.racketSpeed=i;} 
    public void setDashInUse(boolean b){this.dashInUse=b;}
    public void setDashCooldown(boolean b){this.dashCooldown=b;} 
    public void setDashCooldownaux(boolean b){this.dashCooldownaux=b;} ;
    public void setRacketDash(int i){this.racketDash=i;}

    // ---------- MOUVEMENT GAUCHE/DROITE ----------
    /**
     * Déplace la raquette vers la gauche
     * @param racketXPos Position X actuelle de la raquette
     * @return La nouvelle position X de la raquette
     */
    public double moveLeft(double racketXPos){
        // Limite à gauche
        if (racketXPos-this.racketWidth/2 < 1) {
            return this.racketWidth/2 ;
        }
        // Déplacement fluide vers la gauche
        return racketXPos - this.racketSpeed ;
    }
    
    /**
     * Déplace la raquette vers la droite
     * @param racketXPos Position X actuelle de la raquette
     * @param width Largeur de la zone de jeu
     * @return La nouvelle position X de la raquette
     */
    public double moveRight(double racketXPos, int width){
        // Limite à droite
        if (racketXPos+this.racketWidth/2 > width - 1) {
            return width - this.racketWidth/2;
        }
        // Déplacement fluide vers la droite
        return racketXPos + this.racketSpeed ;
    }

    //-----------CHANGEMENT VITESSE-----------
    public void changeSpeedRaq(double nbr){
        this.racketSpeed += nbr ; 
        //vérifier que la vitesse soit dans l'intervalle limite
        this.racketSpeed = Math.max(racketSpeedMin, Math.min(racketSpeed, racketSpeedMax));
    } 

    // ---------- DASH ----------
    /**
     * Active le dash de la raquette s'il est disponible
     */
    public void dash(){
        if (racketDash>0) {
            if(!dashInUse && !dashCooldown) {
                dashInUse = true ;
                racketDash -= 1 ;
                racketSpeed +=3 ;
                racketColor = Color.GREEN ;
                Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(5), event -> {
                    racketSpeed -=3 ; // Rétablir la vitesse normale après 5 secondes
                    racketColor = Color.BLUE ;
                    dashInUse = false ;
                    dashCooldown = true ;
                    dashCooldownaux = true ;
                }));
                timeline.setCycleCount(1);  // On l'exécute une seule fois après 5 secondes
                timeline.play();
            }
        }
    }

    // ---------- COOLDOWN ----------
    /**
     * Gère le cooldown du dash.
     * Change la couleur de la raquette pendant le cooldown
     */
    public void cooldown(){
        if (dashCooldown&&dashCooldownaux) {
            dashCooldownaux = false ;
            racketColor = Color.RED ;
            Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(15), event -> {
                dashCooldown = false ;
                racketColor = Color.BLUE ;
            }));
            timeline.setCycleCount(1);  // On l'exécute une seule fois après 5 secondes
            timeline.play();
        }
    }

    // ---------- RESET DU DASH ET DU COOLDOWN ----------
    /**
     * Réinitialise les propriétés du dash et du cooldown
     */
    public void resetDashAndCD(){
        this.dashInUse = false;
        this.dashCooldown = false;
        this.dashCooldownaux = false;
        this.racketDash = 3;
        this.racketColor = Color.BLUE;
    }

    // ---------- RESET DE LA COULEUR ET DE LA VITESSE DE LA RAQUETTE ----------
    /**
     * Réinitialise la couleur et la vitessse de la raquette
     */
    public void resetColorAndSpeed(){
        this.racketColor = Color.BLUE;
        this.racketSpeed = 3;
    }
}
