package org.openjfx;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import javafx.scene.control.Button;
import javafx.application.Platform;

import static org.junit.jupiter.api.Assertions.*;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class TestEditeur {
    private EditeurNiveau editeur;

    @BeforeEach
    void setUp() {
        editeur = new EditeurNiveau();
    }

    @Test
    void testSaveLevelFichier() {
        // Simuler une grille avec différents types
        int[][] simulatedGrid = {
            {0, 1, 2, 3, 4, 0, 1, 2, 3, 4, 0, 1},
            {1, 2, 3, 4, 0, 1, 2, 3, 4, 0, 1, 2},
            {2, 3, 4, 0, 1, 2, 3, 4, 0, 1, 2, 3},
            {3, 4, 0, 1, 2, 3, 4, 0, 1, 2, 3, 4},
            {4, 0, 1, 2, 3, 4, 0, 1, 2, 3, 4, 0}
        };

        // Injecter la grille simulée dans l'éditeur
        for (int i = 0; i < simulatedGrid.length; i++) {
            for (int j = 0; j < simulatedGrid[i].length; j++) {
                editeur.grid[i][j] = simulatedGrid[i][j]; // Set the values in the grid
            }
        }
        

        // Sauvegarder la grille dans un fichier
        editeur.saveLevelFichier("niveaux20.txt");

        // Vérifier le contenu du fichier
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
        }
        finally{
            file.delete();
        }
    }

    /*@Test
    void testUpdateButtonStyle() {
        // Create a latch to wait for JavaFX thread execution
        final boolean[] testPassed = {true}; // seul facon pour pouvoir modifier une valeur dans le catch 

        // Run the JavaFX-dependent test logic on the JavaFX application thread
        Platform.startup(() -> {
            try {
                Button testButton = new Button();

                // Test for each type and verify the button's style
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

                // Test invalid type
                editeur.updateButtonStyle(testButton, 99); // Invalid type
                assertEquals("", testButton.getStyle());
            } catch (AssertionError e) {
                testPassed[0] = false; // Capture assertion failure
                throw e;
            } finally {
                Platform.exit(); // Close the JavaFX runtime
            }
        });

        // Verify if the test passed
        assertTrue(testPassed[0], "Test failed due to JavaFX initialization error.");
    }*/
}
