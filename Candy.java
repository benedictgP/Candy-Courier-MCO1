import java.util.ArrayList;

public class Candy{
	private String name;   //the name of the candy object
	private String symbol; //the set symbol of the candy
	private ArrayList<String> flavors; //stores the different flavors of the candy
	private String selectedFlavor; //stores the actual flavor of this candy

/**
 * Constructs a new candy object with a specific name, symbol and available flavors
 * @param name is the 
 * @param symbol
 * @param flavors
 */
	public Candy(String name, String symbol, String... flavors){
		this.name = name;
		this.symbol = symbol;
		this.flavors = new ArrayList<String>();

		for(String f : flavors){
			this.flavors.add(f);
		}
	}
/**
 * 
 * @param name
 * @param symbol
 */
	public Candy(String name, String symbol){
		this.name = name;
		this.symbol = symbol;
		this.flavors = new ArrayList<String>();
	}

/**
 * 
 * @return
 */
	public String getName(){
		return name;
	}

/**
 * 
 * @return
 */
	public String getSymbol(){
		return symbol;
	}

/**
 * 
 * @return
 */
	public ArrayList<String> getFlavors(){
		return this.flavors;
	}

/**
 * 
 * @return
 */
	public String getSelectedFlavor(){
		return this.selectedFlavor;
	}

/**
 * 
 * @param selectedFlavor
 */
	public void setSelectedFlavor(String selectedFlavor){
		this.selectedFlavor = selectedFlavor;
	}
	
}