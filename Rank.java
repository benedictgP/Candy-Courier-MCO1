public class Rank{
	private int starRank;
	

	public Rank(){
		this.starRank = 0;
	}

	public int getRank(){
		return starRank;
	}

	//updates the rank of the player based on total XP
	public void updRank(XP xp){
		int totalXP = xp.getTotalXP(); 

		if(totalXP < 100)
		  this.starRank = 0;

		else if(totalXP < 500)
		  this.starRank = 1;

		else if(totalXP < 1400)
		  this.starRank = 2;

		else if(totalXP < 3000)
		  this.starRank = 3;

		else if(totalXP < 5500)
		  this.starRank = 4;

		else
			this.starRank = 5;
	}


}