import java.util.ArrayList;

public class Inventory{
	private ArrayList<Candy> inventory;
	private int totalCapacity;
	
/**
* Constructs a new and empty inventory for the player with a current capacity of 20 slots
* @param inventory holds the candies collected
* @param totalCapacity is the maximum available slots in the inventory
*/
	public Inventory(){
		this.inventory = new ArrayList<Candy>();
		this.totalCapacity = 20;
		inventory.ensureCapacity(totalCapacity);
	}

/**
* Returns the whole inventory or list of candies gathered
* @return The complete candy list in the inventory
*/
	public ArrayList<Candy> getInventoryList(){
		return this.inventory;
	}

/**
* Returns the maximum number of candies the inventory can hold currently
* @return The total capacity of the inventory
*/
	public int getTotalCapacity(){
		return totalCapacity;
	}

/**
* Returns the number of candies the inventory can currently hold
* @return The total number of used slots
*/
	public int getUsedSlots(){
		return inventory.size();
	}

/**
* Check if inventory is full
* @return true if inventory is full, false if it still has empty slots
*/
	public boolean isFull(){
		return getRemainingSlots() <= 0;
	}


/**
* Returns the number of slots that is free
* @return The remaining slots available 
*/
	public int getRemainingSlots(){
		return totalCapacity - getUsedSlots();
	}

/**
* Checks if a single candy will fit in the inventory
* @param candy the candy object to check
* @return true if the candy exist and there is an available slot
*/

	public boolean canFitInInventory(Candy candy){
		return candy != null && getRemainingSlots() >= 1;
	}

/**
* Checks if a collection of candies will fit in the inventory
* @param candies the candies that will be checked
* @return true if the collection of candy exist and
* 			all candies will fit.
*/
	public boolean canFitInInventory(ArrayList<Candy> candies){
		return candies != null && getRemainingSlots() >= candies.size();
	}

/**
* Adds a candy to the inventory considering the capacity
* @param candy the candy that will be addded
* @return true if the candy was successfully added, 
* 		   false if it did not fit
*/
	public boolean accessInventory(Candy candy){

		if(!canFitInInventory(candy)){
			System.out.println("Not enough space in the inventory!");
			return false;
		}else{

			inventory.add(candy);
			System.out.println("Player Inventory is updated, candy acquired!");
			return true;
		}
	}
	
/**
 * Removes the candies at the given positions
 * @param indices the selected positions 
 */
	public void dropCandiesAt(int [] indices) {
		for(int i = indices.length - 1; i>= 0; i--) {
			inventory.remove(indices[i]);
		}	
	}
/**
* Adss a collection of candies considering they will all fit
* @param candies the candies that will be added
* @returns true if all candies was successfully added,
* 			false if nothing were added
*/

	public boolean accessInventory(ArrayList<Candy> candies){
		
		if(!canFitInInventory(candies)){
			System.out.println("Not enough space in the inventory!");
			return false;
		}else{
			inventory.addAll(candies);
			System.out.println("Player Inventory is updated, new candies acquired!");
			return true;
		}
			
	}
/**
* Removes a candy from the inventory slot
* @param candy the candy that will be dropped
* @return true if the candy selected is in the inventory 
* 		 	and successfully dropped
*/
	public boolean dropCandies(Candy candy){
		if (inventory.remove(candy)){
			System.out.println("Candy is successfully dropped");
			return true;
		}else{
			System.out.println("That candy is not in your inventory");
			return false;
		}
			
	}

/**
* Removes a collection of candies from the inventory
* @param candies the candies to be dropped
* @return true if at least one candy was succesfully removed
*/
	public boolean dropCandies(ArrayList<Candy> candies){
		
		if (candies == null || inventory.removeAll(candies)){
			System.out.println("Selected candies are not in the inventory");
			return false;	
		}else{
			System.out.println("Candies are successfully dropped");
			return true;
		}
		
	}

	/**
	 * Updates the total capacity based on the player's rank
	 * @param rank the player's current rank
	 */

	public void updCapacity(Rank rank){
		int currentRank = rank.getRank();

		switch (currentRank){
			case 0: 
				this.totalCapacity = 20; break;
			case 1: 
				this.totalCapacity = 40; break;
			case 2: 
				this.totalCapacity = 60; break;
			case 3: 
				this.totalCapacity = 80; break;
			case 4: 
				this.totalCapacity = 100; break;
			default:
				System.out.println("Invalid Total Capacity of Inventory");
		}

		inventory.ensureCapacity(this.totalCapacity);

		System.out.println("You can now hold up to " + totalCapacity + " candies");
	}

	/**
	 * Displays the inventory information
	 */
	public void displayInventory(){

		System.out.println("You picked up the following candies");

		int i = 1;
		for (Candy acquiredCandy : inventory){
			System.out.print(i + ". " + acquiredCandy.getName());
			
			//checks if the candy has a flavor, and displays if yes
			if(acquiredCandy.getSelectedFlavor() != null) {
				System.out.println("(" + acquiredCandy.getSelectedFlavor() +")");
			}else {
				System.out.println();
			}
			i++;
		}
		
		

	}

}