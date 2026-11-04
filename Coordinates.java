public class Coordinates{
    //store the coordinates in 2d arrays
    private int[] position;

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

    //handles and updates the coordinates of the player
    //checks as well the rank/border
    public void playerMove(char key, int[] position, 
            int currentRank, int requiredRank){
        switch(key){
            case 'W':
                position[0]--;
                break;
            case 'A':
                position[1]--;
                break;
            case 'S':
                position[0]++;
                break;
            case 'D':
                position[1]++;
                break;
            case 'I':   //northwest
                if(currentRank >= requiredRank){    //check first the rank
                    position[0]--;
                    position[1]--;
                }
                else{
                    System.out.println("Not yet rank 3.");
                }
                break;
            case 'K':   //southwest
                if(currentRank >= requiredRank){
                    position[0]++;
                    position[1]--;
                }
                else{
                    System.out.println("Not yet rank 3.");
                }
                break;
            case 'O':   //northeast
                if(currentRank >= requiredRank){
                    position[0]--;
                    position[1]++;
                }
                else{
                    System.out.println("Not yet rank 3.");
                }
                break;
            case 'L':   //southwest
                if(currentRank >= requiredRank){
                    position[0]++;
                    position[1]++;
                }
                else{
                    System.out.println("Not yet rank 3.");
                }
                break;
            default:
                System.out.println("Already reached the border.");
        }
    }
}