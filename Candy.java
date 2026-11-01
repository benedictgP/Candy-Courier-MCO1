import java.util.ArrayList;

public class Candy{
	private String name;
	private ArrayList<String> Flavors;

	public Candy(String name){
		this.name = name;
		this.Flavors = new ArrayList<String>();
	}

	public void addFlavor(String flavor){
		this.Flavors.add(flavor);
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