import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.*;

public class PlayerFrame extends JFrame implements ActionListener{
	private Player player;
	private JButton exitButton;
	private ArrayList<String> playerInfoEntries;
	private JList<String> playerInfoList;
	private JLabel playerInfoLabel;

/**
 * Constructs the player information window
 * @param player
 */
	public PlayerFrame(Player player){
		this.player = player;
		
		this.setTitle("Player's Information");	//title of the player's information window
		this.setLayout(new BorderLayout());
		
		playerInfoLabel = new JLabel("Player Information", SwingConstants.CENTER); 
		playerInfoLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
		
		playerInfoList = new JList<String>(); //creates an empty
		playerInfoList.setFont(new Font("SansSerif", Font.PLAIN, 15));
		
		this.add(playerInfoLabel, BorderLayout.NORTH);
		this.add(playerInfoList, BorderLayout.CENTER);
		this.add(buildButtonRow(), BorderLayout.SOUTH);

		this.pack();
		this.setLocationRelativeTo(null); //makes the window center of the screen
		this.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);	//doesn't permanently close the player frame				
	}
	
/**
* Builds the panel containing the exit button
* @return row the created JPanel that contains the exit button
*/
	private JPanel buildButtonRow(){
		JPanel row = new JPanel();

		exitButton = new JButton("Exit");
		exitButton.setActionCommand("EXIT");
		exitButton.addActionListener(this);
			
		row.add(exitButton);

		return row;	
	}

/**
 * Refresh the player information based on player 
 */
	private void refreshPlayerInfo(){
		
		playerInfoEntries = new ArrayList<String>();
		
		playerInfoEntries.add(" i. Player Name: " + player.getName());
		playerInfoEntries.add(" ii. Total XP: " + player.getXp().getTotalXP() + "XP");
		playerInfoEntries.add(" iii. XP Needed to Reach Next Rank: " + player.getXp().getNeededXP() + "XP" );
		playerInfoEntries.add(" iv. Star Rank: " + player.getStarRank() + "-star");
		playerInfoEntries.add(" v. Total Steps Traveled: " + player.getTotalSteps() + " steps" );
		playerInfoEntries.add(" vi. Day Number: " + player.getDayNumb());
		
		playerInfoList.setListData(playerInfoEntries.toArray(new String[0])); 
	}
/**
* Opens the player's information frame
*/
	public void viewPlayerInfoFrame() {
		refreshPlayerInfo(); //get the latest player information
		this.pack(); //resize to fit
		this.setVisible(true);
	}
	
/**
 * Updates the player day number
 */
	public void playerDayUpdate(int day) {
		JOptionPane.showMessageDialog(null, "Good Day! Today's Day " + day);
	}

/**
* Handles the exit button
* @param e the event triggered by a button click 
*/
	@Override
	public void actionPerformed(ActionEvent e) {
		String command = e.getActionCommand();
			
		if(command.equals("EXIT")) {
			this.setVisible(false); //closes the inventory frame
		}
	}	
	
}