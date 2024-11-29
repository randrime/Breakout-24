package org.openjfx;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.control.Label;

public class gameOver extends VBox{
    private Stage stage;
    private VBox GOBox;
    private Button restartButton;
    private Button menuButton;

    public gameOver(){
        setAlignment(Pos.CENTER);
        setSpacing(20);
    }

    public void showGameOver(int score, Runnable restart, Runnable Menu){
        GOBox = new VBox(20);
        GOBox.setAlignment(Pos.CENTER);
        GOBox.getChildren().clear();

        Label titleLabel = new Label("Game Over");
        titleLabel.setStyle("-fx-font-size: 36; -fx-font-weight: bold;");

        Text scoreText = new Text("Score: " + score);
        scoreText.setFont(Font.font("Arial", 20));

        restartButton = new Button("Restart");
        /*restartButton.setOnAction(event -> restart.run());*/

        menuButton = new Button("Main Page");
        menuButton.setOnAction(event -> Menu.run());
        
        getChildren().addAll(titleLabel,scoreText,restartButton,menuButton);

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
