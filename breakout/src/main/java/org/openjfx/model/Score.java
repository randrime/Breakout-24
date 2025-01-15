package org.openjfx.model; 

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader ; 
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;

/**
* Classe qui représente le système de score du jeu.
* Gère le score actuel et le meilleur score. 
*/
public class Score {
    /** Le score actuel */
    private int currentScore ; 
    private int[] highScore ; // Tableau pour stocker les highscores de chaque niveau
    private static final String HIGHSCORE_FILE = "highscore.txt"; //fichier pour sauvegarder localement le highscore
    private static final int max_levels = 10 ; // Nombre maximum de niveaux
    private String highScoreFilePath;

    /**
     * Constructeur de Score.
     * Initialise le score actuel à 0 et charge le meilleur score
     */
    public Score (String highScoreFilePath){
        this.highScoreFilePath = highScoreFilePath;
        this.currentScore = 0 ; 
        this.highScore = new int[max_levels]; 
        Arrays.fill(highScore, 0); // Remplir le tableau de high scores avec des valeurs par défaut de 0
        loadHighScore();// Chargement des highscores depuis le fichier
    }

    public Score() {
        // Utilisation par défaut pour le fichier highscore.txt
        this("highscore.txt");
    }


    // ---------- GETTER ----------
    /**
     * Retourne le score actuel
     * @return Le score acuel
     */
    public int getCurrentScore(){return this.currentScore ;}

    public int getHighScore(int level) {
        if (level < 1 || level > max_levels) {
            throw new IllegalArgumentException("Niveau invalide"); // Ajouter un contrôle sur le niveau
        }
        return this.highScore[level - 1];
    }



    /**
     * Réinitialise le score actuel
     */
    public void resetScore(){
        this.currentScore = 0; 
    }

    //Incrémentation du currentScore et mis à jour du highScore
    public void incrementScore(int points, int level) {
        if (level < 1 || level > max_levels) {
            throw new IllegalArgumentException("Niveau invalide");
        }
        this.currentScore += points;
        if (this.currentScore > highScore[level - 1]) {
            highScore[level - 1] = this.currentScore;
            saveHighScore(); // Sauvegardez immédiatement après la mise à jour
        }
    }

    /**
     * Sauvegarde le meilleur score dans un fichier
     */
    public void saveHighScore() {
        try {
            File file = new File(highScoreFilePath);
            // Création des répertoires parents si nécessaire
            file.getParentFile().mkdirs();
            // Utilisation de try-with-resources pour fermer automatiquement le writer
            try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
                for (int score : highScore) {
                    // Écriture de chaque score sur une nouvelle ligne
                    writer.println(score);
                }
            }
        } catch (IOException e) {
            // Gestion des erreurs d'écriture dans le fichier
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
        // Utilisation de try-with-resources pour fermer automatiquement le reader
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int i = 0;
            while ((line = reader.readLine()) != null && i < max_levels) {
                try {
                    // Conversion de chaque ligne en entier
                    highScore[i] = Integer.parseInt(line.trim());
                } catch (NumberFormatException e) {
                    // En cas d'erreur de format, on met 0 comme score par défaut
                    highScore[i] = 0;
                }
                i++;
            }
        } catch (IOException e) {
            // Gestion des erreurs de lecture du fichier
            throw new RuntimeException("Erreur lors du chargement des high scores: " + e.getMessage(), e);
        }
    }
    
    
    
    
    

    // Retourne une copie du tableau des high scores
    public int[] getAllHighScores() {
        return Arrays.copyOf(highScore, highScore.length); // Renvoie une copie du tableau pour éviter des modifications extérieures
    }

    public void setAllHighScores(int[] highScores) {
        if (highScores == null) {
            throw new IllegalArgumentException("High scores array cannot be null.");
        }
        this.highScore = highScores;
    }
    
    
}
