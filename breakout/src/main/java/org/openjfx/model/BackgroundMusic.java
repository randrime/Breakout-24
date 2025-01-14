package org.openjfx.model;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class BackgroundMusic {
    public MediaPlayer mediaPlayer;
    public boolean isMusicPlaying;

    //getter temporaire pour test unitaire
    public MediaPlayer getMediaPlayer() {return mediaPlayer;}

    //setter temporaire pour test unitaire
    public void setMediaPlayer(MediaPlayer mediaPlayer){this.mediaPlayer = mediaPlayer;}
 
    // TODO : adapter la musique en fonction du monde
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

    public void stopMusic() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            isMusicPlaying = false;
        }
    }

    public boolean isMusicPlaying(){
        return isMusicPlaying;
    }
}
