package org.openjfx.model; 

import java.io.*;
import java.util.Arrays;

/**
* Classe qui représente le système de score du jeu.
* Gère le score actuel et le meilleur score. 
*/
public class Score {
    /** Le score actuel */
    private int currentScore ;
    /** Tableau pour stocker les highscores de chaque niveau */ 
    private int[] highScore ;
    /** Nombre maximum de niveaux */
    private static final int MAX_LEVELS = 10;
    /** Chemin du fichier de highscore */
    private String highScoreFilePath;

    /**
     * Constructeur de Score.
     * Initialise le score actuel à 0 et charge le meilleur score
     * @param highScoreFilePath Le chemin du fichier de highscore
     */
    public Score (String highScoreFilePath){
        this.highScoreFilePath = highScoreFilePath;
        this.currentScore = 0 ; 
        this.highScore = new int[MAX_LEVELS]; 
        Arrays.fill(highScore, 0);
        loadHighScore();
    }

    /**
     * Constructeur de Score.
     * Initialise le score actuel à 0 et charge le meilleur score
     */
    public Score() {
        this("highscore.txt");
    }

    /**
     * Récupère le meilleur score pour un niveau donné
     * @param level Le niveau
     * @return Le meilleur score pour ce niveau
     */
    public int getHighScore(int level) {
        if (level < 1 || level > MAX_LEVELS) {
            throw new IllegalArgumentException("Niveau invalide");
        }
        return this.highScore[level - 1];
    }

    /**
     * Réinitialise le score actuel (le met à 0)
     */
    public void resetScore(){this.currentScore = 0;}

    /**
     * Incrémente le score actuel et met à jour le meilleur score pour un niveau donné
     * @param points Les points à ajouter
     * @param level Le niveau actuel
     */
    public void incrementScore(int points, int level) {
        if (level < 1 || level > MAX_LEVELS) {
            throw new IllegalArgumentException("Niveau invalide");
        }
        this.currentScore += points;
        if (this.currentScore > highScore[level - 1]) {
            highScore[level - 1] = this.currentScore;
            saveHighScore();
        }
    }

    /**
     * Sauvegarde le meilleur score dans le fichier {@code HIGHSCORE_FILE}
     */
    public void saveHighScore() {
        try {
            File file = new File(highScoreFilePath);
            try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
                for (int score : highScore) {
                    writer.println(score);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Erreur lors de la sauvegarde des high scores: " + e.getMessage(), e);
        }
    }
    
    
    /**
     * Charge le meilleur score depuis un fichier.
     * Si le fichier n'existe pas, le meilleur score reste à 0.
     */
    private void loadHighScore() {
        File file = new File(highScoreFilePath);
        if (!file.exists()) {
            Arrays.fill(highScore, 0);
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int i = 0;
            while ((line = reader.readLine()) != null && i < MAX_LEVELS) {
                try {
                    highScore[i] = Integer.parseInt(line.trim());
                } catch (NumberFormatException e) {
                    highScore[i] = 0;
                }
                i++;
            }
        } catch (IOException e) {
            throw new RuntimeException("Erreur lors du chargement des high scores: " + e.getMessage(), e);
        }
    }

    // GETTERS

    /**
     * Récupère le score actuel
     * @return {@code currentScore} Le score actuel
     */
    public int getCurrentScore(){return this.currentScore;}
    
    /**
     * Récupère tous les meilleurs scores.
     * @return Copie du tableau des meilleurs scores
     */
    public int[] getAllHighScores() {return Arrays.copyOf(highScore, highScore.length);}
    
}
