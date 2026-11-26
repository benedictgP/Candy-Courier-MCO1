import java.util.ArrayList;
import java.util.Scanner;

public class Factory{
	private String name;
	private int introduced_At_Rank;
	private Coordinates coordinates;
	private ArrayList<Candy> availableCandies;
	private FactoryGrid factoryGrid;
	private final Inventory inventory;

	public Factory(String name, int introduced_At_Rank, Coordinates coordinates, Inventory inventory){
		this.name = name;
		this.introduced_At_Rank = introduced_At_Rank;
		this.coordinates = coordinates;
		this.inventory = inventory;
		this.availableCandies = new ArrayList<Candy>();
		this.factoryGrid = new FactoryGrid(this.inventory, this.availableCandies);
	}

	public int[] getCoordinates(){
		return coordinates.getPosition();
	}

	public void setCoordinates(int[] position){
		this.coordinates.setPosition(position);
	}

	//example on how to call, factory.addAvailableCandies(new Lollipop(), new CandyCorn());
	public void setAvailableCandies(Candy... availableCandies){
		for (Candy candy : availableCandies){
			this.availableCandies.add(candy);
		}
	}

	public ArrayList<Candy> getAvailableCandies(){
		return this.availableCandies;
	}

	public FactoryGrid getFactoryGrid(){
		return factoryGrid;
	}

	//called when player moved to a factory tile
	public void pickingUpCandies(int currentRank, int currentDay){
		Scanner sc = new Scanner(System.in);
		boolean stillPicking = true;

		System.out.print("You arrived at " + name + ", enter? [Y/N]: ");
		String enter = sc.nextLine().trim();

		if(enter.equalsIgnoreCase("Y")){
			while(stillPicking){
				//call the factoryGrid to draw the grid and do other process
				factoryGrid.drawFactoryGrid(currentRank, currentDay);

				System.out.println();
				System.out.print("Do you wish to continue picking candies? [Y/N]: ");
				String choice = sc.nextLine().trim();

				if(choice.equalsIgnoreCase("Y")){
					stillPicking = true;
				}else{
					stillPicking = false;
					System.out.println("Exiting factory...");
				}
			}
		}else{
			System.out.println("You chose not to enter the factory.");
		}
	}
}
