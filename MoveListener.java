import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.*;

public class MoveListener implements KeyListener{
	private Coordinates playerPos;
	private Rank rank;
	private Player player;
	private WorldGridPanel panel;
	private PlayerHome playerHome;
	private Scanner sc = new Scanner(System.in);
	private Grid grid;
	private House[] houses;
    private Factory[] factories;
	private Inventory inventory;
	private FactoryGridPanel[] factoryGridPanel;
	private PlayerFrame playerInfoFrame;
	private ViewOrdersFrame viewOrdersFrame;
	
	public MoveListener(Coordinates playerPos, Rank rank, Player player, 
						WorldGridPanel panel, PlayerHome playerHome, Grid grid,
						House[] houses, Factory[] factories, FactoryGridPanel[] factoryGridPanel, Inventory inventory, 
						PlayerFrame playerInfoFrame, ViewOrdersFrame viewOrdersFrame){ //DEBUGGING DELETE UNECCESSARY
		this.playerPos = playerPos;
		this.rank = rank;
		this.player = player;
		this.panel = panel;
		this.playerHome = playerHome;
		this.grid = grid;
		this.houses = houses;
		this.factories = factories;
		this.factoryGridPanel = factoryGridPanel;
		this.inventory = inventory;
		this.playerInfoFrame = playerInfoFrame;
		this.viewOrdersFrame = viewOrdersFrame;
	}
	
	//this is the only method of KeyListener used
	//for letter keys
	@Override
	public void keyTyped(KeyEvent e) {
		//convert the given key to upper case
		char key = Character.toUpperCase(e.getKeyChar());
		
		//check if the player moved or not
		//also checks if player's move is valid
		//done before updating the playerLabel
		if(playerPos.playerMove(key, rank.getRank(), 3)) {
			int[] position = playerPos.getPosition();
			panel.setPlayerAt(position[0], position[1]);
			player.addStep();
			
			if(playerHome.isPlayerHome(playerPos)) {
				System.out.print("You are home. Call it a day? [Y/N]: ");
				String answer = sc.nextLine().trim();
				
				if(answer.equalsIgnoreCase("Y")){
					rank.updRank(player.getXp());       //updates the rank value
					player.setStarRank(rank.getRank()); //set the star rank of the player 
					player.getXp().updNeededXP(rank);   //calculates the needed XP in order to level up to the next rank
					inventory.updCapacity(rank);        //updates the capacity of the inventory
					player.nextDay();
					
					//for debugging purposes
					
				
					viewOrdersFrame.viewOrdersFrame();
					
					System.out.println("Current Rank:" + player.getStarRank());
					System.out.println("Current XP:" + player.getXp().getTotalXP());
					System.out.println("Current Inventory capacity: " + inventory.getTotalCapacity());
					
					System.out.println("Day " + player.getDayNumb() + " begins!");
					
					playerInfoFrame.viewPlayerInfoFrame();
					
					
				}
			}
			else if(grid.houseAt(position[0], position[1]) != -1) {
				playerPos.checkIfHouse(grid, houses, inventory, player, rank.getRank(), player.getDayNumb());
			}
			else if(grid.factoryAt(position[0], position[1]) != -1) {
				//playerPos.checkIfFactory(grid, factories, rank.getRank(), player.getDayNumb());
				int factoryIndex = grid.factoryAt(position[0], position[1]);
				factoryGridPanel[factoryIndex].enterFactory(rank.getRank(), player.getDayNumb());
			}
		}
	}

	//other methods are ignored since we are only using letter keys
	@Override
	public void keyPressed(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}

}
