import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class FactoryGridPanel extends JFrame implements ActionListener{
	private static final int SIZE = 10;
	private JButton[][] tiles = new JButton[SIZE][SIZE];
	private FactoryGrid factoryGrid;
	private Inventory inventory;
	private int currentRank;
	
	public FactoryGridPanel(FactoryGrid factoryGrid, Inventory inventory) {
		this.setTitle("Factory Grid");
		this.factoryGrid = factoryGrid;
		this.inventory = inventory;
		
		this.setLayout(new GridLayout(SIZE, SIZE, 1, 1));	//x,y,spacings
		
		for(int r = 0; r < SIZE; r++) {
			for(int c = 0; c < SIZE; c++) {
				JButton candyTile = new JButton();
				candyTile.setPreferredSize(new Dimension(60, 60));
				candyTile.setActionCommand(r + "," + c);
				candyTile.addActionListener(this);
				tiles[r][c] = candyTile;
				this.add(candyTile);
			}
		}
		
		this.pack();
		this.setLocationRelativeTo(null); //makes the window center of the screen
		this.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
	}
	
	//called when the player enters the factory
	public void showGrid(int currentRank, int currentDay) {
		this.currentRank = currentRank;
		factoryGrid.refreshIfNewDay(currentRank, currentDay);	//only refills on a new day
		refreshTiles();
		this.setVisible(true);	//window appears after refresh
	}
	
	private void refreshTiles() {
		for(int r = 0; r < SIZE; r++) {
			for(int c = 0; c < SIZE; c++) {
				JButton tile = tiles[r][c];
				
				if(factoryGrid.insideOfRank(r, c) > currentRank) {
					tile.setText("");
					tile.setBackground(Color.BLACK);
					tile.setEnabled(false);
				}
				else {
					tile.setEnabled(true);
					Candy candy = factoryGrid.getCandy(r, c);	//get the candy inside the tail (if there is one)
					
					if(candy == null) {
						tile.setText("");
						tile.setBackground(Color.LIGHT_GRAY); //it means tile is already empty
					}
					else {
						String candyName = candy.getSymbol();
						if(candy.getSelectedFlavor() != null) {
							candyName = candyName + "." + factoryGrid.flavorCode(candy.getSelectedFlavor());
						}
						
						tile.setText(candyName);
						tile.setBackground(Color.pink);
					}
				}
			}
		}
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		String[] rowColIdentify = e.getActionCommand().split(",");
		int row = Integer.parseInt(rowColIdentify[0]);
		int col = Integer.parseInt(rowColIdentify[1]);
		
		Candy candyLoc = factoryGrid.getCandy(row, col);
		
		if(candyLoc != null) {
			if(inventory.canFitInInventory(candyLoc)) {
				factoryGrid.pickupAt(e.getActionCommand());
				inventory.accessInventory(candyLoc);
			}
			else {
				System.out.println("Inventory is full.");
			}
			refreshTiles();
		}
	}

}
