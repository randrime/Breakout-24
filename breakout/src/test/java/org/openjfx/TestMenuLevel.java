package org.openjfx;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.model.MenuLevel;

import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import static org.junit.jupiter.api.Assertions.*;
import java.util.concurrent.CountDownLatch;

public class TestMenuLevel {

    private MenuLevel menuLevel; // Instance de MenuLevel utilisée dans les tests

    /**
     * Avant de démarrer les tests, initialiser JavaFX.
     * Cela permet d'utiliser des composants JavaFX dans un contexte de test.
     */
    @BeforeAll
    static void initJavaFX() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.startup(latch::countDown);
        try {
            latch.await();
        } catch (InterruptedException e) {
            throw new IllegalStateException("Erreur lors de l'attente de JavaFX : " + e.getMessage());
        }
    }

    /**
     * Initialiser une nouvelle instance de `MenuLevel` avant chaque test.
     */
    @BeforeEach
    public void setUp() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(() -> {
            menuLevel = new MenuLevel();
            latch.countDown();
        });
        latch.await();  // Attendez que l'initialisation de `MenuLevel` se termine avant de commencer les tests
    }

    /**
     * Fonction d'attente pour s'assurer que JavaFX a fini ses opérations.
     */
    private void waitForRunLater() {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.runLater(latch::countDown);
        try {
            latch.await();
        } catch (InterruptedException e) {
            throw new IllegalStateException("Erreur lors de l'attente de JavaFX : " + e.getMessage());
        }
    }

    /**
     * Test pour vérifier que la VBox principale (`levelBox`) n'est pas null
     * et qu'elle contient des éléments.
     */
    @Test
    void testLevelBoxNotNull() throws InterruptedException {
        Platform.runLater(() -> {
            VBox levelBox = menuLevel.getLevelBox();
            assertNotNull(levelBox, "La VBox levelBox ne doit pas être null.");
            assertFalse(levelBox.getChildren().isEmpty(), "La VBox levelBox doit contenir des éléments.");
        });
        waitForRunLater();
    }

    /**
     * Test pour s'assurer que les boutons de niveaux aléatoires sont bien initialisés.
     */
    @Test
    void testLevelButtonsNotNull() throws InterruptedException {
        Platform.runLater(() -> {
            Button[] levelButtons = menuLevel.getLevelButtons();
            assertNotNull(levelButtons, "Les boutons de niveaux ne doivent pas être null.");
            assertEquals(10, levelButtons.length, "Il doit y avoir exactement 10 boutons pour les niveaux aléatoires.");
            for (Button btn : levelButtons) {
                assertNotNull(btn, "Chaque bouton de niveau doit être initialisé.");
            }
        });
        waitForRunLater();
    }

    /**
     * Test pour vérifier que les boutons des niveaux spécifiques (lus depuis un fichier)
     * sont bien initialisés.
     */
    @Test
    void testSpecificLevelButtonsNotNull() throws InterruptedException {
        Platform.runLater(() -> {
            Button[] specificLevelButtons = menuLevel.getSpecificLevelButtons();
            assertNotNull(specificLevelButtons, "Les boutons de niveaux spécifiques ne doivent pas être null.");
            assertEquals(10, specificLevelButtons.length, "Il doit y avoir exactement 10 boutons pour les niveaux spécifiques.");
            for (Button btn : specificLevelButtons) {
                assertNotNull(btn, "Chaque bouton de niveau spécifique doit être initialisé.");
            }
        });
        waitForRunLater();
    }

    /**
     * Test pour s'assurer que le bouton "Retour au menu" est bien initialisé
     * et que son texte est correct.
     */
    @Test
    void testBtnRetourNotNull() throws InterruptedException {
        Platform.runLater(() -> {
            Button btnRetour = menuLevel.getBtnRetour();
            assertNotNull(btnRetour, "Le bouton de retour ne doit pas être null.");
            assertEquals("Retour au menu", btnRetour.getText(), "Le texte du bouton de retour est incorrect.");
        });
        waitForRunLater();
    }

    /**
     * Test pour vérifier que le bouton d'éditeur de niveau est visible 
     * lorsque la variable `showLevelEditorBtn` est activée.
     */
    @Test
    void testBtnEditorLevelVisibleWhenEnabled() throws InterruptedException {
        Platform.runLater(() -> {
            menuLevel.setShowEditorLevel(true); // Activer le bouton d'éditeur
            Button btnEditor = menuLevel.getBtnEditeur(); // Récupérer le bouton d'éditeur dans le même thread
            assertNotNull(btnEditor, "Le bouton d'éditeur doit être visible lorsque `showLevelEditorBtn` est activé.");
            assertEquals("Personelle", btnEditor.getText(), "Le texte du bouton d'éditeur est incorrect.");
        });
        waitForRunLater();
    }

    /**
     * Test pour vérifier que le bouton d'éditeur de niveau est absent
     * lorsque la variable `showLevelEditorBtn` est désactivée.
     */
    @Test
    void testBtnEditorLevelNotVisibleWhenDisabled() throws InterruptedException {
        Platform.runLater(() -> {
            menuLevel.setShowEditorLevel(false); // Désactiver le bouton d'éditeur
            assertNull(menuLevel.getBtnEditeur(), "Le bouton d'éditeur ne doit pas exister lorsque `showLevelEditorBtn` est désactivé.");
        });
        waitForRunLater();
    }

    /**
     * Test pour s'assurer que les méthodes `setShowEditorLevel` et `getShowEditorLevel`
     * fonctionnent correctement pour activer ou désactiver le bouton.
     */
    @Test
    void testGetShowEditorLevel() throws InterruptedException {
        Platform.runLater(() -> {
            menuLevel.setShowEditorLevel(true);
            assertTrue(menuLevel.getShowEditorLevel(), "`getShowEditorLevel` doit retourner `true` lorsque le bouton est activé.");

            menuLevel.setShowEditorLevel(false);
            assertFalse(menuLevel.getShowEditorLevel(), "`getShowEditorLevel` doit retourner `false` lorsque le bouton est désactivé.");
        });
        waitForRunLater();
    }
}
