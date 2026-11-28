import java.awt.datatransfer.SystemFlavorMap;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Coordinates{
    //store the coordinates in 2d arrays
    private int[] position; 
    private static final int MIN_COORD = 0; 
    private static final int MAX_COORD = 14;
    
    
    public Coordinates(int... position){
        this.position = position; 
    }
    
    //will be used for player coordinate, houses coordinates
    public int[] getPosition(){
        return position;
    }

    //set the coordinates 
    public void setPosition(int... position){
        this.position = position;
    }
    
    //check first the rank, and the tiles that the player can step on
    public int insideOfRank(int row, int col){
        if(row >= 4 && row <= 10 && col >= 4 && col <= 10){
            return 0;
        }else if(row >= 3 && row <= 11 && col >= 3 && col <= 11){
            return 1;
        }else if(row >= 2 && row <= 12 && col >= 2 && col <= 12){
            return 2;
        }else if(row >= 1 && row <= 13 && col >= 1 && col <= 13){
            return 3;
        }else if(row >= 0 && row <= 14 && col >= 0 && col <= 14){
            return 4;
        }
        return -1;  //if invalid
    }

    //returns a boolean value, based on the currentRank, and the
    //required rank of the tiles
    private boolean isValidMove(int row, int col, int currentRank){
        int tileRank = insideOfRank(row, col);
        //check if it did not hit the grid/ranks border, and is valid
        return row >= MIN_COORD && row <= MAX_COORD && col >= MIN_COORD && col <= MAX_COORD 
                && tileRank != -1 && currentRank >= tileRank; 
    }
    //handles and updates the coordinates of the player
    //checks as well the rank/border
    public boolean playerMove(char key, 
            int currentRank, int requiredRank){
        //create temporary positions before adding it directly
        int tempRow = position[0];
        int tempCol = position[1];
        boolean isMoved = false;    //for checking later in adding steps
        boolean isDiagonal = false;	//checker if the move is diagonal
        
        switch(key){
            case 'W':
                tempRow--;
                break;
            case 'A':
                tempCol--;
                break;
            case 'S':
                tempRow++;
                break;
            case 'D':
                tempCol++;
                break;
            case 'I':   //northwest
                tempRow--;
                tempCol--;
                isDiagonal = true;  //set to true if clicked
                break;
            case 'K':   //southwest
                tempRow++;
                tempCol--;
                isDiagonal = true;  //set to true if clicked
                break;
            case 'O':   //northeast
                tempRow--;
                tempCol++;
                isDiagonal = true;  //set to true if clicked
                break;
            case 'L':   //southwest
                tempRow++;
                tempCol++;
                isDiagonal = true;	//set to true if clicked
                break;
            default:
                System.out.println("Invalid move.");
        }
        
        //checks if the diagonal move is valid (based on currentRank)
        if(isDiagonal && (currentRank < requiredRank)) {
        	//if false, revert the temp back to the last position
        	System.out.print("Not yet rank 3 above");
        	tempRow = position[0];
        	tempCol = position[1];
        }
        
        //to check that player's coordinates changed
        boolean isChanged = tempRow != position[0] || tempCol != position[1];

        //updates coordinates if valid
        //checks if player hit bounds (either the rank limits or grid border)
        if(isChanged && isValidMove(tempRow, tempCol, currentRank)){
            position[0] = tempRow;
            position[1] = tempCol;
            isMoved = true;
            System.out.println("Moved successfully to: [" + position[0] + ", " + position[1] + "]");
        }else{
            System.out.println("Already hit the rank limitations/grid border.");
        }

        return isMoved;
    }
    
    //checks if player lands on a house
    public void checkIfHouse(Grid grid, House[] houses, Inventory inventory, Player player, int currentRank, int currentDay){
        int houseIndex = grid.houseAt(position[0], position[1]);

        if(houseIndex != -1){
            House matchHouse = houses[houseIndex];
            boolean isFulfilled = matchHouse.fulfillOrders(inventory);

            if(isFulfilled){
                player.getXp().updTotalXP(matchHouse.getToBeCollectedXP());
            }
        }
    }

    //checks if player lands on a factory
    public void checkIfFactory(Grid grid, Factory[] factories, int currentRank, int currentDay){
        int factoryIndex = grid.factoryAt(position[0], position[1]);

        if(factoryIndex != -1){
            Factory matchFactory = factories[factoryIndex];
            matchFactory.pickingUpCandies(currentRank, currentDay);
        }
    }
}
