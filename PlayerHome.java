public class PlayerHome{
    private Coordinates coordinates;
    private boolean isEndOfDay;
    private boolean isPlayerMoved;

    public PlayerHome(Coordinates coordinates){
        this.coordinates = coordinates;
        this.isEndOfDay = false;
        this.isPlayerMoved = false;
    }

    public int[] getCoordinates(){
        return coordinates.getPosition();
    }

    public boolean isPlayerHome(Coordinates p){
        //get coordinates of player home
        int[] home = coordinates.getPosition();
        //get position of player
        int[] position = p.getPosition();

        //return if home == player position
        return home[0] == position[0] && home[1] == position[1];
        
       
    }
}