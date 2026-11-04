import java.util.Random;
import java.util.ArrayList;

public class FactoryGrid{
    private ArrayList<String> candySymbols;
    private String[][] candies = new String[10][10];
    private Random rand = new Random();

    public FactoryGrid(String... candySymbols){
        this.candySymbols = new ArrayList<String>();

        for(String symbol : candySymbols){
            this.candySymbols.add(symbol);
        }
}
    //check first the rank, and the tiles that the candy will spawn from
    public int insideOfRank(int row, int col){
        if(row <= 5 && col <= 5){
            return 0;
        }else if(row <= 6 && col <= 6){
            return 1;
        }else if(row <= 7 && col <= 7){
            return 2;
        }else if(row <= 8 && col <= 8){
            return 3;
        }else if(row <= 9 && col <= 9){
            return 4;
        }
        return -1;  //if invalid
    }

    public void spawnCandy(int currentRank){
        // chance to spawn candy
        int i = rand.nextInt(candySymbols.size());  //checks which candy to try
        int row = rand.nextInt(10); // 10 for 10x10 grid
        int col = rand.nextInt(10);

        //if tile is empty and the tile is within the current rank, spawn candy
        if(insideOfRank(row, col) <= currentRank && candies[row][col] == null){
            candies[row][col] = candySymbols.get(i);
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

        int MAX_GRID = 100;

        for (int i = 0; i < MAX_GRID; i++){
            spawnCandy(currentRank);
        }
        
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
