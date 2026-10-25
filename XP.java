public class XP{
	private int totalXP;
	private int neededXP;

	public XP(int totalXP, int neededXP){
		this.totalXP = totalXP;
		this.neededXP = neededXP;
	}

	public int getTotalXP(){
		return totalXP;
	}

	public int getNeededXP(){
		return neededXP;
	}

	//updates the total XP accumulated for the day
	//will be called when player calls it a day
	public void updTotalXP(int collectedXP){
		this.totalXP += collectedXP;
		System.out.println("Total XP updated");
	}

	//updates the needed XP value based on the current rank level
	public void updNeededXP(Rank rank){

		int currentRank = rank.getRank();

		//setting the base value needed to reach the next rank
		switch(currentRank){
			case 0: 
				this.neededXP -= this.totalXP;
			case 1: 
				this.neededXP = 500 - this.totalXP;
			case 2: 
				this.neededXP = 1400 - this.totalXP;
			case 3: 
				this.neededXP = 3000 - this.totalXP;
			case 4: 
				this.neededXP = 5500 - this.totalXP;
			case 5: 
				System.out.println("Accumulated All XP!");
			default:
				System.out.println("Invalid Star Rank Status");
		}

		System.out.println("Needed XP updated");
	}

}