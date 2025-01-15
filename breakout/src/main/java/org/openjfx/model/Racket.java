package org.openjfx.model;

import javafx.animation.*;
import javafx.util.Duration;

/**
* Classe qui représente la raquette
*/
public class Racket {
    /** Largeur de la raquette */
    private int racketWidth ;
    /** Hauteur de la raquette */
    private int racketHeight ;
    /** Vitesse de la raquette */
    private double racketSpeed;
    /* Vitesse minimale */
    private final double RACKETSPEEDMIN = 1;
    /* Vitesse maximale */
    private final double RACKETSPEEDMAX = 5;
    
    /** Indique si la raquette est en dash */
    private boolean dashInUse ;
    /** Indique si le dash recharge */
    private boolean dashCooldown ;
    /** Indique si le dash recharge */
    private boolean dashCooldownaux ;
    /** Indique le nombre de dash disponibles */
    private int racketDash ;
    
    /** 
     * Constructeur de Raquette.
     * Initialise les propriétés de la raquettes
    */
    public Racket(){
        this.racketWidth = 50;
        this.racketHeight = 20;
        this.racketSpeed = 5;
        this.dashInUse = false;
        this.dashCooldown = false;
        this.dashCooldownaux = false;
        this.racketDash = 3;
    }

    /**
     * Déplace la raquette vers la gauche
     * @param racketXPos Position X actuelle de la raquette
     * @return La nouvelle position X de la raquette
     */
    public double moveLeft(double racketXPos){
        if (racketXPos-this.racketWidth/2 < 1) return this.racketWidth/2;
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

    /**
     * Change la vitesse de la raquette en fonction de la valeur passée en paramètre et en respectant les limites
     * @param nbr La valeur à ajouter à la vitesse de la raquette
     */
    public void changeSpeedRaq(double nbr){
        this.racketSpeed += nbr ; 
        this.racketSpeed = Math.max(RACKETSPEEDMIN, Math.min(racketSpeed, RACKETSPEEDMAX));
    } 

    /**
     * Active le dash de la raquette s'il est disponible
     */
    public void dash(){
        if (racketDash>0) {
            if(!dashInUse && !dashCooldown) {
                dashInUse = true ;
                racketDash -= 1 ;
                racketSpeed +=3 ;
                Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(5), event -> {
                    racketSpeed -=3 ; // Rétablir la vitesse normale après 5 secondes
                    dashInUse = false ;
                    dashCooldown = true ;
                    dashCooldownaux = true ;
                }));
                timeline.setCycleCount(1);  // On l'exécute une seule fois après 5 secondes
                timeline.play();
            }
        }
    }

    /**
     * Gère le cooldown du dash.
     */
    public void cooldown(){
        if (dashCooldown&&dashCooldownaux) {
            dashCooldownaux = false;
            Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(15), event -> {
                dashCooldown = false;
            }));
            timeline.setCycleCount(1);  // On l'exécute une seule fois après 5 secondes
            timeline.play();
        }
    }

    /**
     * Réinitialise les propriétés du dash et du cooldown
     */
    public void resetDashAndCD(){
        this.dashInUse = false;
        this.dashCooldown = false;
        this.dashCooldownaux = false;
        this.racketDash = 3;
    }

    /**
     * Réinitialise la couleur et la vitessse de la raquette
     */
    public void resetSpeed(){this.racketSpeed = 3;}

    // GETTERS

    /**
     * Retourne la largeur de la raquette
     * @return {@code racketWidth} La largeur de la raquette
     */
    public int getRacketWidth(){ return racketWidth ;}

    /**
     * Retourne la hauteur de la raquette
     * @return {@code racketHeight} La hauteur de la raquette
     */
    public int getRacketHeight(){ return racketHeight ;}

    /**
     * Retourne la vitesse de la raquette
     * @return {@code racketSpeed} La vitesse de la raquette
     */
    public double getRacketSpeed(){ return racketSpeed ;}

    /**
     * Retourne si le dash est en cours
     * @return {@code dashInUse} {@code true} si le dash est en cours, {@code false} sinon
     */
    public boolean getDashInUse(){return dashInUse ;}

    /**
     * Retourne si le cooldown du dash est en cours
     * @return {@code dashCooldown} {@code true} si le cooldown du dash est en cours, {@code false} sinon
     */
    public boolean getDashCooldown(){return dashCooldown ;}

    /**
     * Retourne si le cooldown du dash est en cours
     * @return {@code dashCooldownaux} {@code true} si le cooldown du dash est en cours, {@code false} sinon
     */
    public boolean getDashCooldownaux(){return dashCooldownaux ;}

    /**
     * Retourne le nombre de dash disponibles
     * @return {@code racketDash} Le nombre de dash disponibles
     */
    public int getRacketDash(){ return racketDash ;}

    // SETTERS

    /**
     * Change la largeur de la raquette
     * @param i La nouvelle largeur de la raquette
     */
    public void setRacketSpeed(double i){this.racketSpeed=i;}

    /**
     * Change le mode de dash de la raquette
     * @param b La nouvelle utilisation
     */
    public void setDashInUse(boolean b){this.dashInUse=b;}

    /**
     * Change le cooldown du dash de la raquette
     * @param b Le nouveau cooldown
     */
    public void setDashCooldown(boolean b){this.dashCooldown=b;}

    /**
     * Change le cooldown du dash de la raquette
     * @param b Le nouveau cooldown
     */
    public void setDashCooldownaux(boolean b){this.dashCooldownaux=b;}

    /**
     * Change le nombre de dash disponibles
     * @param i Le nouveau nombre de dash disponibles
     */
    public void setRacketDash(int i){this.racketDash=i;}

    
}
