
public class LeaderboardEntry {
	private String name;
	private int starRank;
	private int daysSpent;
	private int totalSteps;
	
	public LeaderboardEntry(String name, int starRank, int daysSpent, 
							int totalSteps) {
		this.name = name;
		this.starRank = starRank;
		this.daysSpent = daysSpent;
		this.totalSteps = totalSteps;
	}
	
	public String getName() {
		return name;
	}
	
	public int getStarRank() {
		return starRank;
	}
	
	public int getDaysSpent() {
		return daysSpent;
	}
	
	public int getTotalSteps() {
		return totalSteps;
	}
}
