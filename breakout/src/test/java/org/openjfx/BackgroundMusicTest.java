package org.openjfx;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.model.BackgroundMusic;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import javafx.scene.media.MediaPlayer;

public class BackgroundMusicTest {

    private BackgroundMusic bgMusic;
    private MediaPlayer mockMediaPlayer;

    @BeforeEach
    public void setUp() {
        bgMusic = new BackgroundMusic();
        mockMediaPlayer = mock(MediaPlayer.class);
        bgMusic.setMediaPlayer(mockMediaPlayer);
    }

    @Test
    public void testPlayBackgroundMusic() {
        //simuler que les mock est en cours de lecture
        when(mockMediaPlayer.getStatus()).thenReturn(MediaPlayer.Status.PLAYING);

        bgMusic.playBackgroundMusic(); 

        verify(mockMediaPlayer).play();

        //vérifier que le MediaPlayer n'est pas null
        assertNotNull(bgMusic.getMediaPlayer(), "Le MediaPlayer ne doit pas être null après l'appel de playBackgroundMusic");

        //vérifier que le MediaPlayer est en état "PLAYING"
        assertTrue(mockMediaPlayer.getStatus() == MediaPlayer.Status.PLAYING, "Le MediaPlayer doit être en cours de lecture");
    }

    @Test
    public void testStopMusic() {
        //simuler que le MediaPlayer est "PLAYING"
        when(mockMediaPlayer.getStatus()).thenReturn(MediaPlayer.Status.PLAYING);

        bgMusic.playBackgroundMusic();

        //vérifier que la musique a bien commencé à jouer
        assertTrue(bgMusic.getMediaPlayer().getStatus() == MediaPlayer.Status.PLAYING, "Le MediaPlayer doit être en train de jouer");

        bgMusic.stopMusic();

        verify(mockMediaPlayer).stop();

        //vérifier que le MediaPlayer est "STOPPED"
        assertTrue(bgMusic.getMediaPlayer().getStatus() == MediaPlayer.Status.STOPPED, "Le MediaPlayer doit être arrêté");
    }
}
