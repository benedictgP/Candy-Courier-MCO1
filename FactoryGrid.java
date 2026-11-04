import java.util.Random;

public class FactoryGrid{
    private String[] candySymbols = {"Co", "L", "G", "M", "Pa", "Ca", "Y", "Po"};
    private Random rand = new Random();

    public String spawnCandy(String number){
        // chance to spawn candy
        int chance = rand.nextInt(5);
        if(chance == 0){
            // spawn a candy
            return candySymbols[rand.nextInt(candySymbols.length)];
        }
        //return the number if no candy is spawned
        return number;
    }

    public void drawTile(String number){
        String symbol = spawnCandy(number);

        if(symbol.length() == 1){
            System.out.print(symbol + "  ");
        }else{
            System.out.print(symbol + " ");
        }
    }

    public void drawFactoryGrid(int currentRank){

        // draw the factory grid
        // let r be rows, c be columns
        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                if(r <= 5 && c <= 5){
                    drawTile("0");
                }else if(r <= 6 && c <= 6){
                    if(currentRank >= 1)
                        drawTile("1");
                    else
                        System.out.print("X  ");
                }else if(r <= 7 && c <= 7){
                    if(currentRank >= 2)
                        drawTile("2");
                    else
                        System.out.print("X  ");
                }else if(r <= 8 && c <= 8){
                    if(currentRank >= 3)
                        drawTile("3");
                    else
                        System.out.print("X  ");
                }else if(r <= 9 && c <= 9){
                    if(currentRank >= 4)
                        drawTile("4");
                    else
                        System.out.print("X  ");
                }
            }
            System.out.println();
            System.out.println();
        }
    }
}