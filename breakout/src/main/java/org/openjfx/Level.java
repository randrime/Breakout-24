package main.java.org.openjfx;

public class Level {

    private int brickRows ; // d : je retire final pr varier les levels
    private final int brickCols ;
    private Bricks[][] bricks ;
    private int difficulté ;

    public Level(){
        this.brickCols = 12 ;
        this.brickRows = 5;
        this.bricks = new Bricks[brickRows][brickCols] ;
        this.difficulté = difficulté() ;
    }

    private int difficulté(){
        return (int)((Math.random()*5)+1) ;
    }

    private void easyLevel(){
        brickRows = (double)(Math.random()*10)+1;
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                int temp = (int)(Math.random()*3) ;
                if(temp!=0){
                    bricks[i][j].exist = true;
                }   
            }
        }
    }

    private void hardLevel(int d){
        brickRows = 12 ;
        bricks[i][j].exist = true;
        switch (d) {
            case 3:
                for (int i = 0; i < brickRows; i++) {
                    for (int j = 0; j < brickCols; j++) {
                        int temp = (int)(Math.random()*2) ;
                        if(temp!=0){
                            bricks[i][j].resistance = 0 ;
                        } else{
                            bricks[i][j].resistance = 1 ;
                        }
                    }
                }
                break;
            case 4:
                for (int i = 0; i < brickRows; i++) {
                    for (int j = 0; j < brickCols; j++) {
                        int temp = (int)(Math.random()*10) ;
                        if(temp<=3){
                            bricks[i][j].resistance = 0 ;
                        } else if (temps<=6){
                            bricks[i][j].resistance = 1 ;
                        } else {
                            bricks[i][j].resistance = 2 ;
                        }
                    }
                }
                break;
            case 5:
            for (int i = 0; i < brickRows; i++) {
                for (int j = 0; j < brickCols; j++) {
                    int temp = (int)(Math.random()*10) ;
                    if(temp==0){
                        bricks[i][j].resistance = 0 ;
                    } else if (temps<=4){
                        bricks[i][j].resistance = 1 ;
                    } else {
                        bricks[i][j].resistance = 2 ;
                    }
                }
            }
                break;
            default:
                break;
        }
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                int temp = (int)(Math.random()*3) ;
                if(temp!=0){
                    bricks[i][j].exist = true;
                }   
            }
        }
    }

    private void level(){
        switch (difficulté) {
            case 1:
                easyLevel();
                break;
            case 2:
                for (int i = 0; i < brickRows; i++) {
                    for (int j = 0; j < brickCols; j++) {
                        bricks[i][j].exist = true;
                        bricks[i][j] = new Bricks(Color.WHITE, 0);
                    }
                }
            default:
                hardLevel(difficulté);
                break;
        }
    }

    
}
