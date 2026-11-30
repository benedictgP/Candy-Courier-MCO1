import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DrawWorldGrid extends JPanel implements ActionListener{
	private static final int SIZE = 15;	//15x15 grid size
	private JLabel[][] tiles = new JLabel[SIZE][SIZE];	//treat the tiles as 2d labels
	private Grid grid;
	private MainMenu mainMenu;		//added main menu variable
	
	//import the tiles
	//import the grassTile
	private ImageIcon grassTile = new ImageIcon("GrassTile.png");
	
	//import the houses
	private ImageIcon houseA = new ImageIcon("HouseA.png");
	private ImageIcon houseB = new ImageIcon("HouseB.png");
	private ImageIcon houseC = new ImageIcon("HouseC.png");
	private ImageIcon houseD = new ImageIcon("HouseD.png");
	private ImageIcon houseE = new ImageIcon("HouseE.png");
	private ImageIcon houseF = new ImageIcon("HouseF.png");
	private ImageIcon houseG = new ImageIcon("HouseG.png");
	private ImageIcon houseH = new ImageIcon("HouseH.png");
	private ImageIcon houseI = new ImageIcon("HouseI.png");
	private ImageIcon houseJ = new ImageIcon("HouseJ.png");
	private ImageIcon houseK = new ImageIcon("HouseK.png");
	private ImageIcon houseL = new ImageIcon("HouseL.png");
	private ImageIcon houseM = new ImageIcon("HouseM.png");
	private ImageIcon houseN = new ImageIcon("HouseN.png");
	private ImageIcon houseO = new ImageIcon("HouseO.png");
	private ImageIcon houseP = new ImageIcon("HouseP.png");
	
	//import playerHome Tile
	private ImageIcon playerHomeTile = new ImageIcon("PlayerHomeTile.png");
	
	//import the factories
	private ImageIcon factory1 = new ImageIcon("Factory1.png");
	private ImageIcon factory2 = new ImageIcon("Factory2.png");
	private ImageIcon factory3 = new ImageIcon("Factory3.png");
	private ImageIcon factory4 = new ImageIcon("Factory4.png");
	private ImageIcon factory5 = new ImageIcon("Factory5.png");
	private ImageIcon factory6 = new ImageIcon("Factory6.png");
	private ImageIcon factory7 = new ImageIcon("Factory7.png");
	private ImageIcon factory8 = new ImageIcon("Factory8.png");
	private ImageIcon factory9 = new ImageIcon("Factory9.png");
	private ImageIcon factoryX = new ImageIcon("FactoryX.png");
	
	//grid is passed, will contain the coordinates
	public DrawWorldGrid(Grid grid, MainMenu mainMenu){
		this.grid = grid;
		this.mainMenu = mainMenu;
		
		this.setLayout(new BorderLayout());
		this.add(createWorldGrid(), BorderLayout.CENTER);
		this.add(createBottomPanel(), BorderLayout.SOUTH);
		
	}
	
	
	public JPanel createWorldGrid() {
		JPanel worldGrid = new JPanel(new GridLayout(SIZE, SIZE, 0, 0)); //x,y,spacings
		
		for(int r = 0; r < SIZE; r++) {	//rows
			for(int c = 0; c < SIZE; c++) {	//columns
				JLabel tile = new JLabel();
				tile.setOpaque(true);
				tile.setPreferredSize(new Dimension(50, 50));	//set the size for the tile
				tiles[r][c] = tile;	//assign the tile to the tiles array
				worldGrid.add(tile);	//add the tile to the panel
			}
		}
		return worldGrid;
	}
	
	public JPanel createBottomPanel() {
		JPanel bottomPanel = new JPanel(new GridLayout(1,2));
		
		bottomPanel.setPreferredSize(new Dimension(750, 30));
		
		bottomPanel.add(createGuidePanel());
		bottomPanel.add(createExitPanel());
		
		return bottomPanel;
	}
	
	public JPanel createGuidePanel() {
		JPanel guideRow = new JPanel(new GridLayout(2,1));
		guideRow.add(new JLabel("         Controls: Up: W | Left: A | Down: S | Right: D", SwingConstants.LEFT));
		guideRow.add(new JLabel("         For Rank +3! : NW: I | SW: K   | SE: L   | NE: O", SwingConstants.LEFT));
		guideRow.setBorder(BorderFactory.createLineBorder(Color.black));
		
		return guideRow;
	}
	
	//create the panel for the exit button
	public JPanel createExitPanel() {
		JPanel exitPanel = new JPanel(new FlowLayout());
		
		JLabel exitMessage = new JLabel("To exit, click Exit button.");
		JButton exitButton = new JButton("Exit");
		
		exitButton.setFocusable(false);
		exitButton.setPreferredSize(new Dimension(60, 20));
		exitButton.addActionListener(this);		//add an action listener here for the button
		
		exitPanel.add(exitMessage);
		exitPanel.add(exitButton);
		
		exitPanel.setBorder(BorderFactory.createLineBorder(Color.black));
		
		return exitPanel;
	}
	
	//checks the rank of the tiles
	//same function with the method insideOfRank of Coordinates
	private int tileRankChecker(int row, int col) {
		if(row >= 4 && row <= 10 && col >= 4 && col <= 10){
            return 0;
        }else if(row >= 3 && row <= 11 && col >= 3 && col <= 11){
            return 1;
        }else if(row >= 2 && row <= 12 && col >= 2 && col <= 12){
            return 2;
        }else if(row >= 1 && row <= 13 && col >= 1 && col <= 13){
            return 3;
        }else if(row >= 0 && row <= 14 && col >= 0 && col <= 14){
            return 4;
        }
        return -1;  //if invalid
	}
	
	//will be called every brand new day (blocks out the other tiles based on rank needed)
	public void setTiles(int currentRank) {
		//run through all the tiles
		for(int r = 0; r < 15; r++) {
			for(int c = 0; c < 15; c++) {
				tiles[r][c].setEnabled(true);
				
				if(tileRankChecker(r, c) > currentRank) {
					tiles[r][c].setIcon(null);
					tiles[r][c].setBackground(Color.black);
					tiles[r][c].setEnabled(false);
				}else if(r == 7 && c == 7) {
					tiles[r][c].setIcon(playerHomeTile);
				}else if(grid.houseAt(r, c) != -1) {
					if(r == 5 && c == 5) {
						tiles[r][c].setIcon(houseA);
					}
					else if(r == 9 && c == 6) {
						tiles[r][c].setIcon(houseB);
					}
					else if(r == 7 && c == 10) {
						tiles[r][c].setIcon(houseC);
					}
					else if(r == 11 && c == 9) {
						tiles[r][c].setIcon(houseD);
					}
					else if(r == 2 && c == 8) {
						tiles[r][c].setIcon(houseE);
					}
					else if(r == 12 && c == 3) {
						tiles[r][c].setIcon(houseF);
					}
					else if(r == 6 && c == 2) {
						tiles[r][c].setIcon(houseG);
					}
					else if(r == 8 && c == 12) {
						tiles[r][c].setIcon(houseH);
					}
					else if(r == 1 && c == 4) {
						tiles[r][c].setIcon(houseI);
					}
					else if(r == 4 && c == 1) {
						tiles[r][c].setIcon(houseJ);
					}
					else if(r == 10 && c == 1) {
						tiles[r][c].setIcon(houseK);
					}
					else if(r == 13 && c == 6) {
						tiles[r][c].setIcon(houseL);
					}
					else if(r == 13 && c == 13) {
						tiles[r][c].setIcon(houseM);
					}
					else if(r == 3 && c == 14) {
						tiles[r][c].setIcon(houseN);
					}
					else if(r == 14 && c == 0) {
						tiles[r][c].setIcon(houseO);
					}
					else if(r == 14 && c == 10) {
						tiles[r][c].setIcon(houseP);
					}
					
				}else if(grid.factoryAt(r, c) != -1) {
					if(r == 4 && c == 10) {
						tiles[r][c].setIcon(factory1);
					}
					else if(r == 10 && c == 4) {
						tiles[r][c].setIcon(factory2);
					}
					else if(r == 3 && c == 3) {
						tiles[r][c].setIcon(factory3);
					}
					else if(r == 12 && c == 12) {
						tiles[r][c].setIcon(factory4);
					}
					else if(r == 1 && c == 11) {
						tiles[r][c].setIcon(factory5);
					}
					else if(r == 13 && c == 7) {
						tiles[r][c].setIcon(factory6);
					}
					else if(r == 6 && c == 13) {
						tiles[r][c].setIcon(factory7);
					}
					else if(r == 7 && c == 1) {
						tiles[r][c].setIcon(factory8);
					}
					else if(r == 0 && c == 0) {
						tiles[r][c].setIcon(factory9);
					}
					else if(r == 14 && c == 2) {
						tiles[r][c].setIcon(factoryX);
					}
					
				}else {
					tiles[r][c].setIcon(grassTile);
				}
			}
		}
	}

	//catches the action (once button is clicked)
	//closes the world grid, and open up the main menu
	@Override
	public void actionPerformed(ActionEvent e) {
		SwingUtilities.getWindowAncestor(this).setVisible(false);
		
		//enable the main menu everytime exit button is clicked
		mainMenu.setEnabled(true);
		mainMenu.openMenu();
	}
}
