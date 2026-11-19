import java.awt.Dimension;
import java.awt.GridLayout;

import javax.swing.*;

public class PlayerLayer extends JPanel{
	private static final int SIZE = 15;	//15x15 grid size
	private JLabel[][] tiles = new JLabel[SIZE][SIZE];	//treat the tiles as 2d labels
	private int playerHomeRow = 7;
	private int playerHomeCol = 7;
	
	//import the player Icon
	private ImageIcon playerIcon = new ImageIcon("PlayerIcon.png");
	
	PlayerLayer(){
		this.setLayout(new GridLayout(15, 15, 0, 0)); //rows, columns, horizontal spacing, vertical spacing]
		this.setOpaque(false);	//set to false so the world map underneath can be seen
		
		for(int r = 0; r < 15; r++) {
			for(int c = 0; c < 15; c++) {
				JLabel emptyCell = new JLabel();
				emptyCell.setOpaque(false);
				tiles[r][c] = emptyCell;	//assign the empty cell to the tiles
				this.add(emptyCell);	//add the emptyCell to the panel
			}
		}
		//assign the playerIcon to the center
		tiles[playerHomeRow][playerHomeCol].setIcon(playerIcon);	
	}
	
	//this function updates the interface
	//moves the  playerIcon from the old coordinate of the player, 
	//to the new coordinate of the player
	
	public void updPlayerIconLoc(int newRow, int newCol) {
		//delete first the icon from the past coordinate
		tiles[playerHomeRow][playerHomeCol].setIcon(null);
		tiles[newRow][newCol].setIcon(playerIcon);	//move the icon to new coordinate
		
		//update the playerHomeRow and Col variable
		//will be the one to be deleted later once player moves
		playerHomeRow = newRow;
		playerHomeCol = newCol;
	}
}
