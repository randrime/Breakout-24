package org.openjfx.controller;

import org.openjfx.model.Level;

import javafx.scene.media.AudioClip;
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
    public AudioClip soundEffect;
    public boolean bgMusicOn;

    // Variables pour le volume
    private double backgroundMusicVolume = 0.1;
    private double soundEffectVolume = 0.5;


    /**
     * Constructeur de BackgroundMusic (vide)
     */
    public BackgroundMusic() {}
 
    /**
     * Jouer la musique de fond en fonction du niveau (1/2/3 -> monde 1, 4/5/6 -> monde 2,
     * 7/8/9 -> monde 3)
     * 
     * @param level Le niveau actuel du jeu
    */
    public void playBackgroundMusic(Level level) {
        int world = level.worldLevel();
        try {
            Media music = new Media(getClass().getResource("/org/openjfx/music/bg_music_world_" + world + ".mp3").toExternalForm());
            mediaPlayer = new MediaPlayer(music);
            mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE); //répète en boucle
            mediaPlayer.setVolume(backgroundMusicVolume);
            mediaPlayer.play(); //lance la musique
            isMusicPlaying = true;
        } catch (Exception e) {
            Media music = new Media(getClass().getResource("/org/openjfx/music/Kirby_dream_land_theme_song.mp3").toExternalForm()); // On met une musique de base
            mediaPlayer = new MediaPlayer(music);
            mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE); //répète en boucle
            mediaPlayer.setVolume(backgroundMusicVolume);
            mediaPlayer.play(); //lance la musique
            isMusicPlaying = true;
        }
    }

    /**
     * Joue la musique du menu
     */
    public void playMenuMusic() {
        if (!bgMusicOn){
            try {
                Media bgMusic = new Media(getClass().getResource("/org/openjfx/music/BG_Menu.mp3").toExternalForm());
                mediaPlayer = new MediaPlayer(bgMusic);
                mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
                mediaPlayer.setVolume(backgroundMusicVolume);
                mediaPlayer.play();
                bgMusicOn = true;
            } catch (Exception e) {
                System.out.println("Erreur lors du chargement de la musique : " + e.getMessage());
            }
        }
    }


    /**
     * Joue un bruitage
     * 
     * @param effect Le nom du bruitage que l'on veut jouer
     */
    public void playSoundEffect(String effect) {
        try {
            AudioClip sound = new AudioClip(getClass().getResource("/org/openjfx/music/sound_effects/" + effect + ".mp3").toExternalForm());
            sound.play(soundEffectVolume);
        } catch (Exception e) {
            System.out.println("Erreur lors du chargement du son : " + e.getMessage());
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
     * Arrête la musique de fond des niveaux
     */
    public void stopBGMusic() {
        if (mediaPlayer != null) {
            if (isMusicPlaying) {
                mediaPlayer.stop();
                isMusicPlaying = false;
            }
        }
    }

    /**
     * Arrête la musique du menu
     */
    public void stopMenuMusic() {
        if (mediaPlayer != null) {
            if (bgMusicOn) {
                mediaPlayer.stop();
                bgMusicOn = false;
            }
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
    public double getBackgroundMusicVolume() {return backgroundMusicVolume;}
    public double getSoundEffectVolume() {return soundEffectVolume;}
    // SETTERS

    /**
     * Setter temporaire pour test unitaire
     * @param mediaPlayer Le lecteur media pour jouer les sons
     */
    public void setMediaPlayer(MediaPlayer mediaPlayer){this.mediaPlayer = mediaPlayer;}

    /**
     * Changer le volume de la musique (du MediaPlayer)
     * 
     * @param volume le nouveau volume que l'on souhaite mettre
     */
    public void setBackgroundMusicVolume(double volume) {
        // Met le son à son volume initial si volume n'est pas dans l'interval [0, 1]
        if (!(volume > 1) && !(volume < 0)) {
            this.backgroundMusicVolume = volume;
        } if (mediaPlayer != null) {
            mediaPlayer.setVolume(volume);
        }
    }

    /**
     * Changer le volume des bruitages (AudioClip)
     * 
     * @param volume le nouveau volume que l'on souhaite mettre
     */
    public void setSoundEffectVolume(double volume) {
        if (!(volume > 1) && !(volume < 0)) {
            this.soundEffectVolume = volume;
        }
    }
}
