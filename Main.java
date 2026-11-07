import java.util.Scanner;
import java.util.Arrays;

public class Main{
	
	public static void main(String[] args){

	Inventory p1_inventory = new Inventory();
	
	//setting up of factories and respective factory grid
	Coordinates c_f1 = new Coordinates(4,10);
	Factory f1 = new Factory("Factory1", 0, c_f1, p1_inventory);

	Candy candyCorn = new Candy("Candy Corn", "Co");
	Candy lollipopF2 = new Candy("Lollipop", "L", "Ube", "Mango", "Macapuno", "Pandan");


	f1.setAvailableCandies(candyCorn, lollipopF2);
	FactoryGrid f1Grid = f1.getFactoryGrid();

	//public House(Coordinates coordinates, int toBeCollectedXP, char houseID, 
    //                    int introduced_At_Rank, Inventory inventory){

	Coordinates c_hA = new Coordinates(5,5);
	House hA = new House(c_hA, 100, 'A', 0, p1_inventory);
	hA.setListofOrders("4 CandyCorn", "2 Gummy", "2 Lollipop", "2 Marshmallow");
	hA.createCandyOrders();
	hA.printCandyOrders();
	

	/*
	Scanner sc = new Scanner(System.in);
	char direction_input = 'A';
	Coordinates P1_coordinate = new Coordinates(0,0);
	System.out.println(P1_coordinate.getPosition()[0] + "," + P1_coordinate.getPosition()[1]);
	
	while (direction_input != 'X')
	{

	System.out.print("Enter your desired direction (W S A D): ");
	direction_input = sc.next().charAt(0);
	P1_coordinate.updXY(direction_input);

	if(this.c_f1.equals(P1_coordinate)){
		System.out.print("Do you want to enter the factory? Y or N");
		int enterChoice = sc.next().charAt(0);

		if(enterChoice = 'Y'){
			f1Grid.drawFactoryGrid(0, 1);
			p1_inventory.displayInventory();
		}
	}

	sc.close();
 	}*/
	}
	
}

	//public Factory(String name, int introduced_At_Rank, int... position)
	//System.out.println(Arrays.toString(f1.getCoordinates())); //prints the coordinate as a string

	//System.out.println(f1.getAvailableCandies().get(1).getName()); //prints candyCorn
	//System.out.println(f1.getAvailableCandies().get(1).getSymbol()); //prints Co

	//flavors:
	//for (int k = 0; k < 3; k++)
	//	System.out.println(f1.getAvailableCandies().get(1).getFlavors().get(k));

	//public void addAllFlavors(String... allFlavors){

	/*FactoryGrid f1Grid = new FactoryGrid("Ca", "Lo");
	f1Grid.spawnCandy(0);
	f1Grid.drawFactoryGrid(0);*/