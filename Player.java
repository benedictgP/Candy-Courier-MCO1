public class Player{
	private String name;
	private XP xp;
	private int starRank ;
	private int totalSteps;
	private int dayNumb;


	public Player(String name, int starRank, int totalSteps, int dayNumb){
		this.name = name;
		this.xp = new XP(0,0);
		this.starRank = starRank;
		this.totalSteps = totalSteps;
		this.dayNumb = dayNumb;
	}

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

	public void addStep(){
		this.totalSteps++;
	}

	public void nextDay(){
		this.dayNumb++;
	}
}
