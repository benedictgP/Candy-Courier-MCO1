import java.awt.Dimension;

import javax.swing.*;

public class WorldGridPanel extends JPanel{
	private static final int TILE_SIZE = 50; //50 px
	private static final int TILES = 15;	//15 tiles per row & col
	private static final int FULLSIZE = TILE_SIZE * TILES;	//750
															//full size of the panel
	//import the player Icon
	private ImageIcon playerIcon = new ImageIcon("PlayerIcon.png");
	private DrawWorldGrid worldGrid;	//have a variable of the grid layer
	private JLabel playerLabel;	//variable for the player icon (as JLabel)
	
	public WorldGridPanel(Grid grid){	//grid
		this.setPreferredSize(new Dimension(FULLSIZE, FULLSIZE));	//for the panel
		
		worldGrid = new DrawWorldGrid(grid);
		worldGrid.setBounds(0, 0, FULLSIZE, FULLSIZE);	//for the world grid
		
		//set the playerIcon as the playerLabel
		playerLabel = new JLabel(playerIcon);
		playerLabel.setSize(TILE_SIZE, TILE_SIZE); //same size with all tiles
		
		
		this.add(playerLabel);	//added first, drawn after worldGrid
		this.add(worldGrid);	//added second, drawn underneath
		this.setLayout(null);	//null for setLayout since its manually set
		this.setVisible(true);
	}
	
	public void setTilesAt(int currentRank) {
		worldGrid.setTiles(currentRank);
	}
	
	public void setPlayerAt(int row, int col) {
		playerLabel.setLocation(col * TILE_SIZE, row * TILE_SIZE);	//x,y multiplied to tile size
																	//makes it positioned at center (7,7)
	}
}
