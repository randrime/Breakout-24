package org.openjfx.model;

import java.io.IOException;
import java.util.List;

import org.openjfx.BreakOut;
import org.openjfx.controller.BackgroundMusic;
import org.openjfx.controller.LectureNiveaux;

/**
 * Classe qui représente un niveau du jeu
 */
public class Level {
    /** Le nombre de lignes de briques */
    private int brickRows ;
    /** Le nombre de colonnes de briques */
    private final int brickCols ;
    /** Les briques du niveau */
    private Bricks[][] bricks ;
    /** Les balles en stock */
    private Ball[] stockBall;
    /** Le nombre de balles en stock pour le niveau */
    private int ballEnStock;
    /** La raquette du niveau actuel */
    private Racket racket;
    private Ball balle;
    /** Le score actuel */
    private Score score;
    /** Le niveau actuel */
    private int currentLevel;
    private BackgroundMusic bgMusic;
    
    /**
     * Constructeur de la classe Level
     */
    public Level(BackgroundMusic bgMusic){
        this.bgMusic = bgMusic;
        this.balle = new Ball(this, bgMusic) ;
        this.racket = new Racket();
        this.brickCols = 12;
        this.brickRows = 5;
        this.bricks = new Bricks[brickRows][brickCols];
        setTab(currentLevel);
        this.score = new Score() ;
        this.currentLevel = 1;
        this.ballEnStock = 0;
    }
                 
    
    /**
     * Initialise le tableau de briques en fonction du niveau actuel
     * @param lvl Le niveau actuel
     */  
    public void setTab(int lvl) {
        if(lvl<=10){
            this.currentLevel = lvl;
            setTabLevelAleatoire(lvl);
        }
        else{
            if(lvl==20) {setTabLevelFichier(lvl);}
            else {
                int levelActuelle = lvl-10;
                this.currentLevel = levelActuelle;
                setTabLevelFichier(levelActuelle);
            }
        }
    }

    /**
     * Génère un niveau aléatoire avec des briques de résistance 1, 2 ou 3 ainsi que des briques bonus au pourcentage d'appariton contrôlé
     * @param lvl le niveau actuel
     */
    public void setTabLevelAleatoire(int lvl){
        int bonus_Count_Ball = (int)(Math.random()*2)+1;
        int bonus_Count_Vitessetaille = (int)(Math.random()*2)+1;
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                int random = (int)(Math.random() * 100);

                if (bonus_Count_Ball > 0 && random < currentLevel * 4 && i != brickRows - 1 && i != brickRows - 2) {
                    this.bricks[i][j] = new Bricks(2);
                    bonus_Count_Ball-=1;
                    this.bricks[i][j].setBonusBall(true);
                }
                    
                else if (bonus_Count_Vitessetaille > 0 && random < currentLevel *4 && i!= brickRows-1 && i!= brickRows-2) {
                    this.bricks[i][j] = new Bricks(2); 
                    bonus_Count_Vitessetaille-=1;
                    this.bricks[i][j].setBonusVitesseTaille(true);
                }
                else if (random < currentLevel * 12) this.bricks[i][j] = new Bricks(2);
                else if (random < currentLevel * 13 + (100 - currentLevel * 13) / 2) this.bricks[i][j] = new Bricks(1);
                else this.bricks[i][j] = new Bricks(0);
            }
        }
        this.stockBall = new Ball[this.countBonusBall()];
    }

    /**
     * Génère un niveau à partir d'un fichier texte
     * @param lvl le niveau actuel
     */
    public void setTabLevelFichier(int lvl){
    String fichier = "src/main/resources/org/openjfx/fichierNiveaux/niveaux"+lvl+".txt";
        try {
            List<List<Integer>> niveau = LectureNiveaux.lireFichier(fichier);
            for (int i = 0; i < brickRows; i++) {
                for (int j = 0; j < brickCols; j++) {
                    this.bricks[i][j] = new Bricks(niveau.get(i).get(j) < 3 ? niveau.get(i).get(j) : 3);
                    switch(niveau.get(i).get(j)) {
                        case 3 : this.bricks[i][j].setBonusBall(true); break;
                        case 4 : this.bricks[i][j].setBonusVitesseTaille(true); break;
                        default : break;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Erreur dans la lecture du fichier");
            e.printStackTrace();
        }
    }

    /**
     * Compte le nombre de briques bonus donnat des balles bonus dans le tableau de briques
     * @return le nombre de balles bonus maximal possible
     */
    public int countBonusBall(){ 
        int count = 0;
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                if (bricks[i][j].getBonusBall() == true) count++;
            }
        }
        return count;
    }

    /**
     * Ajoute une balle au stock de balles
     */
    public void addBallToStock(){
        for (int i=0; i<this.stockBall.length; i++){
            if(this.stockBall[i]== null){
                this.stockBall[i] = new Ball(this, bgMusic);
                this.ballEnStock +=1;
                break;
            }
        }
    }

    /**
     * Enlève une balle du stock de balles
     */
    public void removeBallFromStock(){
        for (int i=0; i<this.stockBall.length; i++){
            if(this.stockBall[i]!= null){
                this.stockBall[i] = null; 
                this.ballEnStock -=1;
                break;
            }
        }
    }

    /**
     * Augmente la vitesse et la taille de la balle lors de la collision avec une brique bonus
     */
    public void addVitesseTaille(){
        this.balle.changeSpeed(0.5); //augmenter de 0.5
        this.balle.changeSize(1); // augmenter de 1
    }  
        
    /**
     * Met à jour les briques, augmente le score et met à jour la difficulté du niveau
     * @param ballXPos la position X de la balle
     * @param ballYPos la position Y de la balle
     */
    public void updateBrick(double ballXPos, double ballYPos){
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                if (bricks[i][j].getExist()) {
                    double brickX = j * (bricks[i][j].getBrickWidth() + 5);
                    double brickY = i * (bricks[i][j].getBrickHeight() + 5);
                    if (ballXPos + balle.getBallSize() >= brickX &&
                    ballXPos <= brickX + bricks[i][j].getBrickWidth() &&
                    ballYPos + balle.getBallSize() >= brickY &&
                    ballYPos <= brickY + bricks[i][j].getBrickHeight()) {
                        bricks[i][j].updateBrick(this);
                        balle.collisionY();
                        score.incrementScore(10, currentLevel);
                        updateCurrentLevelDifficulty();
                    }
                }
            }
        }
    }
    
    /**
     * Vérifie si le niveau est terminé
     * @return {@code true} si le niveau est terminé, {@code false} sinon
     */
    private boolean stageCleared(){
        for(int i =0; i<brickRows; i++){
            for(int j = 0; j<brickCols; j++){
                if(bricks[i][j].getExist()){
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Passe au niveau suivant
     */
    public void nextLevel(){
        if (stageCleared()) {
            currentLevel++;
            racket.resetDashAndCD();
            setTab(currentLevel);
            balle.setNextLevelSpeed();
            balle.changeSize(-0.2);
            BreakOut.resetBallPos();
        } 
    }

    
    /**
     * Met à jour la difficulté du niveau actuel en focntion du score
     * - Diminue la vitesse de la balle et de la raquette tous les 350 points
     * - Diminue la taille de la balle tous les 250 points
     * - Augmente la puissance de la balle tous les 150 points
     */
    public void updateCurrentLevelDifficulty(){
        int currentScore = score.getCurrentScore();
        if (currentScore % 350  == 0) {
            balle.changeSpeed(-0.1);
            racket.changeSpeedRaq(-0.15);
        }
        if (currentScore % 250 == 0) {balle.changeSize(-0.5);}
        if (currentScore % 150 == 0) {balle.changePower(1);}
    }

    /**
     * Réinitialise les paramètres du niveau actuel
     * @param level Le niveau actuel
     */
    public void initializeLevel(int level) {
        this.currentLevel = level;
        setTab(level);
        balle.setNextLevelSpeed();
        balle.changeSize(-0.25);
        BreakOut.resetBallPos();
    }

    /**
     * Retourne le niveau du monde actuel par rapport au level
     * 
     */
    public int worldLevel() {
        if (currentLevel <= 3) {return 1;}
        else if (currentLevel <= 6) {return 2;}
        else if (currentLevel <= 9) {return 3;}
        else if (currentLevel == 10) {return 4;}
        else {return -1;}
    }


    // GETTERS

    /**
     * Retourne la raquette du niveau
     * @return {@code raquette} La raquette du niveau
     */
    public Racket getRaquette(){return this.racket;}
    /**
     * Retourne la balle du niveau
     * @return {@code balle} La balle du niveau
     */
    public Ball getBall(){return this.balle;}

    /**
     * Retourne les briques du niveau
     * @return {@code bricks} Les briques du niveau
     */
    public Bricks[][] getBricks(){return this.bricks;}

    /**
     * Retourne le nombre de colonnes de briques
     * @return {@code brickCols} Le nombre de colonnes de briques
     */
    public int getBricksCols(){return this.brickCols;}

    /**
     * Retourne le nombre de lignes de briques
     * @return {@code brickRows} Le nombre de lignes de briques
     */
    public int getBricksRows(){return this.brickRows;}

    /**
     * Retourne le score du niveau
     * @return {@code score} Le score du niveau
     */
    public Score getScore(){return this.score;}

    /**
     * Retourne le niveau actuel
     * @return {@code currentLevel} Le niveau actuel
     */
    public int getCurrentLevel(){return this.currentLevel;}

    /**
     * Retourne le nombre de balles en stock
     * @return {@code ballEnStock} Le nombre de balles en stock
     */
    public int getStockBall(){return this.ballEnStock;}

    // SETTERS

    /**
     * Modifie le niveau actuel
     * @param i le niveau actuel
     */
    public void setCurrentLevel(int i){this.currentLevel=i;}

}