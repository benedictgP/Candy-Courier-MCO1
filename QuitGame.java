import javax.swing.*;

public class QuitGame {
	private Player player;
	private Leaderboard leaderboard;
	
	public QuitGame(Player player) {
		this.player = player;
		this.leaderboard = new Leaderboard("leaderboard.txt");
	}
	
	public void quitGame() {
		int choice = JOptionPane.showConfirmDialog(
				null, 
				"Are you sure you want to quit the game?",
				"Quit Game", 
				JOptionPane.YES_NO_OPTION);
		
		if(choice == JOptionPane.YES_OPTION) {
			
			if(leaderboard.readLeaderboard()) {
				//Create a record for the current player
				LeaderboardEntry entry = new LeaderboardEntry(
						player.getName(),
						player.getStarRank(),
						player.getDayNumb(),
						player.getTotalSteps());
				
				//add the player to the leaderboard
				leaderboard.addEntry(entry);
				
				//sort the leaderboard
				leaderboard.sortLeaderboard();
				
				if(leaderboard.writeLeaderboard()) {
					JOptionPane.showMessageDialog(null, "Your data is recorded.");
					
					System.exit(0); //closes the entire program
				}
				else {
					JOptionPane.showMessageDialog(null, "Unable to save the leaderboard.");
				}
			}
			else {
				JOptionPane.showMessageDialog(null, "Unable to read leaderboard.");
			}	
		}
	}
}
