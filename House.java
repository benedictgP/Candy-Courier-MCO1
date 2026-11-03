public class House{
    private String[] orders;
    private boolean isAccomplished;
    private Coordinates coordinates;
    private int exp;
    private int rank;
    private int houseNum;

    public House(String[] orders, Coordinates coordinates, int exp, int houseNum, int rank){
        this.orders = orders;
        this.isAccomplished = false;    //every start of a day
        this.coordinates = coordinates;
        this.exp = exp;
        this.houseNum = houseNum;
        this.rank = rank;
    }

    public String[] getOrders(){
        return orders;
    }

    public boolean isAccomplished(){
        return isAccomplished;
    }

    //use int[] instead of Coordinates as data type for storing
    public int[] getCoordinates(){
        return coordinates.getPosition();
    }

    public int getExp(){
        return exp;
    }

    public int getHouseNum(){
        return houseNum;
    }
    
    public int getRank(){
        return rank;
    }
}
