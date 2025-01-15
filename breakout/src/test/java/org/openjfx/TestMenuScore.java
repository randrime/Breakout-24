package org.openjfx;

import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.model.MenuScore;
import org.openjfx.model.Score;
import org.testfx.framework.junit5.ApplicationTest;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

// Étend ApplicationTest pour bénéficier des utilitaires de test JavaFX
public class TestMenuScore extends ApplicationTest {
    private MenuScore menuScore;
    private Score mockScore;

    // Initialise l'environnement JavaFX avant tous les tests
    @BeforeAll
    public static void initJfxRuntime() {
        Platform.startup(() -> {});
    }

    @BeforeEach
    public void setUp() {
        // Crée un mock de Score pour les tests
        mockScore = new Score() {
            @Override
            public int[] getAllHighScores() {
                return new int[]{10, 20, 30, 40, 50};
            }
        };

        // Initialise MenuScore dans le thread JavaFX
        Platform.runLater(() -> menuScore = new MenuScore(mockScore));
        waitForFxEvents(); // Attend que les événements JavaFX soient traités
    }

    @Test
    void testScoreBoxNotNull() {
        Platform.runLater(() -> {
            VBox scoreBox = menuScore.getScoreBox();
            assertNotNull(scoreBox, "La VBox scoreBox ne doit pas être null.");
            assertFalse(scoreBox.getChildren().isEmpty(), "La VBox scoreBox doit contenir des éléments.");
        });
        waitForFxEvents();
    }

    @Test
    void testButtonRetourNotNull() {
        Platform.runLater(() -> {
            Button btnRetour = menuScore.getBtnRetour();
            assertNotNull(btnRetour, "Le bouton Retour ne doit pas être null.");
            assertEquals("Retour au menu", btnRetour.getText(), "Le texte du bouton Retour est incorrect.");
        });
        waitForFxEvents();
    }

    @Test
    void testHighScoresDisplay() {
        Platform.runLater(() -> {
            VBox scoreBox = menuScore.getScoreBox();
            assertTrue(scoreBox.getChildren().stream().anyMatch(node -> node instanceof ScrollPane),
                    "Le ScrollPane des scores doit exister.");
        });
        waitForFxEvents();
    }

    @Test
    void testMaxHighScoreCalculation() {
        Platform.runLater(() -> {
            int[] highScores = mockScore.getAllHighScores();
            int expectedMaxScore = menuScore.MaxHighScore(highScores);
            assertEquals(50, expectedMaxScore, "Le score maximum calculé est incorrect.");
        });
        waitForFxEvents();
    }

    @Test
    void testScrollPaneExistsInScoreBox() {
        Platform.runLater(() -> {
            VBox scoreBox = menuScore.getScoreBox();
            assertTrue(scoreBox.getChildren().stream().anyMatch(node -> node instanceof ScrollPane),
                    "Le ScrollPane des scores doit exister.");
        });
        waitForFxEvents();
    }

    // Méthode utilitaire pour attendre que les événements JavaFX soient traités
    private void waitForFxEvents() {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(latch::countDown);
        try {
            if (!latch.await(5, TimeUnit.SECONDS)) {
                throw new AssertionError("Timeout en attendant les événements FX");
            }
        } catch (InterruptedException e) {
            throw new AssertionError("Interruption pendant l'attente des événements FX", e);
        }
    }
}
