package org.openjfx;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;

import static org.junit.jupiter.api.Assertions.*;
import java.util.concurrent.CountDownLatch;

public class TestMenuScore {
    private MenuScore menuScore;
    private Score mockScore;

    @BeforeAll
    static void initJavaFX() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.startup(() -> latch.countDown());
        latch.await();
    }

    @BeforeEach
    public void setUp() {
        mockScore = new Score() {
            @Override
            public int[] getAllHighScores() {
                return new int[]{10, 20, 30, 40, 50};
            }
        };
        // Initialise MenuScore dans le thread JavaFX
        Platform.runLater(() -> menuScore = new MenuScore(mockScore));
        waitForRunLater();
    }

    private void waitForRunLater() {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(latch::countDown);
        try {
            latch.await();
        } catch (InterruptedException e) {
            throw new IllegalStateException("Erreur lors de l'attente de JavaFX : " + e.getMessage());
        }
    }

    @Test
    void testScoreBoxNotNull() {
        Platform.runLater(() -> {
            VBox scoreBox = menuScore.getScoreBox();
            assertNotNull(scoreBox, "La VBox scoreBox ne doit pas être null.");
            assertFalse(scoreBox.getChildren().isEmpty(), "La VBox scoreBox doit contenir des éléments.");
        });
        waitForRunLater();
    }

    @Test
    void testButtonRetourNotNull() {
        Platform.runLater(() -> {
            Button btnRetour = menuScore.getBtnRetour();
            assertNotNull(btnRetour, "Le bouton Retour ne doit pas être null.");
            assertEquals("Retour au menu", btnRetour.getText(), "Le texte du bouton Retour est incorrect.");
        });
        waitForRunLater();
    }

    @Test
    void testHighScoresDisplay() {
        Platform.runLater(() -> {
            VBox scoreBox = menuScore.getScoreBox();
            assertTrue(scoreBox.getChildren().stream().anyMatch(node ->
                    node instanceof javafx.scene.control.ScrollPane),
                "Le ScrollPane des scores doit exister.");
        });
        waitForRunLater();
    }

    @Test
    void testMaxHighScoreCalculation() {
        Platform.runLater(() -> {
            int[] highScores = mockScore.getAllHighScores();
            int expectedMaxScore = menuScore.MaxHighScore(highScores); // Utilise la méthode de `MenuScore`.
            assertEquals(50, expectedMaxScore, "Le score maximum calculé est incorrect.");
        });
        waitForRunLater();
    }

    @Test
    void testScrollPaneExistsInScoreBox() {
        Platform.runLater(() -> {
            VBox scoreBox = menuScore.getScoreBox();
            assertTrue(scoreBox.getChildren().stream().anyMatch(node -> node instanceof ScrollPane),
                "Le ScrollPane des scores doit exister.");
        });
        waitForRunLater();
    }
}
