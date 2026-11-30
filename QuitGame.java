import javax.swing.*;

public class QuitGame {
	private Player player;
	private Leaderboard leaderboard;
	
	public QuitGame(Player player, Leaderboard leaderboard) {
		this.player = player;
		this.leaderboard = leaderboard;
	}
	
	public void quitGame() {
		int choice = JOptionPane.showConfirmDialog(
				null, 
				"Are you sure you want to quit the game?",
				"Quit Game", 
				JOptionPane.YES_NO_OPTION);
		
		if(choice == JOptionPane.YES_OPTION) {
			
			if(leaderboard.savePlayer(player)) {	//tries to save, read, and write player's data
				//if all of those were successful, show a message that it was successful
				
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
