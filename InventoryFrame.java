import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.event.*;
import javax.swing.*;

public class InventoryFrame extends JFrame implements ActionListener{
	private Inventory inventory; 
	private DefaultListModel<String> inventoryModel; 
	private JList<String> inventoryList;
	private JButton confirmButton;
	private JButton exitButton;
	private JLabel inventoryLabel;

/**
 * Constructs the inventory frame with the inventory 
 * @param inventory collects the candies and store in an ArrayList
 */
	public InventoryFrame(Inventory inventory) {
		this.inventory = inventory;
		
		this.setTitle("Player's Inventory");	//title of the player's inventory
		this.setLayout(new BorderLayout());
		
		inventoryModel = new DefaultListModel<String>();  //manages the candy list 
		inventoryList = new JList<>(inventoryModel);     // creates the interface of the candy list/inventory
		inventoryList.setFont(new Font("SansSerif", Font.PLAIN, 15));
		inventoryLabel = new JLabel("", SwingConstants.CENTER); 
		
		this.add(inventoryLabel, BorderLayout.NORTH);
		inventoryLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
		
		this.add(new JScrollPane(inventoryList), BorderLayout.CENTER);
		this.add(buildButtonRow(), BorderLayout.SOUTH);
		
		

		this.pack();
		this.setLocationRelativeTo(null); //makes the window center of the screen
		this.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);	//doesn't permanently close the inventory			
	}

/**
 * Builds the panel containing the inventory's action buttons
 * @return row the created JPanel that contains the confirm and exit buttons
 */
	private JPanel buildButtonRow(){
		JPanel row = new JPanel();
		
		confirmButton = new JButton("Drop Selected");
		confirmButton.setActionCommand("CONFIRM");
		confirmButton.addActionListener(this);
		
		exitButton = new JButton("Exit Inventory");
		exitButton.setActionCommand("EXIT");
		exitButton.addActionListener(this);
	
		row.add(confirmButton);
		row.add(exitButton);
		
		return row;	
	}

/**
 * Opens the inventory 
 */
	public void openInventory() {
		refreshList();
		this.setVisible(true);
		chooseDroppingOption();
	}
	
/**
 * Refresh the inventoryListModel by adding the candy entries from the inventory
 */
	public void refreshList() {
		inventoryModel.clear(); //clear the stored candy in order to properly present in a numbered list
							    //based on the availableCandies in the inventory 
		
		int i = 1;
		String candyEntry;
		
		for(Candy candy : inventory.getInventoryList()) {
			candyEntry = i + "." + candy.getName();
			
			if(candy.getSelectedFlavor() != null) {
				candyEntry += "(" + candy.getSelectedFlavor() + ")";
			}
			
			inventoryModel.addElement(candyEntry); //add the candies located in the inventory into the model
			i++;
		}
		
		updateSlotLabel();
	}
	
/**
 * Handles the inventory buttons based on the event's action command
 * @param e the event triggered by a button click 
 */
	@Override
	public void actionPerformed(ActionEvent e) {
		String command = e.getActionCommand();
		
		if(command.equals("CONFIRM")) {
			dropSelected(); //confirms the dropping of candies
		}else if(command.equals("EXIT")) {
			this.setVisible(false); //closes the inventory frame
		}
	}

/**
 * 	Creates an option pane where player can choose between multiple candy dropping 
 *  or single candy dropping option
 */
	private void chooseDroppingOption() {
		int choice = askDroppingMode();
		
		if(choice!= JOptionPane.CLOSED_OPTION) {
			inventoryList.clearSelection();
		
			if(choice == 1) {
				inventoryList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION); //player inventory can pickup multiple candies
				this.setTitle("Player's Inventory = MULTIPLE");
			}else {
				inventoryList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); //player inventory can pickup one candy at a time
				this.setTitle("Player's Inventory = SINGLE");
			}
		}
	}
/**
 * Returns the integer value of the selected dropping mode between Single and Multiple
 * @return the dropping mode
 */
	private int askDroppingMode(){
		String[] options = {"Single", "Multiple"};
		int mode = JOptionPane.showOptionDialog(
						null, //set to null since there is no component
						"How do you want to drop the candies?", //message for dropping candies
						"Dropping Mode", 
						JOptionPane.DEFAULT_OPTION,
						JOptionPane.QUESTION_MESSAGE, 
						null, //no icons set for the option pane
						options,
						options[0]);
		
		return mode;
	}

/**
 * Drops the candies by getting the array of all selected candy rows
 */
	private void dropSelected() {
		int[] indices = inventoryList.getSelectedIndices();
		int answer;
		
		if(indices.length == 0) {
			JOptionPane.showMessageDialog(this, "Select a candy first."); //message in case there is no candy selected yet
			
		}else {
			answer = JOptionPane.showConfirmDialog(this, "Drop " + indices.length + " candy(s)?",
					"Confirm Drop", JOptionPane.YES_NO_OPTION); //confirmation message before dropping
			
			if(answer == JOptionPane.YES_OPTION) {
				inventory.dropCandiesAt(indices); //performs the dropping of candies in the inventory 
				refreshList(); //refresh the presented inventoryList based on the inventory 
			}
		}
	}
/**
 * Updates the inventory label on the current state of the slots, indicates if the inventory is full
 * or the remaining slots over the total capacity
 */
	private void updateSlotLabel(){
		if(inventory.isFull()) {
			inventoryLabel.setText("Inventory is full! " + "(" + inventory.getTotalCapacity()+ ")");
		}else {
			inventoryLabel.setText("Slots used: " + inventory.getUsedSlots() + 
					"/" + inventory.getTotalCapacity());
		}
		
	}
}
