import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.*;

public class FactoryGridPanel extends JFrame implements ActionListener{
	private static final int SIZE = 10;
	private JButton[][] tiles = new JButton[SIZE][SIZE];
	private boolean[][] selected = new boolean[SIZE][SIZE];		//boolean for storing the picked up candies using multiple select
	private boolean multipleSelect = false;		//boolean if player chose to pick multiples candies
	private JButton confirmButton;		//button for confirming the picked up candies
	private JButton exitButton;			//button for exiting the factory
	private FactoryGrid factoryGrid;
	private Inventory inventory;
	private InventoryFrame inventoryFrame; //for debugging
	private int currentRank;
	
//constructor
//sets a title for the factory grid, and adds the tile in the center
//and the buttons at the bottom
/**
* FactoryGridPanel 
* @param factoryGrid
* @param inventory
*/
	public FactoryGridPanel(FactoryGrid factoryGrid, Inventory inventory, InventoryFrame inventoryFrame) {
		this.setTitle("Factory Grid");	//title of the factory grid panel
		this.factoryGrid = factoryGrid;
		this.inventory = inventory;
		this.inventoryFrame = inventoryFrame;
		
		this.setLayout(new BorderLayout());
		this.add(buildTileGrid(), BorderLayout.CENTER);
		this.add(buildButtonRow(), BorderLayout.SOUTH);
		
		this.pack();
		this.setLocationRelativeTo(null); //makes the window center of the screen
		this.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);	//doesn't permanently close the grid
	}
	
	//create the factory grid tiles
	private JPanel buildTileGrid() {
		JPanel gridArea = new JPanel(new GridLayout(SIZE, SIZE, 1, 1)); //x,y,spacings
		for(int r = 0; r < SIZE; r++) {
			for(int c = 0; c < SIZE; c++) {
				JButton candyTile = new JButton();
				candyTile.setPreferredSize(new Dimension(60, 60));
				candyTile.setActionCommand(r + "," + c);
				candyTile.addActionListener(this);
				tiles[r][c] = candyTile;
				gridArea.add(candyTile);
			}
		}
		return gridArea;
	}
	
	//create the buttons under the factory grid
	//for confirming whether the player is done picking up candies and exit the factory
	private JPanel buildButtonRow() {
		JPanel row = new JPanel();
		confirmButton = new JButton("Pick up selected");
		confirmButton.setActionCommand("CONFIRM");
		confirmButton.addActionListener(this);
		exitButton = new JButton("Exit Factory");
		exitButton.setActionCommand("EXIT");
		exitButton.addActionListener(this);
		row.add(confirmButton);
		row.add(exitButton);
		
		return row;
	}
	
	//called when player lands on a factory, decides if they want to enter factory or not
	//if player enters the factory, they will be asked of whether to pick single/multiple
	public void enterFactory(int currentRank, int currentDay) {
		//ask the player if they want to enter the factory
		int enter = JOptionPane.showConfirmDialog(null, "Enter the factory?", "Factory",
				JOptionPane.YES_NO_OPTION);
		
		
		if(enter == JOptionPane.YES_OPTION) {	//if answer is yes
			this.currentRank = currentRank;
			factoryGrid.refreshIfNewDay(currentRank, currentDay);
			
			if(chooseMode()) {
				this.setVisible(true);
			}
		}
	}
	
	private boolean chooseMode() {
		boolean chosen = false;
		int choice = askPickupMode();
		
		if(choice != JOptionPane.CLOSED_OPTION) {
			if(choice == 1) {
				multipleSelect = true;
			}else {
				multipleSelect = false;
			}
			
			selected = new boolean[SIZE][SIZE];
			confirmButton.setVisible(multipleSelect);
			refreshTiles();
			chosen = true;
		}
		return chosen;
	}
	
	
	//asks the player the option they want to pickup the candy
	private int askPickupMode() {
		String[] options = {"Single", "Multiple"};
		int mode = JOptionPane.showOptionDialog(
				null, //set to null since no component
				"How do you want to pick up candies?",	//message
				"Pickup mode",	//title of the option pane
				JOptionPane.DEFAULT_OPTION,	//customize the options
				JOptionPane.QUESTION_MESSAGE, //a quesstion message type
				null, //set to null since no icons set for the option pane
				options, //customized options
				options[0]);	//initial value of the option
		
			
		
		return mode;
	}
	//called when the player enters the factory
	public void showGrid(int currentRank, int currentDay) {
		this.currentRank = currentRank;
		factoryGrid.refreshIfNewDay(currentRank, currentDay);	//only refills on a new day
		refreshTiles();
		this.setVisible(true);	//window appears after refresh
	}
	
	//draw the tiles
	private void refreshTiles() {
		for(int r = 0; r < SIZE; r++) {
			for(int c = 0; c < SIZE; c++) {
				JButton tile = tiles[r][c];
				
				if(factoryGrid.insideOfRank(r, c) > currentRank) {
					//locks the tiles out of player's current rank
					tile.setText("");
					tile.setBackground(Color.BLACK);
					tile.setEnabled(false);
				}
				else {
					tile.setEnabled(true);
					Candy candy = factoryGrid.getCandy(r, c);	//get the candy inside the tail (if there is one)
					
					if(candy == null) {
						emptyTile(tile);
					}
					else {
						String candySymbol = candy.getSymbol();	//get the symbol of the candy
						if(candy.getSelectedFlavor() != null) {	//if the candy has a flavor
							candySymbol = candySymbol + "." + factoryGrid.flavorCode(candy.getSelectedFlavor());
						}
						
						//set the candy symbol to the specific tile
						tile.setText(candySymbol);
						if(selected[r][c]) {	//if it is selected using the multiple option, highlight first all the candies before confirming
							tile.setBackground(Color.yellow);
						}else {
							tile.setBackground(Color.pink);
						}
					}
				}
			}
		}
	}
	
	//empties the tile when player clicks it
	private void emptyTile(JButton tile) {
		tile.setText("");
		tile.setBackground(Color.LIGHT_GRAY); //it means tile is already empty
		tile.setEnabled(true);
	}
	
	//------------ ACTION PERFORMED ----------
	@Override
	public void actionPerformed(ActionEvent e) {
		String command = e.getActionCommand();
		
		if(command.equals("EXIT")) {
			this.setVisible(false);
		}else if(command.equals("CONFIRM")) {
			pickMultiple();
		}else {
			String[] tileCoords = command.split(",");
			
			//convert the string coordinates to int and pass it to a method
			int row = Integer.parseInt(tileCoords[0]);
			int col = Integer.parseInt(tileCoords[1]);
			tileClicked(row, col);
		}
	}
	
	//handles the tile clicked and inventory accessing
	//is based on the picking option (single/multiple)
	private void tileClicked(int row, int col) {
		Candy candy = factoryGrid.getCandy(row, col);
		
		if(candy != null) {
			boolean pickedUp = false;
			
			//if player chose multiple select
			if(multipleSelect) {
				selected[row][col] = !selected[row][col]; 
			}
			else {
				pickedUp = pickSingle(row, col, candy);
			}
			refreshTiles();
			
			if(pickedUp) {
				askToContinue();
			}
		}
	}
	
	//if player chose the single option
	private boolean pickSingle(int row, int col, Candy candy) {
		boolean pickedUp = false;
		
		//if the candy can still fit in the player's inventory
		if(inventory.canFitInInventory(candy)) {
			factoryGrid.pickupAt(row + "," + col);
			pickedUp = inventory.accessInventory(candy);
		}
		else {
			JOptionPane.showMessageDialog(this, "Inventory is full.");
		}
		
		inventoryFrame.openInventory();
		return pickedUp;
	}
	
	//if player chose the multiple option
	private void pickMultiple() {
		ArrayList<Candy> chosen = collectSelected();
		boolean pickedUp = false;
		
		if(chosen.size() == 0) {
			JOptionPane.showMessageDialog(this, "Select at least one candy first.");
			
		}else if(inventory.canFitInInventory(chosen)) {
			removeSelectedFromGrid();
			pickedUp = inventory.accessInventory(chosen);
		}
		else {
			JOptionPane.showMessageDialog(this, "Not enough space for all selected candies");
		}
		
		refreshTiles();
		inventoryFrame.openInventory();
		
		if(pickedUp) {
			askToContinue();
		}
	}
	
	//called when player picks a candy from the grid
	private ArrayList<Candy> collectSelected(){
		ArrayList<Candy> chosenCandies = new ArrayList<Candy>();
		
		for(int r = 0; r < SIZE; r++) {
			for(int c = 0; c < SIZE; c++) {
				//if multiple option is selected and a tile is not empty
				if(selected[r][c] && factoryGrid.getCandy(r, c) != null) {
					chosenCandies.add(factoryGrid.getCandy(r, c));
				}
			}
		}
		
		return chosenCandies;
	}
	
	//once a candy is picked up, the button/tile is emptied out
	private void removeSelectedFromGrid() {
		for(int r = 0; r < SIZE; r++) {
			for(int c = 0; c < SIZE; c++) {
				if(selected[r][c]) {
					if(factoryGrid.getCandy(r, c) != null) {
						factoryGrid.pickupAt(r + "," + c);
					}
					selected[r][c] = false;
				}
			}
		}
	}
	
	//called when player is done picking candies
	public void askToContinue() {
		int answer = JOptionPane.showConfirmDialog(this, "Continue picking up candies?",
						"Factory", JOptionPane.YES_NO_OPTION);
		
		if(answer == JOptionPane.YES_OPTION) {
			if(!chooseMode()) {
				this.setVisible(false);
			}
		}
		else{
			this.setVisible(false);
		}
		
		//presents the list of candies in the command prompt for debugging purposes
		inventory.displayInventory();
	}
}
