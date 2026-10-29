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

    public boolean checkifPlayerIsHome(Coordinates P){
        if(this.coordinates.getPosition() != P.getPosition()){
            isPlayerMoved = true;
        }
        return isPlayerMoved;
    }

    public boolean isCallItADay(Coordinates P){
        if(this.coordinates.getPosition() == P.getPosition()){
            isEndOfDay = true;
        }
        return isEndOfDay;
    }
}