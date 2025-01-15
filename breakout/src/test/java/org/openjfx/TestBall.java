package org.openjfx;


import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.controller.BackgroundMusic;
import org.openjfx.model.Ball;
import org.openjfx.model.Level;

public class TestBall {

    private Ball ball;
    private Level level;

    @BeforeEach
    void setUp() {
        // Création d'un BackgroundMusic essentiel au constructeur
        BackgroundMusic bgMusic = new BackgroundMusic();
        level = new Level(bgMusic);
        // Initialise un niveau fictif pour la balle
        ball = new Ball(level, bgMusic); // Initialise la balle avec ce niveau
    }

    @Test
    void testDefaultConstructor() {
        // Vérifie les valeurs par défaut des attributs de la balle
        assertEquals(1.5, ball.getBallXSpeed());
        assertEquals(1.5, ball.getBallYSpeed());
        assertEquals(25, ball.getBallSize());
        assertEquals(1, ball.getBallPower());
    }

    @Test
    void testSetBallSpeed() {
        // Teste la définition de la vitesse de la balle
        ball.setBallXSpeed(2.0);
        ball.setBallYSpeed(2.0);
        assertEquals(2.0, ball.getBallXSpeed());
        assertEquals(2.0, ball.getBallYSpeed());

        // Vérifie que les limites sont respectées
        ball.setBallXSpeed(3.0);
        ball.setBallYSpeed(0.5);
        assertEquals(2.5, ball.getBallXSpeed()); // MAX_SPEED
        assertEquals(0.9, ball.getBallYSpeed()); // MIN_SPEED
    }

    @Test
    void testSetBallSize() {
        // Teste la définition de la taille de la balle
        ball.setBallSize(28);
        assertEquals(28, ball.getBallSize());

        // Vérifie les limites de taille
        ball.setBallSize(35);
        assertEquals(30, ball.getBallSize()); // MAX_SIZE
        ball.setBallSize(15);
        assertEquals(20, ball.getBallSize()); // MIN_SIZE
    }

    @Test
    void testSetBallPower() {
        // Teste la définition de la puissance
        ball.setBallPower(5);
        assertEquals(5, ball.getBallPower());

        // Vérifie les limites de puissance
        ball.setBallPower(12);
        assertEquals(10, ball.getBallPower()); // MAX_POWER
        ball.setBallPower(0);
        assertEquals(1, ball.getBallPower()); // MIN_POWER
    }

    @Test
    void testBallMovementX() {
        double initialX = 100;
        double newX = ball.ballMovementX(initialX);
        assertEquals(initialX + ball.getBallXSpeed(), newX);
    }

    @Test
    void testBallMovementY() {
        double initialY = 100;
        double newY = ball.ballMovementY(initialY);
        assertEquals(initialY + ball.getBallYSpeed(), newY);
    }

    @Test
    void testCollisionX() {
        double initialXSpeed = ball.getBallXSpeed();
        ball.collisionXtest();
        assertEquals(-initialXSpeed, ball.getBallXSpeed());
    }

    @Test
    void testCollisionY() {
        double initialYSpeed = ball.getBallYSpeed();
        ball.collisionYtest();
        assertEquals(-initialYSpeed, ball.getBallYSpeed());
    }

    @Test
    void testChangeSpeed() {
        double initialSpeed = ball.getBallXSpeed();
        ball.changeSpeed(0.5);
        assertEquals(initialSpeed + 0.5, ball.getBallXSpeed());
        assertEquals(initialSpeed + 0.5, ball.getBallYSpeed());
    }

    @Test
    void testChangeSize() {
        double initialSize = ball.getBallSize();
        ball.changeSize(3);
        assertEquals(initialSize + 3, ball.getBallSize());
    }

    @Test
    void testChangePower() {
        int initialPower = ball.getBallPower();
        ball.changePower(2);
        assertEquals(initialPower + 2, ball.getBallPower());
    }

    @Test
    void testSetLevelProperties() {
        ball.setLevelProperties(2.0, 28, 3);
        assertEquals(2.0, ball.getBallXSpeed());
        assertEquals(2.0, ball.getBallYSpeed());
        assertEquals(28, ball.getBallSize());
        assertEquals(3, ball.getBallPower());
    }

    @Test
    void testResetToBallDefault() {
        ball.setLevelProperties(2.0, 28, 3);
        ball.resetToBallDefault();
        assertEquals(1.5, ball.getBallXSpeed());
        assertEquals(1.5, ball.getBallYSpeed());
        assertEquals(25, ball.getBallSize());
        assertEquals(1, ball.getBallPower());
    }

    @Test
    void testCollisionRacket() {
        double racketYPos = 200;
        int racketHeight = 20;
        double expectedY = racketYPos - racketHeight / 2 - ball.getBallSize();
        assertEquals(expectedY, ball.collisionRacket(racketYPos, racketHeight));
    }

    @Test
    void testSetNextLevelSpeed() {
        double initialSpeed = ball.getBallXSpeed();
        ball.setNextLevelSpeed();
        assertEquals(initialSpeed + 0.2, ball.getBallXSpeed());
        assertEquals(initialSpeed + 0.2, ball.getBallYSpeed());
    }
}
