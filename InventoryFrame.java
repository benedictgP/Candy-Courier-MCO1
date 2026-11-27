import java.awt.BorderLayout;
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
	
	public InventoryFrame(Inventory inventory) {
		this.inventory = inventory;
		
		this.setTitle("Player's Inventory");	//title of the player's inventory
		this.setLayout(new BorderLayout());
		
		inventoryModel = new DefaultListModel<String>();  //stores the candy list in a default list model
		inventoryList = new JList<>(inventoryModel);     // creates the interface of the candy list/inventory
		
		inventoryLabel = new JLabel("", SwingConstants.CENTER);
		
		
		this.add(inventoryLabel, BorderLayout.NORTH);
		this.add(new JScrollPane(inventoryList), BorderLayout.CENTER);
		this.add(buildButtonRow(), BorderLayout.SOUTH);
		

		
		this.pack();
		this.setLocationRelativeTo(null); //makes the window center of the screen
		this.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);	//doesn't permanently close the inventory			
	}
	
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
	
	public void openInventory() {
		refreshList();
		this.setVisible(true);
		chooseDroppingOption();
	}
	
	public void refreshList() {
		inventoryModel.clear();
		
		int i = 1;
		String candyEntry;
		
		for(Candy candy : inventory.getInventoryList()) {
			candyEntry = i + "." + candy.getName();
			
			if(candy.getSelectedFlavor() != null) {
				candyEntry += "(" + candy.getSelectedFlavor() + ")";
			}
			
			inventoryModel.addElement(candyEntry);
			i++;
		}
		
		updateSlotLabel();
	}
	
/**
 * 
 */
	@Override
	public void actionPerformed(ActionEvent e) {
		String command = e.getActionCommand();
		
		if(command.equals("CONFIRM")) {
			dropSelected();
		}else if(command.equals("EXIT")) {
			this.setVisible(false);
		}
	}

	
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
	
	private void dropSelected() {
		int[] indices = inventoryList.getSelectedIndices();
		int answer;
		
		if(indices.length == 0) {
			JOptionPane.showMessageDialog(this, "Select a candy first.");
			
		}else {
			answer = JOptionPane.showConfirmDialog(this, "Drop " + indices.length + " candy(s)?",
					"Confirm Drop", JOptionPane.YES_NO_OPTION);
			
			if(answer == JOptionPane.YES_OPTION) {
				inventory.dropCandiesAt(indices);
				refreshList();
			}
		}
	}
	
	private void updateSlotLabel(){
		if(inventory.isFull()) {
			inventoryLabel.setText("Inventory is full! " + "(" + inventory.getTotalCapacity()+ ")");
		}else {
			inventoryLabel.setText("Slots used: " + inventory.getUsedSlots() + 
					"/" + inventory.getTotalCapacity());
		}
		
	}
}
