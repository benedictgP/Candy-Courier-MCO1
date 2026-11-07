public class XP{
	private int totalXP;
	private int neededXP;

	public XP(int totalXP, int neededXP){
		this.totalXP = totalXP;
		this.neededXP = neededXP;
	}

	public XP getXp(){
		return xp;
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
				this.neededXP = 100 - this.totalXP; break;
			case 1: 
				this.neededXP = 500 - this.totalXP; break;
			case 2: 
				this.neededXP = 1400 - this.totalXP; break;
			case 3: 
				this.neededXP = 3000 - this.totalXP; break;
			case 4: 
				this.neededXP = 5500 - this.totalXP; break;
			case 5: 
				this.neededXP = 0;
				System.out.println("Accumulated All XP!"); break;
			default:
				System.out.println("Invalid Star Rank Status"); break;
		}
		if (currentRank < 5)
			System.out.println(this.neededXP + "XP needed to reach next rank!!");
	}

}
