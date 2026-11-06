import java.util.Scanner;
import java.util.Arrays;

public class Main{
	
	public static void main(String[] args){

	Inventory p1_inventory = new Inventory();
	
	//setting up of factories and respective factory grid
	Coordinates c_f1 = new Coordinates(0,6);
	Factory f1 = new Factory("Factory1", 0, c_f1, p1_inventory);

	Candy candyCorn = new Candy("Candy Corn", "Co");
	Candy lollipop = new Candy("Lollipop", "L", "Ube", "Mango", "Macapuno", "Pandan");


	f1.setAvailableCandies(candyCorn, lollipop);

	FactoryGrid f1Grid = f1.getFactoryGrid();
	
	f1Grid.drawFactoryGrid(0, 1);

	p1_inventory.displayInventory();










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

	/*Scanner sc = new Scanner(System.in);
	char direction_input = 'A';
	Coordinates P1_coordinate = new Coordinates(0,0);
	System.out.println(P1_coordinate.getX() + "," + P1_coordinate.getY());
	while (direction_input != 'X')
	{
	System.out.print("Enter your desired direction (W S A D): ");
	direction_input = sc.next().charAt(0);
	P1_coordinate.updXY(direction_input);
	}
	sc.close();*/
	}
}