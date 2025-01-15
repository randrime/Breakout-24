package org.openjfx;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javafx.application.Platform;
import javafx.scene.control.Button;

import static org.junit.jupiter.api.Assertions.*;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class TestEditeur {
    private EditeurNiveau editeur;

    @BeforeAll
    static void initJavaFX() {
        JavaFXInitializer.init();
    }

    @BeforeEach
    void setUp() {
        editeur = new EditeurNiveau();
    }

    @Test
    void testSaveLevelFichier() {
        int[][] simulatedGrid = {
            {0, 1, 2, 3, 4, 0, 1, 2, 3, 4, 0, 1},
            {1, 2, 3, 4, 0, 1, 2, 3, 4, 0, 1, 2},
            {2, 3, 4, 0, 1, 2, 3, 4, 0, 1, 2, 3},
            {3, 4, 0, 1, 2, 3, 4, 0, 1, 2, 3, 4},
            {4, 0, 1, 2, 3, 4, 0, 1, 2, 3, 4, 0}
        };

        for (int i = 0; i < simulatedGrid.length; i++) {
            for (int j = 0; j < simulatedGrid[i].length; j++) {
                editeur.grid[i][j] = simulatedGrid[i][j];
            }
        }

        editeur.saveLevelFichier("niveaux20.txt");

        File file = new File("niveaux20.txt");
        assertTrue(file.exists(), "Le fichier n'a pas été créé.");

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            int row = 0;
            String line;
            while ((line = reader.readLine()) != null) {
                String[] cells = line.split("");
                for (int col = 0; col < cells.length; col++) {
                    assertEquals(simulatedGrid[row][col], Integer.parseInt(cells[col]),
                        "Valeur incorrecte dans le fichier à la position (" + row + ", " + col + ")");
                }
                row++;
            }
        } catch (IOException e) {
            fail("Erreur lors de la lecture du fichier : " + e.getMessage());
        } finally {
            file.delete();
        }
    }

    /*@Test
    void testUpdateButtonStyle() {
        Button testButton = new Button();

        Platform.runLater(() -> {
            editeur.updateButtonStyle(testButton, 0);
            assertEquals("-fx-background-color: white;", testButton.getStyle());

            editeur.updateButtonStyle(testButton, 1);
            assertEquals("-fx-background-color: blue;", testButton.getStyle());

            editeur.updateButtonStyle(testButton, 2);
            assertEquals("-fx-background-color: violet;", testButton.getStyle());

            editeur.updateButtonStyle(testButton, 3);
            assertEquals("-fx-background-color: red;", testButton.getStyle());

            editeur.updateButtonStyle(testButton, 4);
            assertEquals("-fx-background-color: red;", testButton.getStyle());

            editeur.updateButtonStyle(testButton, 99);
            assertEquals("", testButton.getStyle());
        });

        // Verify if the test passed
        assertTrue(testPassed[0], "Test failed due to JavaFX initialization error.");
    }*/
}
