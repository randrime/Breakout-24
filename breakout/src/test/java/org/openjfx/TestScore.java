import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.File;
import static org.junit.jupiter.api.Assertions.*;
import org.openjfx.Score;

public class TestScore {

    private Score score;
    private final String HIGHSCORE_FILE = "tempTestDir/highscore.txt"; // Chemin du fichier highscore

    @BeforeEach
    public void setUp() {
        // Créer le répertoire temporaire pour les tests
        File tempDir = new File("tempTestDir");
        if (!tempDir.exists()) {
            tempDir.mkdir();
        }

        // Définir un chemin de fichier pour le fichier highscore
        System.setProperty("HIGHSCORE_FILE", HIGHSCORE_FILE);

        // Supprimer les fichiers existants avant les tests
        File file = new File(HIGHSCORE_FILE);
        if (file.exists()) {
            file.delete();
        }

        // Créer une nouvelle instance de Score pour chaque test
        score = new Score(HIGHSCORE_FILE);
    }

    @Test
    public void testInitialScore() {
        assertEquals(0, score.getCurrentScore(), "Le score initial devrait être 0.");
    }

    @Test
    public void testInitialHighScores() {
        for (int i = 0; i < 10; i++) {
            assertEquals(0, score.getHighScore(i + 1), "Le high score pour le niveau " + (i + 1) + " devrait être 0 initialement.");
        }
    }

    @Test
    public void testIncrementScoreAndUpdateHighScore() {
        score.incrementScore(100, 1); // Incrémente de 100 pour le niveau 1
        assertEquals(100, score.getCurrentScore(), "Le score actuel devrait être mis à jour correctement.");
        assertEquals(100, score.getHighScore(1), "Le high score pour le niveau 1 devrait être 100 après l'incrémentation.");
        
        score.incrementScore(50, 1);  
        assertEquals(150, score.getCurrentScore(), "Le score actuel devrait augmenter avec l'incrément.");
        assertEquals(150, score.getHighScore(1), "Le high score pour le niveau 1 devrait être mis à jour à 150.");
    }

    /*@Test
    public void testSaveHighScore() {
        // Incrémenter les scores pour plusieurs niveaux
        score.incrementScore(250, 1);
        score.incrementScore(350, 2);  
        score.incrementScore(450, 3);  

        // Sauvegarder les scores dans le fichier
        score.saveHighScore();  
        // Charger à nouveau l'objet Score
        score = new Score(HIGHSCORE_FILE);

        // Vérifier les high scores après chargement
        assertEquals(250, score.getHighScore(1), "Le high score pour le niveau 1 devrait être 250 après la sauvegarde.");
        assertEquals(350, score.getHighScore(2), "Le high score pour le niveau 2 devrait être 350 après la sauvegarde.");
        assertEquals(450, score.getHighScore(3), "Le high score pour le niveau 3 devrait être 450 après la sauvegarde.");
    }*/

    /*@Test
    public void testLoadHighScore() {
        // Incrémenter les scores pour plusieurs niveaux
        score.incrementScore(1000, 1);
        score.incrementScore(2000, 2);
        score.incrementScore(3000, 3);
        score.incrementScore(4000, 4);

        score.incrementScore(200, 5);

        // Sauvegarder les scores
        score.saveHighScore();

        // Recharger l'objet Score et vérifier si les scores sont bien chargés
        score = new Score(HIGHSCORE_FILE);

        // Vérification des high scores après chargement
        assertEquals(1000, score.getHighScore(1), "Le high score pour le niveau 1 devrait être 1000 après le rechargement.");
        assertEquals(2000, score.getHighScore(2), "Le high score pour le niveau 2 devrait être 2000 après le rechargement.");
        assertEquals(3000, score.getHighScore(3), "Le high score pour le niveau 3 devrait être 3000 après le rechargement.");
        assertEquals(4000, score.getHighScore(4), "Le high score pour le niveau 4 devrait être 4000 après le rechargement.");
        assertEquals(200, score.getHighScore(5), "Le high score pour le niveau 5 devrait être 200 après le rechargement.");
    }*/

    /*@Test
    public void testGetAllHighScores() {
        score.incrementScore(120, 1);
        score.incrementScore(250, 2);
        score.incrementScore(320, 3);

        int[] allScores = score.getAllHighScores();
        
        assertNotNull(allScores, "Le tableau des high scores ne devrait pas être null.");
        assertEquals(120, allScores[0], "Le high score pour le niveau 1 devrait être 120.");
        assertEquals(250, allScores[1], "Le high score pour le niveau 2 devrait être 250.");
        assertEquals(320, allScores[2], "Le high score pour le niveau 3 devrait être 320.");
        
        // Sauvegarder les scores et charger à nouveau
        score.saveHighScore(); 
        score = new Score(HIGHSCORE_FILE); 

        // Vérification des high scores après le rechargement
        assertEquals(120, score.getHighScore(1), "Le high score pour le niveau 1 devrait être rechargé correctement.");
        assertEquals(250, score.getHighScore(2), "Le high score pour le niveau 2 devrait être rechargé correctement.");
        assertEquals(320, score.getHighScore(3), "Le high score pour le niveau 3 devrait être rechargé correctement.");
    }*/
}
