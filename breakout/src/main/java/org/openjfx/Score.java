package org.openjfx ; 

// import java.io.*;
// import java.util.Scanner ; 


public class Score {
    // private int currentScore ; 
    // private int highScore ; 
    // private static final String HIGHSCORE_FILE = "highscore.txt"; //fichier pour sauvegarder localement le highscore

    
    // public Score (){
    //     this.currentScore = 0 ; 
    //     loadHighScore();
    // }

    // // les accesseurs des champs
    // public int getCurrentScore(){
    //     return this.currentScore ; 
    // }

    // public int getHighScore(){
    //     return this.highScore ; 
    // }

    // //Réinitialisation du score actuel
    // public void resetScore(){
    //     this.currentScore = 0; 
    // }

    // //Incrémentation du currentScore et mis à jour du highScore
    // public void incrementScore(int points){
    //     this.currentScore += points ; 
    //     if (this.currentScore > this.highScore){
    //         this.highScore = this.currentScore ; 
    //         saveHighScore();
    //     }
    // }

    // //Sauvegarde le highScore dans un fichier
    // private void saveHighScore(){
    //     try {
    //         FileWriter writer = new FileWriter(HIGHSCORE_FILE); 
    //         writer.write(String.valueOf(this.highScore)); 
    //         writer.close(); 
    //     } catch (IOException e) {
    //         System.out.println("Erreur lors de la sauvegarde du high score"+e.getMessage());
    //     }
    // }

    // //Charge le highScore depuis un fichier 
    // private void loadHighScore(){
    //     try {
    //         File file = new File(HIGHSCORE_FILE); 
    //         if(file.exists()){ // Si le fichier n'existe pas, highScore reste à 0
    //             Scanner scanner = new Scanner(file); 
    //             if(scanner.hasNextInt()){
    //                 this.highScore = scanner.nextInt(); // Lit le high score du fichier
    //             }
    //             scanner.close();
    //         }
    //     } catch (Exception e) {  // En cas d'erreur
    //         System.out.println("Erreur lors du chargement du high score : " + e.getMessage());
    //     }
    // }
}