package org.openjfx.controller;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LectureNiveaux {
    
    //retourne un tableau de tableau qui contient les valeurs relier au briques
    public static List<List<Integer>> lireFichier(String nomFichier) throws IOException {
        List<List<Integer>> niveaux = new ArrayList<>();
        int maxLignes = 5;  // Limite des lignes
        int maxColonnes = 12; // Limite des colonnes
    
        try (BufferedReader br = new BufferedReader(new FileReader(nomFichier))) {
            String ligneBrique; // stocker une ligne de valeur
            int ligneCount = 0; // pour limiter a la ligne 5 et ne plus continuer sur les lignes vides pour ne pas avoir des erreurs
    
            while ((ligneBrique = br.readLine()) != null && ligneCount < maxLignes) {
                // Troncature à maxColonnes si nécessaire
                ligneBrique = ligneBrique.length() > maxColonnes ? ligneBrique.substring(0, maxColonnes) : ligneBrique;
    
                // Conversion de la ligne en une liste d'entiers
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
}
