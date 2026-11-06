import java.util.Random;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class FactoryGrid{
    private final Inventory inventory;
    private ArrayList<Candy> availableCandies;
    private ArrayList<Coordinates> candyCoordinatesList;

    private Candy[][] candies = new Candy[10][10];
    private Random rand = new Random();
    private Scanner sc = new Scanner(System.in);

    private int lastDay = 0;
    private boolean isGridFilled = false;    //initialize to false for every day
    
    public FactoryGrid(Inventory inventory, ArrayList<Candy> availableCandies){
        this.inventory = inventory;
        this.availableCandies = availableCandies;
        this.candyCoordinatesList = new ArrayList<Coordinates>();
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

    //add the coordinates of spawned candies into a list
    public void addCoordinates(int row, int col){
        Coordinates tempCoordinates = new Coordinates(row,col);
        candyCoordinatesList.add(tempCoordinates);
    }

    //prints all the current coordinates 
    public void printAllCoordinates(){
        for(Coordinates c : this.candyCoordinatesList){
            System.out.print(Arrays.toString(c.getPosition()) + " ");
        }
    }

    public void spawnCandy(int currentRank){
        // chance to spawn candy
        int i = rand.nextInt(availableCandies.size());  //checks which candy to select
        int row = rand.nextInt(10); // 10 for 10x10 grid
        int col = rand.nextInt(10);
        String flavor = null;

        //if tile is empty and the tile is within the current rank, spawn candy
        if(insideOfRank(row, col) <= currentRank && candies[row][col] == null){
            //randomize a candy from the available candies
            Candy chosenCandy = availableCandies.get(i);
            
            //create another object (a copy of the chosenCandy)
            Candy candyPerTile = new Candy(chosenCandy.getName(), chosenCandy.getSymbol());

            //obtain the available flavors of a candy
            ArrayList<String> candyFlavors = chosenCandy.getFlavors();

            if(candyFlavors.size() > 0){
                // Randomly select a flavor for the candy
                flavor = candyFlavors.get(rand.nextInt(candyFlavors.size()));
                candyPerTile.setSelectedFlavor(flavor);
            }

            candies[row][col] = candyPerTile;   //assign it to the copy
            addCoordinates(row,col); //add the respective coordinates of candies 
             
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

    private String groupSymbols(int row, int col){
        Candy c = candies[row][col];
        String groupSymbols = null;

        if(c.getSelectedFlavor() != null){
            groupSymbols = c.getSymbol() + "." + c.getSelectedFlavor();
            return groupSymbols;
        }
        return groupSymbols;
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
        String flavor;
        
        //if there is a candy in the tile, assign the candy to the symbol
        if(candies[row][col] != null){
            symbol = candies[row][col].getSymbol();
            flavor = candies[row][col].getSelectedFlavor();
            
            if(flavor != null){
                symbol = symbol + "." + flavorCode(flavor);
            }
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

            printFactoryGridMenu();
    }


    public void printFactoryGridMenu(){
        System.out.print("List of ALl Candy Coordinates: ");
        printAllCoordinates();
        System.out.println();
        System.out.println();
        
        int pickupChoice = 0; 

        do{
            System.out.print("How do you want to pickup the candies? (1) Single (2) Multiple : ");
            pickupChoice = sc.nextInt();
            sc.nextLine();

            if(pickupChoice != 1 && pickupChoice != 2)
                System.out.println("Invalid choice!");
                System.out.println();

        }while(pickupChoice != 1 && pickupChoice != 2);

        switch (pickupChoice){
                case 1: 
                    pickupCandy(inventory); break;
                case 2:
                    pickupMultipleCandies(inventory); break;
                default: 
                    System.out.println("Invalid choice!"); 
                }
    }

    public Candy getCandy(int row, int col){
        return candies[row][col];
    }

    public void refreshGrid(int currentRank){
        int MAX_GRID = 100;

        //call the clear grid method
        clearGrid();    //call the method to wipe out the grid
        candyCoordinatesList.clear(); //clears up all the coordinates in the list
        for(int i = 0; i < MAX_GRID; i++){
            spawnCandy(currentRank);
        }
    }

    //wipe out the grid (to be called)
    public void clearGrid(){
        for(int i = 0; i < 10; i++){
            for(int j = 0; j < 10; j++){
                    candies[i][j] = null;
            }
        }
    }

    //remove a candy from a tile if candy is picked
    public void clearTile(int row, int col){
        candies[row][col] = null;
     }

    //picks up the candy at one coordinate represented in string
    public Candy pickupAt(String inputCoord){
        String[] parts = inputCoord.trim().split(",");

        if(parts.length != 2){
            System.out.println("Invalid format: " + inputCoord + "use (row,col)");
            return null;
        }

        String rowEntry = parts[0].trim();
        String colEntry = parts[1].trim();

        if(!isNumber(rowEntry) || !isNumber(colEntry)){
            System.out.println("Coordinates must be whole numbers!");
            return null;
        }

        int row = Integer.parseInt(rowEntry);
        int col = Integer.parseInt(colEntry);

        if(row >= 10 || col >= 10){
            System.out.println("Coordinate entry is out of bounds");
            return null;
        }


        Candy pickedCandy = candies[row][col];
        if(pickedCandy == null){
            System.out.println("No candy located in that  coordinate");
            return null;
        }
        clearTile(row, col);
        removeCoordinates(row,col);
        return pickedCandy;
    }

    public void pickupCandy(Inventory inventory){
        System.out.print("Enter the coordinates of the candy you want to pickup (row,col), do not include the parenthesis:");
        Candy pickedUpCandy = pickupAt(sc.nextLine());

        boolean doesCandyFit = inventory.canFitInInventory(pickedUpCandy);

        if(doesCandyFit){
            inventory.accessInventory(pickedUpCandy);
        }else if(doesCandyFit) {
            System.out.println("Selected candy will not be picked up due to insufficent inventory capacity!");
        }
    }

    public void pickupMultipleCandies(Inventory inventory){
        ArrayList<Candy> pickedCandies = new ArrayList<Candy>();
        boolean doesCandyFit;

        System.out.print("Enter the coordinates separated by spaces (row,col row,col ...):");

        String[] candyCoordEntries = sc.nextLine().trim().split("\\s+");

        for(String entry : candyCoordEntries){
            Candy c = pickupAt(entry);

            if(c != null){
                pickedCandies.add(c);
            }
        }

        doesCandyFit = inventory.canFitInInventory(pickedCandies);
        if(doesCandyFit){
            inventory.accessInventory(pickedCandies);

        }else if(doesCandyFit) {
            System.out.println("Selected candy will not be picked up due to insufficent inventory capacity!");
        }    
    }

    private boolean isNumber(String s){
        for(int i = 0; i < s.length(); i++){
            if(!Character.isDigit(s.charAt(i)))
                return false;
        }
        return true;
    }

    private void removeCoordinates(int row, int col){
        candyCoordinatesList.removeIf(c -> c.getPosition()[0] == row &&
                                        c.getPosition()[1] == col);
    }
}
