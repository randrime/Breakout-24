package org.openjfx.controller;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

/**
 * Classe qui gère la musique de fond
 */
public class BackgroundMusic {

    /** Le lecteur media pour jouer les sons */
    public MediaPlayer mediaPlayer;
    /** Le booleen indiquant si la musique est en cours de lecture */
    public boolean isMusicPlaying;

    /**
     * Constructeur de BackgroundMusic (vide)
     */
    public BackgroundMusic() {}
 
    /**
     * Joue la musique de fond
     */
    public void playBackgroundMusic() {
        try {
            Media music = new Media(getClass().getResource("/org/openjfx/music/bg_music_world_1.mp3").toExternalForm());
            mediaPlayer = new MediaPlayer(music);
            mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE); //répète en boucle
            mediaPlayer.setVolume(0.1);
            mediaPlayer.play(); //lance la musique
            isMusicPlaying = true;
        } catch (Exception e) {
            System.out.println("Erreur lors du chargement de la musique : " + e.getMessage());
        }
    }

    /**
     * Arrête la musique de fond
     */
    public void stopMusic() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            isMusicPlaying = false;
        }
    }

    /**
     * Getter pour savoir si la musique est en cours de lecture
     * @return {@code isMusicPlaying} retourne {@code true} si la musique est en cours de lecture, {@code false} sinon
     */
    public boolean isMusicPlaying(){
        return isMusicPlaying;
    }

    // GETTERS
    
    /**
     * Getter temporaire pour test unitaire
     * @return {@code mediaPlayer} Le lecteur media pour jouer les sons
     */
    public MediaPlayer getMediaPlayer() {return mediaPlayer;}

    // SETTERS

    /**
     * Setter temporaire pour test unitaire
     * @param mediaPlayer Le lecteur media pour jouer les sons
     */
    public void setMediaPlayer(MediaPlayer mediaPlayer){this.mediaPlayer = mediaPlayer;}
}
