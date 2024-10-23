package org.openjfx;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class MenuLevel {
    private VBox levelBox ; 
    private Button[] levelButtons ; 
    private Button btnRetour ; 

    public MenuLevel(){
        this.levelBox = new VBox(20); 
        this.levelBox.setPadding(new Insets(20));
        this.levelBox.setAlignment(Pos.CENTER);

        //Créer le titre 
        Label titleLabel = new Label("Séléction de niveaux "); 
        titleLabel.setStyle("-fx-font-size: 24;");

        //Créer une grille pour les boutons de niveaux  
         GridPane gridPane = new GridPane();
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        gridPane.setAlignment(Pos.CENTER);

        this.levelButtons = new  Button[10]; 
        for (int i=0 ; i<10 ; i++){
            this.levelButtons[i]= new Button("Niveau : " + (i+1) ); 
            gridPane.add(levelButtons[i], i % 5, i / 5); // 5 boutons par ligne
        }

        //Bouton retour
        this.btnRetour = new Button("Retour au menu"); 

        //Ajouter les éléments à la boîte principale 
        this.levelBox.getChildren().addAll(titleLabel,gridPane,btnRetour);

    }
       //Accesseurs
    public VBox getLevelBox() {
        return this.levelBox;
    }

    public Button[] getLevelButtons(){
        return this.levelButtons; 
    }

    public Button getBtnRetour(){
        return this.btnRetour; 
    }
}
