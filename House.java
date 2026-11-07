import java.util.ArrayList;

public class House{
    private String[] orders;
    private ArrayList<Candy> candyOrders;
    private boolean isAccomplished;
    private Coordinates coordinates;
    private final Inventory inventory;
    private int toBeCollectedXP;
    private int introduced_At_Rank;
    private char houseID;

    public House(Coordinates coordinates, int toBeCollectedXP, char houseID, 
                        int introduced_At_Rank, Inventory inventory){
        this.candyOrders = new ArrayList<Candy>();
        this.isAccomplished = false;   //once completed, the house will not be accesible
        this.coordinates = coordinates;
        this.toBeCollectedXP = toBeCollectedXP;
        this.inventory = inventory;
        this.introduced_At_Rank= introduced_At_Rank;
        this.houseID = houseID;
    }

    public String[] getOrders(){
        return orders;
    }


    public void setListofOrders(String... orders){
        this.orders = orders.clone(); //creates a copy of the array
    }

    public void printListOfOrders(){
        System.out.println("== Candy Order List ==");
        for(int i = 0; i < orders.length ; i++){
            System.out.println((i + 1) + "." + this.orders[i]);
        }
    }

    public ArrayList<Candy> createCandyOrders(){
        this.candyOrders = new ArrayList<Candy>();
        String[] parts = null;
        int quantity = 0;
        String name = null;
        String flavor = null;

        for(String order : this.orders){
            parts = order.trim().split("\\s+", 3); //separate the order string into 3 parts, 
            quantity = Integer.parseInt(parts[0]);          //quantity | candy type | flavor (if specified)
            name = parts[1];
            
            flavor = null;
            if(parts.length == 3)
                flavor = parts[2];
            
            for(int i = 0; i < quantity; i++){
                Candy candy = createCandy(name);

                if(flavor != null){
                    candy.setSelectedFlavor(flavor);
                }
                this.candyOrders.add(candy);
            }
        }       
        return candyOrders;
    }

    public void printCandyOrders(){
        int i = 1;
        for (Candy acquiredCandy : this.candyOrders){

            if(acquiredCandy.getSelectedFlavor() != null)
                System.out.println(i + ". " + acquiredCandy.getName() + " " + acquiredCandy.getSelectedFlavor());
            else{
                System.out.println(i + ". " + acquiredCandy.getName());
            }

            i++;
        }
    }

    //creates the candy objects based on the given name
    private Candy createCandy(String name){
        switch (name){
            case "CandyCorn":
                return  new Candy("Candy Corn", "Co");
            case "Gummy":
                return  new Candy("Gummy", "L");
            case "Lollipop":
                return  new Candy("Lollipop", "G");
            case "Marshmallow":
                return  new Candy("Marshmallow", "M");
            case "Pastillas":
                return  new Candy("Pastillas", "Pa");
            case "Yema":
                return  new Candy("Yema", "Y");
            case "Polvoron":
                return new Candy("Polvoron", "Po");
            case "CandyCane":
                return new Candy("CandyCane", "Ca");
            default:
                System.out.println("Invalid Candy Order!! ");
                return null;
            }
    }

    public boolean isAccomplished(){
        return isAccomplished;
    }

    //use int[] instead of Coordinates as data type for storing
    public int[] getCoordinates(){
        return coordinates.getPosition();
    }

    public int getToBeCollectedXP(){
        return toBeCollectedXP;
    }

    public char getHouseID(){
        return houseID;
    }
    
    public int getRank(){
        return introduced_At_Rank;
    }
}
