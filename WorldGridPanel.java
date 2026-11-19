import java.awt.Dimension;

import javax.swing.*;

public class WorldGridPanel extends JPanel{
	private DrawWorldGrid worldGrid;
	private PlayerLayer playerLayer;
	
	public WorldGridPanel(Grid grid){	//grid
		worldGrid = new DrawWorldGrid(grid);
		playerLayer = new PlayerLayer();
		
		worldGrid.setBounds(0, 0, 750, 750);	//x, y, width, height
		
		//create the size for playerLabel and worldGrid
		//same size
		worldGrid.setBounds(0, 0, 750, 750);
		playerLayer.setBounds(0, 0, 750, 750);
	
		//set the size of the component as a whole
		this.setPreferredSize(new Dimension(750, 750));
		this.add(playerLayer);	//added first, drawn after worldGrid
		this.add(worldGrid);	//added second, drawn underneath
		this.setLayout(null);
		this.setVisible(true);
	}
	
	public void setTilesAt(int currentRank) {
		worldGrid.setTiles(currentRank);
	}
	
	public void setPlayerAt(int row, int col) {
		playerLayer.updPlayerIconLoc(row, col);
	}
}
