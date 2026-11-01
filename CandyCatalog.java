import java.util.ArrayList;

public class CandyCatalog{
	private ArrayList<Candy> candies;

	public CandyCatalog(){
		this.candies = new ArrayList<Candy>();
		this.setCandies();
	}

	public void setCandies(){

		Candy candyCorn = new Candy("Candy Corn");

		Candy lollipop = new Candy("Lollipop");
		lollipop.addAllFlavors("Ube", "Mango", "Macapuno", "Pandan", "Tablea", "Jackfruit", "Durian");

        Candy gummy = new Candy("Gummy");
        gummy.addAllFlavors("Ube", "Mango", "Macapuno", "Pandan", "Tablea", "Jackfruit", "Durian");

        Candy marshmallow = new Candy("Marshmallow");
        marshmallow.addAllFlavors("Ube", "Mango", "Macapuno", "Pandan", "Tablea", "Jackfruit", "Durian");

        Candy pastillas = new Candy ("Pastillas");
        pastillas.addAllFlavors("Ube", "Mango", "Macapuno", "Pandan", "Tablea", "Jackfruit", "Durian");

        Candy candyCane = new Candy("Candy Cane");

        Candy yema = new Candy("Yema");
        yema.addAllFlavors("Ube", "Mango", "Macapuno", "Pandan", "Tablea", "Jackfruit", "Durian");

        Candy polvoron = new Candy("Polvoron");
        polvoron.addAllFlavors("Ube", "Mango", "Macapuno", "Pandan", "Tablea", "Jackfruit", "Durian");


        this.candies.add(candyCorn);
        this.candies.add(lollipop);
        this.candies.add(gummy);
        this.candies.add(marshmallow);
        this.candies.add(pastillas);
        this.candies.add(candyCane);
        this.candies.add(yema);
        this.candies.add(polvoron);
	}

	public ArrayList<Candy> getCandies(){
		return this.candies;
	}

}