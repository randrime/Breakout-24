package org.openjfx;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class GameOver {
    private Scene GOScene;
    private BreakOut breakout;
    
    public GameOver(BreakOut breakout){
        this.breakout = breakout;

        //creating elements to add in the layout
        
        Text gameOverText = new Text("Game Over"); // texte we want to write in the layout
        gameOverText.setFont(Font.font(30));

        Text scoreText = new Text("Score: " + this.breakout.getLevelScore());
        
        Button restarButton = new Button("Restart");
        //restarButton.setOnAction(event ->{this.breakout.restartLevel();
          /*a revoir pour recommenrcer*/                                //this.breakout.showMainFromGO();});   

        //Button mainButton = new Button("Main Page");
        //mainButton.setOnAction(event ->{this.breakout.showMainFromGO();});

        //creating the layout and adding elements

        //VBox layout = new VBox(10,gameOverText, scoreText, restarButton, mainButton); // to create a vertical box 
        
        //layout.setAlignment(Pos.CENTER); // pos of the vertical box in the center

        //this.GOScene = new Scene(layout, this.breakout.getWidth(), this.breakout.getHeight());
    }

    public void show(){
        this.breakout.setScene(GOScene);
    }

}
