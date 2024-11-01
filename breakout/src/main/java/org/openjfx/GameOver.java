package org.openjfx;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class GameOver {
    private Stage GOStage;
    private BreakOut breakout;
    
    public GameOver(BreakOut breakout){
        this.breakout = breakout;
        this.GOStage = new Stage(); //new window

        this.GOStage.initModality(Modality.APPLICATION_MODAL); //to stop interaction with everuthing not related with the game over screen
        this.GOStage.setTitle("Game Over");// title of the new window

        //creating elements to add in the layout
        
        Text gameOverText = new Text("Game Over"); // texte we want to write in the layout
        gameOverText.setFont(Font.font(30));

        Text scoreText = new Text("Score: " + this.breakout.getLevelScore());
        
        Button restarButton = new Button("Restart");
        restarButton.setOnAction(event ->{this.breakout.restartLevel();
                                      this.GOStage.close();});   

        Button mainButton = new Button("Main Page");
        mainButton.setOnAction(event ->{this.breakout.showMainFromGO(GOStage);
                                    this.GOStage.close();});

        //creating the layout and adding elements

        VBox layout = new VBox(10,gameOverText, scoreText, restarButton, mainButton); // to create a vertical box 
        layout.setAlignment(Pos.CENTER); // pos of the vertical box in the center

        Scene scene = new Scene(layout,this.breakout.getWidth(),this.breakout.getHeight());
        this.GOStage.setScene(scene);

    }

    public void callWindow(){
        this.GOStage.show();
    }

}
