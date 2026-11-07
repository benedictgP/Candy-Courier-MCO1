import java.util.ArrayList;

public class Candy{
	private String name;  
	private String symbol;
	private ArrayList<String> flavors; //stores the different flavors of the candy
	private String selectedFlavor; //stores the actual flavor of this candy

	
	public Candy(String name, String symbol, String... flavors){
		this.name = name;
		this.symbol = symbol;
		this.flavors = new ArrayList<String>();

		for(String f : flavors){
			this.flavors.add(f);
		}
	}

	public Candy(String name, String symbol){
		this.name = name;
		this.symbol = symbol;
		this.flavors = new ArrayList<String>();
	}

	public String getName(){
		return name;
	}

	public String getSymbol(){
		return symbol;
	}

	public ArrayList<String> getFlavors(){
		return this.flavors;
	}

	public String getSelectedFlavor(){
		return this.selectedFlavor;
	}

	public void setSelectedFlavor(String selectedFlavor){
		this.selectedFlavor = selectedFlavor;
	}

	/*
	public void addFlavor(String flavor){
		this.flavors.add(flavor);
	}

	public void addAllFlavors(String... allFlavors){
		for(String f : allFlavors){
			this.flavors.add(f);
		}
	}
	*/

	


	
}