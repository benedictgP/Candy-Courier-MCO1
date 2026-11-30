import javax.swing.*;

public class EndGame {
	private Player player;
	private House[] houses;
	private Leaderboard leaderboard;
	
	public EndGame(Player player, House[] houses, Leaderboard leaderboard) {
		this.player = player;
		this.houses = houses;
		this.leaderboard = leaderboard; 
	}
	
	//Check if all deliveries are completed
	public boolean allHousesCompleted() {
		boolean completed = true;
		
		for(int i = 0; i < houses.length; i++) {
			if(!houses[i].isAccomplished()) {
				completed = false;	//there are houses not yet fulfilled
			}
		}
		
		return completed;
	}
	
	//Check if player is rank 5 and completed all orders
	public boolean isGameCompleted() {
		return player.getStarRank() == 5 && allHousesCompleted();
	}
	
	//display player's final data
	public void showFinalStats() {
		JOptionPane.showMessageDialog(
				null,
				"Player Name: " + player.getName() + "\n" + 
				"Total XP: " + player.getXp().getTotalXP() + "\n" + 
				"XP Needed: " + player.getXp().getNeededXP() + "\n" + 
				"Star Rank: " + player.getStarRank() + "\n" + 
				"Total Steps: " + player.getTotalSteps() + "\n" +
				"Days Spent: " + player.getDayNumb() + "\n",
				"Final Player Statistics",
				JOptionPane.INFORMATION_MESSAGE);
	}
	
	//automatically end the game (without exiting)
	public void endGame() {
		if(isGameCompleted()) {
			JOptionPane.showMessageDialog(null,
					"Congratulations, " + player.getName() + "!\n" + 
					"You have successfully completed the game!");
			
			//show the player's data
			showFinalStats();
			
			if(leaderboard.savePlayer(player)) {
				JOptionPane.showMessageDialog(null, "Your data is recorded.");
				
				//close the program
				System.exit(0);
			}
			else {
				JOptionPane.showMessageDialog(null, "Unable to save the leaderboard.");
			}
		}
	}
}
