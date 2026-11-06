import java.util.ArrayList;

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
}