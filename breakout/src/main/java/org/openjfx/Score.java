package org.openjfx;

import java.io.*;
import java.util.Arrays;

public class Score {
    private int currentScore; // Score actuel du joueur
    private int[] highScore; // Tableau pour stocker les high scores de chaque niveau
    private static final int max_levels = 10; // Nombre maximum de niveaux
    private String highScoreFilePath;

    public Score(String highScoreFilePath) {
        this.highScoreFilePath = highScoreFilePath;
        this.currentScore = 0;
        this.highScore = new int[max_levels]; // Initialise les high scores à zéro
        Arrays.fill(highScore, 0); // Remplir le tableau de high scores avec des valeurs par défaut de 0
        loadHighScore(); // Charger les scores à partir du fichier, s'ils existent
    }

    public Score() {
        // Utilisation par défaut pour le fichier highscore.txt
        this("highscore.txt");
    }

    // Accesseur du score actuel
    public int getCurrentScore() {
        return this.currentScore;
    }

    // Accesseur du high score pour un niveau spécifique (le niveau commence à 1, mais les indices sont à partir de 0)
    public int getHighScore(int level) {
        if (level < 1 || level > max_levels) {
            throw new IllegalArgumentException("Niveau invalide"); // Ajouter un contrôle sur le niveau
        }
        return this.highScore[level - 1];
    }

    // Réinitialisation du score actuel
    public void resetScore() {
        this.currentScore = 0;
    }

    // Incrémente le score actuel et met à jour le high score si nécessaire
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
    

    // Sauvegarde les high scores dans un fichier
    public void saveHighScore() {
        try {
            File file = new File(highScoreFilePath);
            file.getParentFile().mkdirs(); // Assurez-vous que le répertoire parent existe
            try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
                for (int score : highScore) {
                    writer.println(score);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Erreur lors de la sauvegarde des high scores: " + e.getMessage(), e);
        }
    }
    
    

    private void loadHighScore() {
        File file = new File(highScoreFilePath);
        if (!file.exists()) {
            Arrays.fill(highScore, 0);
            return;
        }
    
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int i = 0;
            while ((line = reader.readLine()) != null && i < max_levels) {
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
    
    
    
    

    // Retourne une copie du tableau des high scores
    public int[] getAllHighScores() {
        return Arrays.copyOf(highScore, highScore.length); // Renvoie une copie du tableau pour éviter des modifications extérieures
    }
    
}
