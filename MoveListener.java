import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class MoveListener implements KeyListener{
	private Coordinates playerPos;
	private Rank rank;
	private Player player;
	private WorldGridPanel panel;
	private PlayerHome playerHome;
	private Grid grid;
	private House[] houses;
    private Factory[] factories;
	private Inventory inventory;
	private FactoryGridPanel[] factoryGridPanel;
	private EndGame endGame;	//a checker for every turn
	
	public MoveListener(Coordinates playerPos, Rank rank, Player player, 
						WorldGridPanel panel, PlayerHome playerHome, Grid grid,
						House[] houses, Factory[] factories, FactoryGridPanel[] factoryGridPanel, 
						Inventory inventory, EndGame endGame){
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
		this.endGame = endGame;
	}
	
	
	private boolean isFactoryOpen() {
		boolean open = false; //initialized to false, factory is not open
		
		for(int i = 0; i < factoryGridPanel.length && !open; i++) {
			//if any of the factory grid is open, set open to true
			if(factoryGridPanel[i].isVisible()) {
				open = true;
			}
		}
		
		return open;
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
		if(!isFactoryOpen() && playerPos.playerMove(key, rank.getRank(), 3)) {
			int[] position = playerPos.getPosition();
			panel.setPlayerAt(position[0], position[1]);
			player.addStep();
			
			if(playerHome.isPlayerHome(playerPos)) {
				PlayerHomeMessage houseMessages = new PlayerHomeMessage();	//create a local variable of the houseMessages class
				
				if(houseMessages.playerIsHome()){
					rank.updRank(player.getXp());       //updates the rank value
					player.setStarRank(rank.getRank()); //set the star rank of the player 
					player.getXp().updNeededXP(rank);   //calculates the needed XP in order to level up to the next rank
					inventory.updCapacity(rank);        //updates the capacity of the inventory
					player.nextDay();
					panel.setTilesAt(rank.getRank());	//redraw the map
					
					//for debugging purposes
					System.out.println("Current Rank:" + player.getStarRank());
					System.out.println("Current XP:" + player.getXp().getTotalXP());
					System.out.println("Current Inventory capacity: " + inventory.getTotalCapacity());
					
					System.out.println("Day " + player.getDayNumb() + " begins!");	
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
			endGame.endGame(); //checks if the game is already done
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
