package org.openjfx; 

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.model.MenuScore;
import org.openjfx.model.Score;

import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import static org.junit.jupiter.api.Assertions.*;
import java.util.concurrent.CountDownLatch;

public class TestMenuScore {
    private MenuScore menuScore;
    private Score mockScore;

    @BeforeEach
    public void setUp() {
        // Initialize mock score (mocking the getAllHighScores method)
        mockScore = new Score() {
            @Override
            public int[] getAllHighScores() {
                return new int[]{10, 20, 30, 40, 50};
            }
        };

        // Use Platform.runLater to make sure JavaFX UI initialization happens in the application thread
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            menuScore = new MenuScore(mockScore);  // Initialize the MenuScore in the JavaFX application thread
            latch.countDown();  // Signal that initialization is complete
        });
        try {
            latch.await();  // Wait until initialization is completed
        } catch (InterruptedException e) {
            throw new RuntimeException("Failed to initialize JavaFX components", e);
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

    private void waitForRunLater() {
        // This function ensures that JavaFX runLater tasks are completed before proceeding.
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(latch::countDown);
        try {
            latch.await();  // Wait until runLater task is complete
        } catch (InterruptedException e) {
            throw new IllegalStateException("Error while waiting for runLater: " + e.getMessage());
        }
    }
}
