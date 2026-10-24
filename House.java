public class House{
    private String[] orders;
    private boolean isAccomplished;
    private int[][] coordinates;
    private int exp;

    public House(String[] orders, int[][] coordinates, int exp){
        this.orders = orders;
        this.isAccomplished = false;    //every start of a day
        this.coordinates = coordinates;
        this.exp = exp;
    }

    public String[] getOrders(){
        return orders;
    }

    public boolean isAccomplished(){
        return isAccomplished;
    }

    public int[][] getCoordinates(){
        return coordinates;
    }

    public int getExp(){
        return exp;
    }
}