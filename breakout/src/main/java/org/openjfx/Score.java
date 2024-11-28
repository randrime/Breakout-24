package org.openjfx ; 

import java.io.BufferedReader;
import java.io.FileReader ; 
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;


public class Score {
    private int currentScore ; 
    private int[] highScore ; // Tableau pour stocker les highscores de chaque niveau
    private static final String HIGHSCORE_FILE = "highscore.txt"; //fichier pour sauvegarder localement le highscore
    private static final int max_levels = 10 ; // Nombre maximum de niveaux

    
    public Score (){
        this.currentScore = 0 ; 
        this.highScore = new int[max_levels]; 
        loadHighScore();// Chargement des highscores depuis le fichier
    }

    // les accesseurs des champs
    public int getCurrentScore(){return this.currentScore ;}

    public int getHighScore(int level){return this.highScore[level-1] ;} // Les niveaux commencent à 1, mais les indices à 0

    //Réinitialisation du score actuel
    public void resetScore(){
        this.currentScore = 0; 
    }

    //Incrémentation du currentScore et mis à jour du highScore
    public void incrementScore(int points, int level){
        this.currentScore += points ; 
        if (this.currentScore > getHighScore(level)){
            this.highScore[level-1] = this.currentScore ; 
            saveHighScore();// Sauvegarde des highscores après mise à jour
        }
    }

    //Sauvegarde le highScore dans un fichier
    private void saveHighScore(){
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(HIGHSCORE_FILE)); 
            for (int i = 0; i < max_levels; i++) {
                writer.println(highScore[i]);
            }
            writer.close(); 
        } catch (IOException e) {
            System.out.println("Erreur lors de la sauvegarde du high score"+e.getMessage());
        }
    }

    //Charge le highScore depuis un fichier 
    private void loadHighScore(){
        try{
            BufferedReader reader = new BufferedReader(new FileReader(HIGHSCORE_FILE));
            String line;
            int i = 0;
            while ((line = reader.readLine()) != null && i < max_levels) {
                highScore[i] = Integer.parseInt(line);
                i++;
            }
        } catch (Exception e) {  // En cas d'erreur
            System.out.println("Erreur lors du chargement du high score : " + e.getMessage());
        }
    }

    // Retourne une copie du tableau des highscores
    public int[] getAllHighScores() {
        return highScore.clone();
    }
}
