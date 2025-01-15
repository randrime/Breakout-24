package org.openjfx;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.model.Racket;

import static org.junit.jupiter.api.Assertions.*;

class RacketTest {

    private Racket racket;

    @BeforeEach
    void setUp() {
        racket = new Racket();
        racket.setRacketSpeed(5.0); 
    }

    @Test
    void testInitialProperties() {
        assertEquals(50, racket.getRacketWidth(), "La largeur initiale est incorrecte");
        assertEquals(20, racket.getRacketHeight(), "La hauteur initiale est incorrecte");
        assertEquals(5.0, racket.getRacketSpeed(), "La vitesse initiale est incorrecte");
        assertEquals(3, racket.getRacketDash(), "Le nombre de dash initial est incorrect");
    }

    @Test
    void testMoveLeft() {
        double newX = racket.moveLeft(60);
        assertEquals(55, newX, "Le déplacement à gauche est incorrect");

        newX = racket.moveLeft(1);
        assertEquals(25, newX, "La raquette dépasse la limite gauche");
    }

    @Test
    void testMoveRight() {
        double newX = racket.moveRight(340, 400);
        assertEquals(345, newX, "Le déplacement à droite est incorrect");

        newX = racket.moveRight(375, 400);
        assertEquals(375, newX, "La raquette dépasse la limite droite");
    }

    @Test
    void testChangeSpeed() {
        racket.changeSpeedRaq(-2);
        assertEquals(3.0, racket.getRacketSpeed(), "La réduction de vitesse est incorrecte");

        racket.changeSpeedRaq(3);
        assertEquals(5.0, racket.getRacketSpeed(), "La vitesse maximale est incorrecte");

        racket.changeSpeedRaq(10);
        assertEquals(5.0, racket.getRacketSpeed(), "La vitesse ne devrait pas dépasser la limite maximale");

        racket.changeSpeedRaq(-10);
        assertEquals(1.0, racket.getRacketSpeed(), "La vitesse ne devrait pas descendre sous la limite minimale");
    }

    @Test
    void testResetDashAndCD() {
        racket.resetDashAndCD();
        assertEquals(3, racket.getRacketDash(), "Le nombre de dash après réinitialisation est incorrect");
        assertFalse(racket.getDashInUse(), "Le dash devrait être désactivé après réinitialisation");
    }

    @Test
    void testResetSpeed() {
        racket.setRacketSpeed(10);
        racket.resetSpeed();
        assertEquals(3, racket.getRacketSpeed(), "La vitesse après réinitialisation est incorrecte");
    }
}
