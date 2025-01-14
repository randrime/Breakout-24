package org.openjfx.model; 

import java.io.*;

/**
* Classe qui représente le système de score du jeu.
* Gère le score actuel et le meilleur score. 
*/
public class Score {
    /** Le score actuel */
    private int currentScore ;
    /** Tableau pour stocker les highscores de chaque niveau */ 
    private int[] highScore ;
    /** fichier pour sauvegarder localement le highscore */
    private static final String HIGHSCORE_FILE = "highscore.txt";
    /** Nombre maximum de niveaux */
    private static final int MAX_LEVELS = 10 ;

    /**
     * Constructeur de Score.
     * Initialise le score actuel à 0 et charge le meilleur score
     */
    public Score (){
        this.currentScore = 0 ; 
        this.highScore = new int[MAX_LEVELS]; 
        loadHighScore();// Chargement des highscores depuis le fichier
    }

    /**
     * Réinitialise le score actuel (le met à 0)
     */
    public void resetScore(){this.currentScore = 0;}

    /**
     * Incrémente le score actuel et met à jour le meilleur score pour un niveau donné
     * @param points les points à ajouter
     * @param level le niveau actuel
     */
    public void incrementScore(int points, int level){
        this.currentScore += points ; 
        if (this.currentScore > getHighScore(level)){
            this.highScore[level-1] = this.currentScore ; 
            saveHighScore();
        }
    }

    /**
     * Sauvegarde le meilleur score dans le fichier {@code HIGHSCORE_FILE}
     */
    private void saveHighScore(){
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(HIGHSCORE_FILE)); 
            for (int i = 0; i < MAX_LEVELS; i++) {
                writer.println(highScore[i]);
            }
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
        try{
            BufferedReader reader = new BufferedReader(new FileReader(HIGHSCORE_FILE));
            String line;
            int i = 0;
            while ((line = reader.readLine()) != null && i < MAX_LEVELS) {
                highScore[i] = Integer.parseInt(line);
                i++;
            }
            reader.close();
        } catch (Exception e) {  // En cas d'erreur
            System.out.println("Erreur lors du chargement du high score : " + e.getMessage());
        }
    }

    // GETTERS

    /**
     * Retourne une copie du tableau des meilleurs scores de chaque niveau
     * @return Le tableau contenant les meilleurs scores de chaque niveau
     */
    public int[] getAllHighScores() {return highScore.clone();}

    /**
     * Retourne le score actuel
     * @return Le score acuel
     */
    public int getCurrentScore(){return this.currentScore ;}

    /**
     * Retourne le meilleur score pour un niveau donné
     * @param level le niveau pour lequel on veut le meilleur score
     * @return le meilleur score pour le niveau donné
     */
    public int getHighScore(int level){return this.highScore[level-1] ;}

}
