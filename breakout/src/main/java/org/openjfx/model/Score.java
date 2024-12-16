package org.openjfx.model; 

import java.io.File;
import java.io.FileWriter ; 
import java.io.IOException;
import java.util.Scanner;

/**
* Classe qui représente le système de score du jeu.
* Gère le score actuel et le meilleur score. 
*/
public class Score {
    /** Le score actuel */
    private int currentScore ; 
    /** Le meilleur score */
    private int highScore ; 
    /** Fichier pour sauvegarder localement le meilleur score */
    private static final String HIGHSCORE_FILE = "highscore.txt"; //fichier pour sauvegarder localement le highscore

    /**
     * Constructeur de Score.
     * Initialise le score actuel à 0 et charge le meilleur score
     */
    public Score (){
        this.currentScore = 0 ; 
        loadHighScore();
    }

    // ---------- GETTER ----------
    /**
     * Retourne le score actuel
     * @return Le score acuel
     */
    public int getCurrentScore(){return this.currentScore ;}

    /**
     * Retourne le meilleur score
     * @return Le meilleur score
     */
    public int getHighScore(){return this.highScore ;}

    /**
     * Réinitialise le score actuel
     */
    public void resetScore(){
        this.currentScore = 0; 
    }

    /**
     * Incrémente le score actuel et met à our le meilleur score s'il est dépassé
     * @param points Le nombre de points à ajouter au score actuel
     */
    public void incrementScore(int points){
        this.currentScore += points ; 
        if (this.currentScore > this.highScore){
            this.highScore = this.currentScore ; 
            saveHighScore();
        }
    }

    /**
     * Sauvegarde le meilleur score dans un fichier
     */
    private void saveHighScore(){
        try {
            FileWriter writer = new FileWriter(HIGHSCORE_FILE); 
            writer.write(String.valueOf(this.highScore)); 
            writer.close(); 
        } catch (IOException e) {
            System.out.println("Erreur lors de la sauvegarde du high score"+e.getMessage());
        }
    }

    /**
     * Charge le meilleur score depuis un fichier.
     * Si le fichier n'existe pas, le meilleur score reste à 0.
     */
    private void loadHighScore(){
        try {
            File file = new File(HIGHSCORE_FILE); 
            if(file.exists()){ // Si le fichier n'existe pas, highScore reste à 0
                Scanner scanner = new Scanner(file); 
                if(scanner.hasNextInt()){
                    this.highScore = scanner.nextInt(); // Lit le high score du fichier
                }
                scanner.close();
            }
        } catch (Exception e) {  // En cas d'erreur
            System.out.println("Erreur lors du chargement du high score : " + e.getMessage());
        }
    }
}