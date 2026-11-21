import java.util.ArrayList;

public class Inventory{
	private ArrayList<Candy> inventory;
	private int capacity;

	public Inventory(){
		this.inventory = new ArrayList<Candy>();
		this.capacity = 20;

		inventory.ensureCapacity(capacity);
	}

	public ArrayList<Candy> getInventoryList(){
		return this.inventory;
	}

	//check if the candy will fit in the inventory
	public boolean canFitInInventory(Candy candy){
		int candyCount = 0;
		int currentCandyCount = this.inventory.size();
		boolean doesCandyFit = true;

		if(candy != null){
			candyCount++;
		}

		if(currentCandyCount + candyCount > this.capacity){
			return false;
		}else{
			return true;
		}
	}

	//check if a collection of candies will fit in the inventory
	public boolean canFitInInventory(ArrayList<Candy> candies){
		int candyCount = 0;
		int currentCandyCount = this.inventory.size();
		boolean doesCandyFit = true;

		candyCount = candies.size();

		if(currentCandyCount + candyCount > this.capacity){
			return false;
		}else{
			return true;
		}
	}

	
	public void accessInventory(Candy candy){
		inventory.add(candy);

		System.out.println("Player Inventory is updated!");	
	}


	public void accessInventory(ArrayList<Candy> Candies){
		int currentCapacity = 0;

		for (Candy newCandy : Candies){
			this.inventory.add(newCandy);
		}
		System.out.println("Player Inventory is updated!");	
	}


	public void dropCandies(Candy candy){
		inventory.remove(candy);

		System.out.println("Player Inventory is updated!");	
	}

	public void removeCandies(ArrayList<Candy> Candies){
		int currentCapacity = 0;

		for (Candy newCandy : Candies){
			this.inventory.add(newCandy);
		}
		System.out.println("Player Inventory is updated!");	
	}


	public void updCapacity(Rank rank){
		int currentRank = rank.getRank();

		switch (currentRank){
			case 0: 
				this.capacity = 20; break;
			case 1: 
				this.capacity = 40; break;
			case 2: 
				this.capacity = 60; break;
			case 3: 
				this.capacity = 80; break;
			case 4: 
				this.capacity = 100; break;
			default:
				System.out.println("Invalid Capacity of Inventory");
		}

		System.out.println("You can now hold up to" + capacity + "candies");
	}

	public void displayInventory(){

		System.out.println("You picked up the following candies");

		int i = 1;
		for (Candy acquiredCandy : inventory){
			System.out.println(i + ". " + acquiredCandy.getName());
			
			//checks if the candy has a flavor, and displays if yes
			if(acquiredCandy.getSelectedFlavor() != null) {
				System.out.print(" ( " + acquiredCandy.getSelectedFlavor() + ")");
			}
			i++;
		}

	}

}
