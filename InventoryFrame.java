import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.event.*;

import javax.swing.*;

public class InventoryFrame extends JFrame implements ActionListener, ListSelectionListener{
	private ArrayList<String> availableCandies;
	private DefaultListModel<String> inventoryModel;
	private JList<String> inventoryList;
	
	private boolean multipleDrop = false;
	private JButton confirmButton;		           //button for confirming the candies that will be dropped
	private JButton exitButton;
	
	private Inventory inventory;
	private int currentRank;
	
	public InventoryFrame(Inventory inventory) {
		this.inventory = inventory;
		
		this.setTitle("Player's Inventory");	//title of the player's inventory
		this.setLayout(new BorderLayout());
		
		inventoryModel = new DefaultListModel<String>();  //stores the candy list in a default list model
		inventoryList = new JList<>(inventoryModel);     // creates the interface of the candy list/inventory
		
		inventoryList.addListSelectionListener(new ListSelectionListener() {
			
			public void valueChanged(ListSelectionEvent e) {
				System.out.println(inventoryList.getSelectedIndex());
				System.out.println(inventoryList.getSelectedValue());
				
			}
		});
		
		updJListInventory(inventory.getInventoryList());
		
		
		this.add(new JScrollPane(inventoryList), BorderLayout.CENTER);
		this.add(buildButtonRow(), BorderLayout.SOUTH);
		
		this.pack();
		this.setLocationRelativeTo(null); //makes the window center of the screen
		this.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);	//doesn't permanently close the grid
	}
	
	private JPanel buildButtonRow(){
		JPanel row = new JPanel();
		confirmButton = new JButton("Dropping of candies confirmed");
		confirmButton.setActionCommand("CONFIRM");
		confirmButton.addActionListener(this);
		exitButton = new JButton("Exit Inventory");
		exitButton.setActionCommand("Exit Inventory");
		exitButton.addActionListener(this);
		row.add(confirmButton);
		row.add(exitButton);
		
		return row;
		
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		String command = e.getActionCommand();
		
		if(command.equals("CONFIRM")){
			
			if (chooseDroppingOption()) {
				
			}
		}else if(command.equals("Exit Inventory")) {
			this.setVisible(false);
		}
		
	}
	
	@Override
	

	private boolean chooseDroppingOption() {
		int choice = askDroppingMode();
		
		if(choice == JOptionPane.CLOSED_OPTION) {
			return false;
		}
		
		if(choice == 1) {
			multipleDrop = true;
		}else {
			multipleDrop = false;
		}
		
		return chosen;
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
	
	
	public void updJListInventory(ArrayList<Candy> inventory){
		
		inventoryModel.clear();
		
		int i = 1; //for numbered list purposes
		
		for (Candy acquiredCandy : inventory){
			
			String candyEntry = i + ". " +  acquiredCandy.getName();
			
			//checks if the candy has a flavor, and displays if yes
			if(acquiredCandy.getSelectedFlavor() != null) {
				candyEntry += "(" + acquiredCandy.getSelectedFlavor() + ")";
			}
				
			inventoryModel.addElement(candyEntry);
			i++;
		}
		
		
		inventoryModel.addElement("1. Gummy (Strawberry)");
		inventoryModel.addElement("2. Lollipop (Cherry)");
		inventoryModel.addElement("3. Yema");
		inventoryModel.addElement("4. Candy Corn");

	}
	
	
}
