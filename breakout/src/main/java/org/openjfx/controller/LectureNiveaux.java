package org.openjfx.controller;

import java.io.*;
import java.util.*;

/**
 * Classe qui permet de lire les niveaux depuis un fichier
 */
public class LectureNiveaux {
    
    /**
     * Constructeur de la classe LectureNiveaux (vide)
     */
    public LectureNiveaux() {}

    /**
     * Fonction qui lit les niveaux depuis un fichier
     * @param nomFichier Le nom du fichier
     * @return {code niveaux} La liste des niveaux
     * @throws IOException Si une erreur survient lors de la lecture du fichier
     */
    public static List<List<Integer>> lireFichier(String nomFichier) throws IOException {
        List<List<Integer>> niveaux = new ArrayList<>();
        int maxLignes = 5;
        int maxColonnes = 12;
    
        try (BufferedReader br = new BufferedReader(new FileReader(nomFichier))) {
            String ligneBrique;
            int ligneCount = 0;
    
            while ((ligneBrique = br.readLine()) != null && ligneCount < maxLignes) {
                ligneBrique = ligneBrique.length() > maxColonnes ? ligneBrique.substring(0, maxColonnes) : ligneBrique;
                List<Integer> ligne = new ArrayList<>();
                for (char c : ligneBrique.toCharArray()) {
                    ligne.add(Character.getNumericValue(c));
                }
                niveaux.add(ligne);
                ligneCount++;
            }
        } catch (FileNotFoundException e) {
            System.err.println("Erreur : Fichier non trouvé - " + nomFichier);
            throw e;
        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture du fichier");
            throw e;
        }
        return niveaux;
    }

    /**
     * Fonction qui vérifie si le fichier de niveaux existe
     * @return {@code true} si le fichier existe, {@code false} sinon
     */
    public static boolean fileCheck(){
        String file = "src/main/resources/org/openjfx/fichierNiveaux/niveaux20.txt";
        File filecheck = new File(file);
        return filecheck.exists();
    }
}
