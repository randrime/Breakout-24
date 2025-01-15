package org.openjfx.view;

import org.openjfx.BreakOut;
import org.openjfx.controller.BackgroundMusic;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 * Classe responsable de l'affichage de l'écran de fin de partie
 */
public class gameOver extends VBox{
    /** Scène de jeu */
    private Stage stage;
    /** Canvas de dessin */
    private VBox GOBox;
    /** Bouton de retour au menu */
    private Button menuButton;
    /** Bouton de restart */
    private Button restartButton ;

    /**
     * Constructeur de la classe
     */
    public gameOver(){
        setAlignment(Pos.CENTER);
        setSpacing(20);
    }

    /**
     * Affiche l'écran de fin de partie
     * @param score Score du joueur
     * @param Menu Runnable pour retourner au menu
     */
    public void showGameOver(BackgroundMusic bgMusic, int score, /*Runnable restart,*/ Runnable Menu, BreakOut bk){
        getChildren().clear();
        GOBox = new VBox(20);
        GOBox.setAlignment(Pos.CENTER);
        GOBox.getChildren().clear();
        Label titleLabel = new Label("Game Over");
        titleLabel.setStyle("-fx-font-size: 36; -fx-font-weight: bold;");
        Text scoreText = new Text("Score: " + score);
        scoreText.setFont(Font.font("Arial", 20));
        restartButton = new Button("Restart");
        restartButton.setOnAction(event -> bk.startGame(stage, bk.getLevel().getCurrentLevel()));
        menuButton = new Button("Retour au menu");
        menuButton.setOnAction(event -> {
            bgMusic.playSoundEffect("button");
            Menu.run();
        });
        getChildren().addAll(titleLabel,scoreText,restartButton,menuButton);
        Image backgroundImage = new Image("https://static.vecteezy.com/ti/vecteur-libre/p2/7233624-brique-noir-mur-texture-fond-brique-sombre-motif-bloc-pierre-structure-toile-de-fond-mur-brique-sombre-modele-realiste-abstrait-moderne-fond-d-ecran-conception-illustrationle-vectoriel.jpg");
        BackgroundImage bgImage = new BackgroundImage(backgroundImage, null, null, null, new BackgroundSize(100, 100, true, true, false, true));
        Background bgMenu = new Background(bgImage);
        this.setBackground(bgMenu);
        titleLabel.setStyle("-fx-font-size: 100;");
        titleLabel.getStyleClass().add("titre-menu");
        VBox.setMargin(titleLabel, new Insets(-200, 0, 0, 0));
        restartButton.getStyleClass().add("arcade-button");
        menuButton.getStyleClass().add("arcade-button");
        scoreText.getStyleClass().add("score");
        Scene scene = new Scene(GOBox, 1024, 768);
        stage.setScene(scene);
        stage.setTitle("Game Over");
    } 

    // GETTERS

    /**
     * Getter pour la scène de jeu
     * @return {@code stage} La scène de jeu
     */
    public Stage getStage(){return this.stage;}

    // SETTERS

    /**
     * Setter pour la scène de jeu
     * @param stage La scène de jeu
     */
    public void setStage(Stage stage){this.stage = stage;}


}
