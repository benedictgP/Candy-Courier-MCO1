import java.awt.Dimension;

import javax.swing.*;

public class WorldGridPanel extends JPanel{
	private static final int TILE_SIZE = 50; //50 px
	private static final int TILES = 15;	//15 tiles per row & col
	private static final int FULLSIZE = TILE_SIZE * TILES;	//750 full size of the panel
	private static final int GUIDE_HEIGHT = 30;	//size of the guide row under the world grid
	
	//import the player Icon
	private ImageIcon playerIcon = new ImageIcon("PlayerIcon.png");
	private DrawWorldGrid worldGrid;	//have a variable of the grid layer
	private JLabel playerLayer;	//variable for the player layer
	
	public WorldGridPanel(Grid grid, MainMenu mainMenu){	//grid
		this.setPreferredSize(new Dimension(FULLSIZE, FULLSIZE + GUIDE_HEIGHT));	//750 x 810 pixels
		
		worldGrid = new DrawWorldGrid(grid, mainMenu);
		worldGrid.setBounds(0, 0, FULLSIZE, FULLSIZE + GUIDE_HEIGHT);	//for the world grid
		
		//set the playerIcon as the playerLabel
		playerLayer = new JLabel(playerIcon);
		playerLayer.setSize(TILE_SIZE, TILE_SIZE); //same size with all tiles
		
		
		this.add(playerLayer);	//added first, drawn after worldGrid
		this.add(worldGrid);	//added second, drawn underneath
		this.setLayout(null);	//null for setLayout since its manually set
		this.setVisible(true);
	}
	
	public void setTilesAt(int currentRank) {
		worldGrid.setTiles(currentRank);
	}
	
	public void setPlayerAt(int row, int col) {
		playerLayer.setLocation(col * TILE_SIZE, row * TILE_SIZE);	//x,y multiplied to tile size
																	//makes it positioned at center (7,7)
	}
}


