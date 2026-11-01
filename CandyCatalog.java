import java.util.ArrayList;

public class CandyCatalog{
	private ArrayList<Candy> C;

	public CandyCatalog(){
		this.C = new ArrayList<Candy>();
	}

	public void setCandies(){

		Candy CandyCorn = new Candy("CandyCorn");
		Candy Lollipop = new Candy("Lollipop");
        Candy Gummy = new Candy("Gummy");
        Candy Marshmallow = new Candy("Marshmallow");
        Candy Pastillas = new Candy ("Pastillas");
        Candy CandyCane = new Candy("Candy Cane");
        Candy Yema = new Candy("Yema");
        Candy Polvoron = new Candy("Polvoron");
	}

}