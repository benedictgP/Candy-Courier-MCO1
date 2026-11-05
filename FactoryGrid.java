import java.util.Random;
import java.util.ArrayList;

public class FactoryGrid{
    private ArrayList<Candy> availableCandies;
    private Candy[][] candies = new Candy[10][10];
    private String[][] flavors = new String[10][10];
    private Random rand = new Random();
    private int lastDay = 0;
    private boolean isGridFilled = false;    //initialize to false for every day
    
    public FactoryGrid(ArrayList<Candy> availableCandies){
        this.availableCandies = availableCandies;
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
        int i = rand.nextInt(availableCandies.size());  //checks which candy to try
        int row = rand.nextInt(10); // 10 for 10x10 grid
        int col = rand.nextInt(10);

        //if tile is empty and the tile is within the current rank, spawn candy
        if(insideOfRank(row, col) <= currentRank && candies[row][col] == null){
            //randomize a candy from the available candies
            Candy chosenCandy = availableCandies.get(i);
            candies[row][col] = chosenCandy;

            // Randomly select a flavor for the candy
            ArrayList<String> candyFlavors = chosenCandy.getFlavors();
            if(candyFlavors.size() > 0){
                flavors[row][col] = candyFlavors.get(rand.nextInt(candyFlavors.size()));
            }
        }
    }

    //give every flavor a code
    public String flavorCode(String flavor){
        switch(flavor){
            case "Ube": return "U";
            case "Mango": return "M";
            case "Macapuno": return "Mc";
            case "Pandan": return "P";
            case "Tablea": return "T";
            case "Jackfruit": return "J";
            case "Durian": return "D";
            default: return "X"; // Unknown flavor
        }
    }

    //create a padding to make the design consistent
    public void printCell(String symbol){
        String result = symbol;

        //add spaces until reaches a limit
        //longest possible candy symbol => Pa.Mc (Pastillas Macapuno)
        while(result.length() < 6){
            result += " ";
        }
        System.out.print(result);
    }

    //print the each tile, checks if there is a candy already or not
    public void drawTile(String number, int row, int col){
        String symbol = number;

        //if there is a candy in the tile, assign the candy to the symbol
        if(candies[row][col] != null){
            symbol = candies[row][col].getSymbol();
        }

        if(flavors[row][col] != null){
            symbol += "." + flavorCode(flavors[row][col]);
        }
        
        //call the print cell for the spaces
        printCell(symbol);
    }

    public void drawFactoryGrid(int currentRank, int currentDay){

        
        //refresh the grid if the day has changed (it will refresh in the first day as well)
        if(!isGridFilled || currentDay != lastDay){
            refreshGrid(currentRank);   //call the method
            lastDay = currentDay;       //once candy has been spawned, stop spawning already, and consider it the next day
            isGridFilled = true;        //change the boolean value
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
                        printCell("X");
                }else if(r <= 7 && c <= 7){
                    if(currentRank >= 2)
                        drawTile("2", r, c);
                    else
                        printCell("X");
                }else if(r <= 8 && c <= 8){
                    if(currentRank >= 3)
                        drawTile("3", r, c);
                    else
                        printCell("X");
                }else if(r <= 9 && c <= 9){
                    if(currentRank >= 4)
                        drawTile("4", r, c);
                    else
                        printCell("X");
                }
            }
            System.out.println();
            System.out.println();
        }
    }

    public Candy getCandy(int row, int col){
        return candies[row][col];
    }

    public String getFlavor(int row, int col){
        return flavors[row][col];
    }

    public void refreshGrid(int currentRank){
        int MAX_GRID = 100;

        //call the clear grid method
        clearGrid();    //call the method to wipe out the grid
        for(int i = 0; i < MAX_GRID; i++){
            spawnCandy(currentRank);
        }
    }

    //wipe out the grid (to be called)
    public void clearGrid(){
        for(int i = 0; i < 10; i++){
            for(int j = 0; j < 10; j++){
                    candies[i][j] = null;
                    flavors[i][j] = null;
            }
        }
    }

    //remove a candy from a tile if candy is picked
    public void clearTile(int row, int col){
        candies[row][col] = null;
        flavors[row][col] = null;
    }
}