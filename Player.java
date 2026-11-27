public class Player{
	private String name;     
	private XP xp;           
	private int starRank ;   
	private int totalSteps;  
	private int dayNumb;     

/**
 * Constructs a new player object with a name, starRank, totalSteps and dayNumb
 * @param name indicates the name of the player
 * @param starRank current star rank of the player
 * @param totalSteps total steps counted
 * @param dayNumb total number of accumulated game days 
 */
	public Player(String name, int starRank, int totalSteps, int dayNumb){
		this.name = name;
		this.xp = new XP(0,0); //sets the initial total XP and needed XP to 0 
		this.starRank = starRank;
		this.totalSteps = totalSteps;
		this.dayNumb = dayNumb;
	}

/**
 * Returns the name of the player
 * @return name 
 */
	public String getName(){
		return name;
	}

	public XP getXp(){
		return xp;
	}

	public int getStarRank(){
		return starRank;
	}

	public int getTotalSteps(){
		return totalSteps;
	}

	public int getDayNumb(){
		return dayNumb;
	}
	
	public void setStarRank(int starRank) {
		this.starRank = starRank;
	}

	public void addStep(){
		this.totalSteps++;
	}

	public void nextDay(){
		this.dayNumb++;
	}
}
