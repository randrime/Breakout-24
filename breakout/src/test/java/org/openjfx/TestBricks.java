package org.openjfx;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.model.Bricks;
import org.openjfx.model.Level;

import javafx.scene.paint.Color;

public class TestBricks {
    
    private Bricks brick;

    @BeforeEach
    public void setUp() {
        brick = new Bricks(Color.VIOLET,2);
    }

    @Test
    public void testInitialValues() {
        assertTrue(brick.getExist());
        assertEquals(Color.VIOLET, brick.getColor());
        assertEquals(2, brick.getResistance());
        assertFalse(brick.getBonusBall());
        assertFalse(brick.getBonusVitesseTaille());
    }

    @Test
    public void testUpdateBrickWithoutBonus() {
        Level mockLevel = new Level();

        brick.updateBrick(mockLevel);
        assertEquals(1, brick.getResistance());
        assertEquals(Color.BLUE, brick.getColor());
        assertTrue(brick.getExist());

        brick.updateBrick(mockLevel);
        assertFalse(brick.getExist());
    }    
    
}
