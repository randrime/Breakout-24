package org.openjfx;
import org.openjfx.controller.LectureNiveaux;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class TestLectureNiveaux {

    @Test
    void testLireFichier() throws IOException {
        // Création d'un fichier temporaire pour le test
        Path tempFile = Files.createTempFile("testNiveaux", ".txt");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile.toFile()))) {
            writer.write("012345678901\n");
            writer.write("123456789012\n");
            writer.write("234567890123\n");
            writer.write("345678901234\n");
            writer.write("456789012345\n");
        }

        // Appeler la méthode lireFichier
        List<List<Integer>> niveaux = LectureNiveaux.lireFichier(tempFile.toString());

        // Vérifications
        assertEquals(5, niveaux.size(), "Le fichier doit contenir exactement 5 lignes.");

        // Vérifier chaque ligne
        assertArrayEquals(new Integer[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 0, 1}, niveaux.get(0).toArray());
        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 0, 1, 2}, niveaux.get(1).toArray());
        assertArrayEquals(new Integer[]{2, 3, 4, 5, 6, 7, 8, 9, 0, 1, 2, 3}, niveaux.get(2).toArray());
        assertArrayEquals(new Integer[]{3, 4, 5, 6, 7, 8, 9, 0, 1, 2, 3, 4}, niveaux.get(3).toArray());
        assertArrayEquals(new Integer[]{4, 5, 6, 7, 8, 9, 0, 1, 2, 3, 4, 5}, niveaux.get(4).toArray());

        // Supprimer le fichier temporaire après utilisation
        Files.delete(tempFile);
    }

    @Test
    void testLireFichierAvecTropDeLignes() throws IOException {
        // Création d'un fichier temporaire contenant plus de 5 lignes
        Path tempFile = Files.createTempFile("testNiveauxLong", ".txt");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile.toFile()))) {
            writer.write("012345678901\n");
            writer.write("123456789012\n");
            writer.write("234567890123\n");
            writer.write("345678901234\n");
            writer.write("456789012345\n");
            writer.write("567890123456\n"); // Ligne supplémentaire
        }

        // Appeler la méthode lireFichier
        List<List<Integer>> niveaux = LectureNiveaux.lireFichier(tempFile.toString());

        // Vérifier que seulement 5 lignes ont été lues
        assertEquals(5, niveaux.size(), "La méthode doit lire au maximum 5 lignes.");

        // Supprimer le fichier temporaire après utilisation
        Files.delete(tempFile);
    }
}
