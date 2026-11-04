import java.util.Random;

public class FactoryGrid{
    private String[] candySymbols;
    private String[][] candies = new String[10][10];
    private Random rand = new Random();

    public FactoryGrid(String[] candySymbols){
        this.candySymbols = candySymbols;
    }

    public void spawnCandy(){
        // chance to spawn candy
        int row = rand.nextInt(5);
        int col = rand.nextInt(5);

        //if tile is empty, spawn a candy
        if(candies[row][col] == null){
            candies[row][col] = candySymbols[rand.nextInt(candySymbols.length)];
        }
    }

    //print the each tile, checks if there is a candy already or not
    public void drawTile(String number, int row, int col){
        String symbol = number;

        //if there is a candy in the tile, assign the candy to the symbol
        if(candies[row][col] != null){
            symbol = candies[row][col];
        }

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
                    drawTile("0", r, c);
                }else if(r <= 6 && c <= 6){
                    if(currentRank >= 1)
                        drawTile("1", r, c);
                    else
                        System.out.print("X  ");
                }else if(r <= 7 && c <= 7){
                    if(currentRank >= 2)
                        drawTile("2", r, c);
                    else
                        System.out.print("X  ");
                }else if(r <= 8 && c <= 8){
                    if(currentRank >= 3)
                        drawTile("3", r, c);
                    else
                        System.out.print("X  ");
                }else if(r <= 9 && c <= 9){
                    if(currentRank >= 4)
                        drawTile("4", r, c);
                    else
                        System.out.print("X  ");
                }
            }
            System.out.println();
            System.out.println();
        }
    }
}
