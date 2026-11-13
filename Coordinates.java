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

    private boolean isValidMove(int row, int col, int currentRank){
        int tileRank = insideOfRank(row, col);
        //check if it did not hit the grid/ranks border, and is valid
        return row >= MIN_COORD && row <= MAX_COORD && col >= MIN_COORD && col <= MAX_COORD 
                && tileRank != -1 && currentRank >= tileRank; 
    }
    //handles and updates the coordinates of the player
    //checks as well the rank/border
    public boolean playerMove(char key, int[] position, 
            int currentRank, int requiredRank){
        //create temporary positions before adding it directly
        int tempRow = position[0];
        int tempCol = position[1];
        boolean isMoved = false;    //for checking later in adding steps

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
                if(currentRank >= requiredRank){    //check first the rank
                    tempRow--;
                    tempCol--;
                }
                else{
                    System.out.println("Not yet rank 3.");
                }
                break;
            case 'K':   //southwest
                if(currentRank >= requiredRank){
                    tempRow++;
                    tempCol--;
                }
                else{
                    System.out.println("Not yet rank 3.");
                }
                break;
            case 'O':   //northeast
                if(currentRank >= requiredRank){
                    tempRow--;
                    tempCol++;
                }
                else{
                    System.out.println("Not yet rank 3.");
                }
                break;
            case 'L':   //southwest
                if(currentRank >= requiredRank){
                    tempRow++;
                    tempCol++;
                }
                else{
                    System.out.println("Not yet rank 3.");
                }
                break;
            default:
                System.out.println("Invalid move.");
        }

        //to check that player's coordinates changed
        boolean isChanged = tempRow != position[0] || tempCol != position[1];

        //check if its out of bounds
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

    public void checkIfFactory(Grid grid, Factory[] factories, int currentRank, int currentDay){
        int factoryIndex = grid.factoryAt(position[0], position[1]);

        if(factoryIndex != -1){
            Factory matchFactory = factories[factoryIndex];
            matchFactory.pickingUpCandies(currentRank, currentDay);
        }
    }
}
