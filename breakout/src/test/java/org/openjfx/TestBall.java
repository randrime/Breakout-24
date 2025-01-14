package org.openjfx;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.model.Ball;

import javafx.scene.paint.Color;
import static org.junit.jupiter.api.Assertions.*;

public class TestBall {

    private Ball ball;

    @BeforeEach
    void setUp() {
        // Crée une nouvelle instance de Ball avant chaque test
        ball = new Ball();
    }

    @Test
    void testDefaultConstructor() {
        // Vérifie que le constructeur par défaut initialise correctement les attributs
        assertEquals(1.5, ball.getBallXSpeed());
        assertEquals(1.5, ball.getBallYSpeed());
        assertEquals(25, ball.getBallSize());
        assertEquals(1, ball.getBallPower());
        assertEquals(Color.WHITE, ball.getBallColor());
    }

    @Test
    void testSetBallSpeed() {
        // Teste la définition de la vitesse de la balle
        ball.setBallXSpeed(2.0);
        ball.setBallYSpeed(2.0);
        assertEquals(2.0, ball.getBallXSpeed());
        assertEquals(2.0, ball.getBallYSpeed());

        // Vérifie que les limites de vitesse sont respectées
        ball.setBallXSpeed(3.0);
        ball.setBallYSpeed(0.5);
        assertEquals(2.5, ball.getBallXSpeed());
        assertEquals(0.9, ball.getBallYSpeed());
    }

    @Test
    void testSetBallSize() {
        // Teste la définition de la taille de la balle
        ball.setBallSize(28);
        assertEquals(28, ball.getBallSize());

        // Vérifie que les limites de taille sont respectées
        ball.setBallSize(35);
        assertEquals(30, ball.getBallSize());
        ball.setBallSize(15);
        assertEquals(20, ball.getBallSize());
    }

    @Test
    void testSetBallPower() {
        // Teste la définition de la puissance de la balle
        ball.setBallPower(5);
        assertEquals(5, ball.getBallPower());

        // Vérifie que les limites de puissance sont respectées
        ball.setBallPower(12);
        assertEquals(10, ball.getBallPower());
        ball.setBallPower(0);
        assertEquals(1, ball.getBallPower());
    }

    @Test
    void testBallMovement() {
        // Teste le mouvement de la balle
        double initialX = 100;
        double initialY = 100;
        double newX = ball.ballMovementX(initialX);
        double newY = ball.ballMovementY(initialY);
        assertEquals(initialX + ball.getBallXSpeed(), newX);
        assertEquals(initialY + ball.getBallYSpeed(), newY);
    }

    @Test
    void testCollision() {
        // Teste les collisions de la balle
        double initialXSpeed = ball.getBallXSpeed();
        double initialYSpeed = ball.getBallYSpeed();
        ball.collisionX();
        ball.collisionY();
        assertEquals(-initialXSpeed, ball.getBallXSpeed());
        assertEquals(-initialYSpeed, ball.getBallYSpeed());
    }

    @Test
    void testChangeSpeed() {
        // Teste le changement de vitesse de la balle
        double initialSpeed = ball.getBallXSpeed();
        ball.changeSpeed(0.5);
        assertEquals(initialSpeed + 0.5, ball.getBallXSpeed());
        assertEquals(initialSpeed + 0.5, ball.getBallYSpeed());
    }

    @Test
    void testChangeSize() {
        // Teste le changement de taille de la balle
        double initialSize = ball.getBallSize();
        ball.changeSize(3);
        assertEquals(initialSize + 3, ball.getBallSize());
    }

    @Test
    void testChangePower() {
        // Teste le changement de puissance de la balle
        int initialPower = ball.getBallPower();
        ball.changePower(2);
        assertEquals(initialPower + 2, ball.getBallPower());
    }

    @Test
    void testChangeColor() {
        // Teste le changement de couleur de la balle
        ball.changeColor(Color.RED);
        assertEquals(Color.RED, ball.getBallColor());
    }

    @Test
    void testSetLevelProperties() {
        // Teste la configuration des propriétés de la balle pour un niveau
        ball.setLevelProperties(2.0, 28, 3);
        assertEquals(2.0, ball.getBallXSpeed());
        assertEquals(2.0, ball.getBallYSpeed());
        assertEquals(28, ball.getBallSize());
        assertEquals(3, ball.getBallPower());
    }

    @Test
    void testResetToBallDefault() {
        // Teste la réinitialisation de la balle à ses valeurs par défaut
        ball.setLevelProperties(2.0, 28, 3);
        ball.resetToBallDefault();
        assertEquals(1.5, ball.getBallXSpeed());
        assertEquals(1.5, ball.getBallYSpeed());
        assertEquals(25, ball.getBallSize());
        assertEquals(1, ball.getBallPower());
        assertEquals(Color.WHITE, ball.getBallColor());
    }

    @Test
    void testCollisionRacket() {
        // Teste la collision de la balle avec la raquette
        double racketYPos = 200;
        int racketHeight = 20;
        double expectedY = racketYPos - racketHeight / 2 - ball.getBallSize();
        assertEquals(expectedY, ball.collisionRacket(racketYPos, racketHeight));
    }

    @Test
    void testSetNextLevelSpeed() {
        // Teste l'augmentation de la vitesse pour le niveau suivant
        double initialSpeed = ball.getBallXSpeed();
        ball.setNextLevelSpeed();
        assertEquals(initialSpeed + 0.2, ball.getBallXSpeed());
        assertEquals(initialSpeed + 0.2, ball.getBallYSpeed());
    }
}
