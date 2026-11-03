import java.util.ArrayList;

public class Inventory{
	private ArrayList<Integer> inventory;
	private int capacity;

	public Inventory(ArrayList<Integer> inventory){
		this.inventory = new ArrayList<Integer>();
		this.capacity = 20;

		inventory.ensureCapacity(capacity);
	}

	public void accessInventory(){
		int currentCapacity = 0;

		do{

			//condition if the factory tile is not empty/ has a candy
			//candy will be collected through add()

		System.out.println("Player Inventory is updated!");	

		}while(currentCapacity <= this.capacity);

	System.out.println("Player Inventory is full!");
	}

	public void dropCandies(){
		int currentCapacity = 0;

		do{

			//loop condition in which candy will be dropped through remove()

		System.out.println("Player Inventory is updated!");	

		}while(currentCapacity <= this.capacity);

	System.out.println("Player Inventory is Empty!");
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
		//print all candies in the inventory

	}


}