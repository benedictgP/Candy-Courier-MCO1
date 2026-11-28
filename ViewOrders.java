public class ViewOrders{
    private House[] houses;

    public ViewOrders(House[] houses){
        this.houses = houses;
    }

    public void displayOrders(int currentRank){
        for(int i = 0; i < houses.length; i++){

            if(accessibleAtRank(i, currentRank) == false){
                System.out.println("House " + (i+1) + " is locked. You need to be rank " + houses[i].getRank() + " to unlock it.");
                System.out.println();
            }else{
                System.out.println("House " + (i+1) + ":");
                System.out.println("Coordinates: {" + houses[i].getCoordinates()[0] + ", " + houses[i].getCoordinates()[1] + "}");
                System.out.print("Orders: ");
                String[] orders = houses[i].getOrders();
                for(int j = 0; j < orders.length; j++){
                    System.out.print(orders[j]);
                    if(j != orders.length - 1){
                        System.out.print(", ");
                    }
                }
            }
            System.out.println("\nExperience Points: " + houses[i].getToBeCollectedXP());
            System.out.println();
            }
            
    }

    public boolean accessibleAtRank(int nIndex, int currentRank){
        if(houses[nIndex].getRank() <= currentRank){
            return true;
        }
        else{
            return false;
        }
    }

	public House[] getHouses(){
		return houses;
	}

}