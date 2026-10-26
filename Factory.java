public class Factory{
	private String name;
	private int Introduced_At_Rank;
	private Coordinates coordinates;
	private Candy availCandy;


	public Factory(String name, int Introduced_At_Rank, Coordinates coordinates,
					Candy availCandy){
		this.name = name;
		this.Introduced_At_Rank = Introduced_At_Rank;
		this.coordinates = coordinates;
		this.availCandy = availCandy;
	}

	public void setAvailCandy(Candy availCandy){
		this.availCandy = availCandy;
	}

	public int[] getCoordinates(){
		return coordinates.getPosition();
	}
}