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
 * @return name of the player
 */
	public String getName(){
		return name;
	}
	
/**
 * Returns the XP object of the player
 * @return xp the XP object
 */
	public XP getXp(){
		return xp;
	}

/**
 * Returns the star rank of the player
 * @return starRank the current rank of the player
 */
	public int getStarRank(){
		return starRank;
	}
/**
 * Returns the total steps traveled by the player
 * @return totalSteps the total steps traveled by the player;
 */
	public int getTotalSteps(){
		return totalSteps;
	}

/**
 * Return the day number 
 * @return dayNumb the integer that stores the day number
 * 
 */
	public int getDayNumb(){
		return dayNumb;
	}

/**
 * Set the starRank of the player
 * @param starRank is the rank of the player
 */
	public void setStarRank(int starRank) {
		this.starRank = starRank;
	}

/**
 * Add step count in the total number of steps
 */
	public void addStep(){
		this.totalSteps++;
	}

/**
 * Add day number count in the total number of days
 */
	public void nextDay(){
		this.dayNumb++;
	}
}
