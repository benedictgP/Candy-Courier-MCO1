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

	public void updateXP(int collectedXP){
		this.totalXP += collectedXP;
	}


}