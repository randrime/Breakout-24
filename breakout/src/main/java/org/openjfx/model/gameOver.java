package org.openjfx.model;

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

public class gameOver extends VBox{
    private Stage stage;
    private VBox GOBox;
    //private Button restartButton;
    private Button menuButton;

    public gameOver(){
        setAlignment(Pos.CENTER);
        setSpacing(20);
    }

    public void showGameOver(int score, /*Runnable restart,*/ Runnable Menu){
        GOBox = new VBox(20);
        GOBox.setAlignment(Pos.CENTER);
        GOBox.getChildren().clear();

        Label titleLabel = new Label("Game Over");
        titleLabel.setStyle("-fx-font-size: 36; -fx-font-weight: bold;");

        Text scoreText = new Text("Score: " + score);
        scoreText.setFont(Font.font("Arial", 20));

        //restartButton = new Button("Restart");
        //restartButton.setOnAction(event -> restart.run());


        menuButton = new Button("Main Page");
        menuButton.setOnAction(event -> Menu.run());
        
        getChildren().addAll(titleLabel,scoreText,/*restartButton,*/menuButton);

         // Ajouter un background à la VBox
        Image backgroundImage = new Image("https://static.vecteezy.com/ti/vecteur-libre/p2/7233624-brique-noir-mur-texture-fond-brique-sombre-motif-bloc-pierre-structure-toile-de-fond-mur-brique-sombre-modele-realiste-abstrait-moderne-fond-d-ecran-conception-illustrationle-vectoriel.jpg");
        // Pas encore réussi à mettre une image en local -> à voir
        BackgroundImage bgImage = new BackgroundImage(backgroundImage, null, null, null,
                new BackgroundSize(100, 100, true, true, false, true)); // Le dernier paramètre active le cover de la VBox
        Background bgMenu = new Background(bgImage);
        this.setBackground(bgMenu);

        // Modifications du label
        titleLabel.setStyle("-fx-font-size: 100;");
        titleLabel.getStyleClass().add("titre-menu");
        GOBox.setMargin(titleLabel, new Insets(-200, 0, 0, 0)); // Réhausse le titre

        // Modifications des boutons
        //restartButton.getStyleClass().add("arcade-button");
        menuButton.getStyleClass().add("arcade-button");

        // Modification du scores:
        scoreText.getStyleClass().add("score");


        Scene scene = new Scene(GOBox, 1024, 768);
        stage.setScene(scene);
        stage.setTitle("Game Over");

    } 

    public void setStage(Stage stage){
        this.stage = stage;
    }

    public Stage getStage(){
        return this.stage;
    }

}
