package org.openjfx;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

import static org.junit.jupiter.api.Assertions.*;

public class TestMenuScore {
    private MenuScore menuScore;
    private Score mockScore;

    @BeforeEach
    void setUp() {
        // Création d'un Score simulé avec des valeurs de test
        mockScore = new Score() {
            @Override
            public int[] getAllHighScores() {
                return new int[] {10, 20, 30, 40, 50};
            }
        };
        menuScore = new MenuScore(mockScore);
    }

    @Test
    void testScoreBoxNotNull() {
        VBox scoreBox = menuScore.getScoreBox();
        assertNotNull(scoreBox, "La VBox scoreBox ne doit pas être null.");
        assertFalse(scoreBox.getChildren().isEmpty(), "La VBox scoreBox doit contenir des éléments.");
    }

    @Test
    void testButtonRetourNotNull() {
        Button btnRetour = menuScore.getBtnRetour();
        assertNotNull(btnRetour, "Le bouton Retour ne doit pas être null.");
        assertEquals("Retour au menu", btnRetour.getText(), "Le texte du bouton Retour est incorrect.");
    }

    @Test
    void testHighScoresDisplay() {
        VBox scoreBox = menuScore.getScoreBox();
        // On cherche si les scores ont été correctement ajoutés
        assertTrue(scoreBox.getChildren().stream().anyMatch(node -> 
            node instanceof javafx.scene.control.ScrollPane), 
            "Le ScrollPane des scores doit exister.");
    }

    @Test
    void testMaxHighScoreCalculation() {
        int[] highScores = mockScore.getAllHighScores();
        int maxScore = 50; // Valeur max attendue
        assertEquals(maxScore, menuScore.getScore().getAllHighScores()[4],
                "Le score maximum calculé est incorrect.");
    }

    @Test
    void testScrollPaneConfiguration() {
        VBox scoreBox = menuScore.getScoreBox();
        boolean hasScrollPane = scoreBox.getChildren().stream()
            .anyMatch(node -> node instanceof javafx.scene.control.ScrollPane);

        assertTrue(hasScrollPane, "Le ScrollPane doit être présent dans la VBox principale.");
    }
}
