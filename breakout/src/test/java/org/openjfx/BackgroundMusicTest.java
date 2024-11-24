package org.openjfx;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javafx.scene.media.MediaPlayer;

public class BackgroundMusicTest {

    private BackgroundMusic bgMusic;

    @BeforeEach
    public void setUp() {
        bgMusic = new BackgroundMusic();
    }

    @AfterEach
    public void tearDown() {
        bgMusic.stopMusic(); //on arrete la musicque si elle était en cours
        bgMusic = null; //nettoyage
    }

    //test pour vérifier que lam musique joue
    @Test
    public void testPlayBackgroundMusic() {
        bgMusic.playBackgroundMusic();

        //vérifier que le MediaPlayer a été créé
        assertNotNull(bgMusic.getMediaPlayer(), "Le MediaPlayer ne doit pas être null après l'appel de playBackgroundMusic");

        //vérifier que le MediaPlayer est en train de jouer la musique
        assertTrue( bgMusic.getMediaPlayer().getStatus() == MediaPlayer.Status.PLAYING, "Le MediaPlayer doit être en cours de lecture");
    }

    //test pour vérifier que la musique s'arrête
    @Test
    public void testStopMusic() {
        bgMusic.playBackgroundMusic();

        //vérifier que la musique est en train de jouer
        assertTrue(bgMusic.getMediaPlayer().getStatus() == MediaPlayer.Status.PLAYING, "Le MediaPlayer doit être en train de jouer");

        bgMusic.stopMusic();

        //vérifier que la musique a été arrêtée
        assertTrue(bgMusic.getMediaPlayer().getStatus() == MediaPlayer.Status.STOPPED, "Le MediaPlayer doit être arrêté");
    }
}