package org.openjfx;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.controller.BackgroundMusic;
import org.openjfx.model.Bricks;
import org.openjfx.model.Level;

import javafx.scene.paint.Color;

public class TestLevel {

    private Level level;

    @BeforeEach
    public void setUp() {
        BackgroundMusic bgMusic = new BackgroundMusic();
        level = new Level(bgMusic);
    }

    @Test
    public void testInitialLevel() {
        assertNotNull(level.getRaquette());
        assertNotNull(level.getBall());
        assertEquals(1, level.getCurrentLevel());
        assertEquals(0, level.getStockBall());
    }

    @Test
    public void testSetTabLevelAleatoire() {
        level.setTab(3);

        Bricks[][] bricks = level.getBricks();
        assertEquals(5, bricks.length); // brickRows
        assertEquals(12, bricks[0].length); // brickCols
        assertNotNull(bricks[0][0]);
    }

    @Test
    public void testSetTabLevelFichier() {
        level.setTabLevelFichier(1);

        Bricks[][] bricks = level.getBricks();
        assertEquals(5, bricks.length); // brickRows
        assertEquals(12, bricks[0].length); // brickCols
        assertNotNull(bricks[0][0]);
    }
    
    // @Test
    // public void testNextLevel() {
    //     Bricks[][] bricks = level.getBricks();
    //     for (int i = 0; i < level.getBricksRows(); i++) {
    //         for (int j = 0; j < level.getBricksCols(); j++) {
    //             bricks[i][j].setExist(false);
    //         }
    //     }

    //     int initialLevel = level.getCurrentLevel();
    //     level.nextLevel();
    //     assertEquals(initialLevel + 1, level.getCurrentLevel());
    //     assertEquals(Color.YELLOW, level.getBall().getBallColor());
    // }
}
