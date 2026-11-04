import java.util.ArrayList;

public class Candy{
	private String name;
	private String symbol;
	private ArrayList<String> flavors;
	

	public Candy(String name){
		this.name = name;
		this.Flavors = new ArrayList<String>();
	}
	
	public void addAllFlavors(String... allFlavors){
		for(String f : allFlavors){
			this.Flavors.add(f);
		}
	}

	public ArrayList<String> getFlavors(){
		return this.Flavors;
	}
}
