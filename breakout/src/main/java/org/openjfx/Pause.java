package org.openjfx;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Pause {
    private VBox pauseBox;
    private Button btnResume;
    private Button btnRestart;
    private Button btnMainMenu;

    public Pause(Stage stage, BreakOut game, Scene gameScene) {
        pauseBox = new VBox(20);
        pauseBox.setPadding(new Insets(20));
        pauseBox.setAlignment(Pos.CENTER);

        //titre
        Label pauseLabel = new Label("Pause Menu");
        pauseLabel.setStyle("-fx-font-size: 36;");

        //boutons pour le menu pause
        btnResume = new Button("Resume");
        btnRestart = new Button("Restart Level");
        btnMainMenu = new Button("Main Menu");

        //ajouter les boutons au menu
        pauseBox.getChildren().addAll(pauseLabel, btnResume, btnRestart, btnMainMenu);

        //bouton reprendre
        btnResume.setOnAction(e -> {
            game.gamePaused = false;
            stage.setScene(gameScene); //on reprend la scène actuelle
        });

        //bouton redémarrer
        btnRestart.setOnAction(e -> {
            game.restartCurrentLevel(stage);
        });

        //bouton retourner menu principal
        btnMainMenu.setOnAction(e -> {
            MenuPrincipal menu = new MenuPrincipal();
            Scene menuScene = new Scene(menu.getMenuBox(), game.getWidth(), game.getHeight());
            stage.setScene(menuScene);
        });
    }

    public VBox getPauseBox() {
        return pauseBox;
    }
}
