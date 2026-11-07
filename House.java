import java.util.ArrayList;
import java.util.Scanner;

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

    //checks first if there is a sufficient candy, but does NOT remove candies from
    //inventory
    public boolean hasSufficientCandies(Inventory inventory){
        //create an arraylist of string[] orders and a temp of inventory
        ArrayList<Candy> requiredCandies = createCandyOrders();
        ArrayList<Candy> tempInv = new ArrayList<>(inventory.getInventoryList());

        //create boolean checker set to true
        boolean orderSuccessful = true;

        for(int i = 0; i < requiredCandies.size() && orderSuccessful; i++){
            Candy requiredCandy = requiredCandies.get(i);   //get the candies from the order
            Candy matchedToInv = null; //set to nothing first, placeholder for the candy in inventory
            int foundIndex = -1;
            boolean foundMatch = false;

            for(int j = 0; j < tempInv.size() && !foundMatch; j++){
                Candy candyInInv = tempInv.get(j);

                //compare the name of the candy in inventory to the required candy
                boolean nameMatch = candyInInv.getName().equalsIgnoreCase(requiredCandy.getName());

                //this checks if, candy has no flavor at all OR if they do,
                //the flavors are the same
                boolean flavorMatch = (candyInInv.getSelectedFlavor() == null && requiredCandy.getSelectedFlavor() == null) ||
                                        (candyInInv.getSelectedFlavor() != null && candyInInv.getSelectedFlavor() != null && 
                                        candyInInv.getSelectedFlavor().equalsIgnoreCase(requiredCandy.getSelectedFlavor()));

                if(nameMatch && flavorMatch){
                    matchedToInv = candyInInv;
                    foundIndex = j;
                    foundMatch = true;  //since its true, stops the loop
                }

                //if inventory has the candy
                if(matchedToInv != null){
                    tempInv.remove(foundIndex);
                }else{
                    orderSuccessful = false;    //missing a candy
                }
            }   
        }

        return orderSuccessful;
    }

    //removes the candies from the inventory (delivers it to the house already)
    public boolean fulfillOrders(Inventory inventory){
        boolean isSuccessful = false;   //initialized it as not completed

        //check first if this house is already accomplished
        if(this.isAccomplished){
            System.out.println("You have already delivered candies in this house.");
            isSuccessful = true;
        }else{
            //checks if there is sufficient candy in the inventory
            boolean hasEnough = hasSufficientCandies(inventory);

            if(hasEnough){
                //ask the user if they want to deliver the candies
                Scanner sc = new Scanner(System.in);
                System.out.print("Deliver the candies? [Y/N]: ");
                String choice = sc.nextLine().trim();

                if(choice.equalsIgnoreCase("Y")){

                    //create arraylists for string[] order,
                    //for comparing candies inside the inventory,
                    //for candies to be removed from the inventory
                    ArrayList<Candy> requiredCandies = createCandyOrders();
                    ArrayList<Candy> tempInvForDrop = new ArrayList<>(inventory.getInventoryList());
                    ArrayList<Candy> tempDrop = new ArrayList<>();

                    //scans throughout the whole arraylist of orders
                    for(int j = 0; j < requiredCandies.size(); j++){
                        Candy requiredCandy = requiredCandies.get(j);   //get the required candies
                        boolean foundMatch = false;
                        int foundIndex = -1;

                        //run through inventory for each required candy (check if there is match as well)
                        for(int i = 0; i < tempInvForDrop.size() && !foundMatch; i++){
                            Candy candyInInv = tempInvForDrop.get(i);   //

                            //match the name and flavor of candies (if there are any)
                            boolean nameMatch = candyInInv.getName().equalsIgnoreCase(requiredCandy.getName());
                            boolean flavorMatch = (candyInInv.getSelectedFlavor() == null && requiredCandy.getSelectedFlavor() == null) ||
                                        (candyInInv.getSelectedFlavor() != null && candyInInv.getSelectedFlavor() != null && 
                                        candyInInv.getSelectedFlavor().equalsIgnoreCase(requiredCandy.getSelectedFlavor()));

                            if(nameMatch && flavorMatch){
                                tempDrop.add(candyInInv);   //add the candies here to be dropped later in inventory
                                foundIndex = i;
                                foundMatch = true;  //stops the loop
                            }
                        }

                        //if foundMatch has any value, remove the candy from the temp
                        if(foundMatch){
                            tempInvForDrop.remove(foundIndex);
                        }
                    }

                    //remove the item from the INVENTORY
                    for(Candy candy : tempDrop){    //compares the inventory from the arraylist of temp
                        inventory.dropCandies(candy);
                    }

                    this.isAccomplished = true; //House is complete
                    System.out.println("Order complete! Gained " + toBeCollectedXP + " XPs!");
                    isSuccessful = true;
                }
                else{
                    //Walks pass by the house only
                    System.out.println("You chose not to deliver.");
                    isSuccessful = false;
                }

                sc.close();
            }
            else{
                //insufficient candies
                System.out.println("Order cannot be delivered. Please collect more candies.");
                isSuccessful = false;
            }
        }
        return isSuccessful;
    }
}
