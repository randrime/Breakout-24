package main.java.org.openjfx;

// import javafx.animation.KeyFrame;
// import javafx.animation.Timeline;
// import javafx.scene.Scene;
// import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
// import javafx.util.Duration;

public class Raquette {
    
    private int racketWidth ;
    private int racketHeight ;
    // private int racketSpeed ;
    // private boolean spacePressed ;
    // private boolean dashInUse ;
    // private boolean dashCooldown ;
    // private boolean dashCooldownaux ;
    private Color racketColor ;
    // private int racketDash ;
    // private boolean leftPressed ;
    // private boolean rightPressed ;

    public Raquette(){
        this.racketWidth = 50;
        this.racketHeight = 20;
    //     this.racketSpeed = 3;
    //     this.spacePressed = false;
    //     this.dashInUse = false;
    //     this.dashCooldown = false;
    //     this.dashCooldownaux = false;
        this.racketColor = Color.BLUE;
    //     this.racketDash = 3;
    //     this.leftPressed = false;
    //     this.rightPressed = false;
    }

    public Color getRacketColor(){ return racketColor ; }
    public int getRacketWidth(){ return racketWidth ;}
    public int getRacketHeight(){ return racketHeight ;}

    // public void handleRacketMovement() {
    //     if (leftPressed) {
    //         racketXPos -= racketSpeed; // Déplacement fluide vers la gauche
    //         if (racketXPos - racketWidth / 2 < 0) {
    //             racketXPos = racketWidth / 2; // Limite à gauche
    //         }
    //     }
    //     if (rightPressed) {
    //         racketXPos += racketSpeed; // Déplacement fluide vers la droite
    //         if (racketXPos + racketWidth / 2 > getWidth()) {
    //             racketXPos = getWidth() - racketWidth / 2; // Limite à droite
    //         }
    //     }
    //     if (spacePressed) {
    //         if (racketDash>0) {
    //             if(!dashInUse && !dashCooldown) {
    //                 spacePressed = false;
    //                 dashInUse = true;
    //                 racketDash--;
    //                 racketSpeed+=3;
    //                 racketColor = Color.GREEN;
    //                 Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(5), event -> {
    //                     racketSpeed -= 3;  // Rétablir la vitesse normale après 5 secondes
    //                     racketColor = Color.BLUE;
    //                     dashInUse = false;
    //                     dashCooldown = true;
    //                     dashCooldownaux = true;
    //                 }));
    //                 timeline.setCycleCount(1);  // On l'exécute une seule fois après 5 secondes
    //                 timeline.play();
    //             }
    //         }
    //     }
    //     if (dashCooldown) {
    //         if(dashCooldownaux) {
    //             dashCooldownaux = false;
    //             racketColor = Color.RED;
    //             Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(15), event -> {
    //                 dashCooldown = false;
    //                 racketColor = Color.BLUE;
    //             }));
    //             timeline.setCycleCount(1);  // On l'exécute une seule fois après 5 secondes
    //             timeline.play();
    //         }
    //     }
    // }

    // // Détecter les touches pressées
    // Scene scene = new Scene(new StackPane(canvas));
    // public void isPress(){
    //     scene.setOnKeyPressed(e -> {
    //         switch (e.getCode()) {
    //             case LEFT:
    //                 leftPressed = true;  // La touche gauche est maintenue
    //                 break;
    //             case RIGHT:
    //                 rightPressed = true; // La touche droite est maintenue
    //                 break;
    //             case SPACE:
    //                 spacePressed = true; // La touche espace est maintenue
    //                 break;
    //             default:
    //                 break;
    //         }
    //     });
    
    //     scene.setOnKeyReleased(e -> {
    //         switch (e.getCode()) {
    //             case LEFT:
    //                 leftPressed = false; // La touche gauche est relâchée
    //                 break;
    //             case RIGHT:
    //                 rightPressed = false; // La touche droite est relâchée
    //                 break;
    //             case SPACE:
    //                 spacePressed = false; // La touche espace est relâchée
    //             default:
    //                 break;
    //         }
    //     });       
    // }
                     





}
