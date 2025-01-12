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
            throw new IllegalArgumentException("Niveau invalide"); // Ajouter un contrôle sur le niveau
        }
        this.currentScore += points;
        // Si le score actuel est supérieur au high score pour ce niveau, le mettre à jour
        if (this.currentScore > getHighScore(level)) {
            this.highScore[level - 1] = this.currentScore;
            saveHighScore(); // Sauvegarde les high scores après mise à jour
        }
    }

    // Sauvegarde les high scores dans un fichier
    public void saveHighScore() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(highScoreFilePath))) {
            for (int score : highScore) {
                writer.println(score);
            }
        } catch (IOException e) {
            System.out.println("Erreur lors de la sauvegarde du high score: " + e.getMessage());
        }
    }

    // Charge les high scores depuis un fichier
    private void loadHighScore() {
        try (BufferedReader reader = new BufferedReader(new FileReader(highScoreFilePath))) {
            String line;
            int i = 0;
            while ((line = reader.readLine()) != null && i < max_levels) {
                highScore[i] = Integer.parseInt(line.trim());
                i++;
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Erreur lors du chargement des high scores depuis le fichier, initialisation à zéro. " + e.getMessage());
            Arrays.fill(highScore, 0);
        }
    }

    // Retourne une copie du tableau des high scores
    public int[] getAllHighScores() {
        return highScore.clone(); // Renvoie une copie du tableau pour éviter des modifications extérieures
    }
}
