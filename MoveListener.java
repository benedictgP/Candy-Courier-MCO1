import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class MoveListener implements KeyListener{
	private Coordinates playerPos;
	private Rank rank;
	private Player player;
	private WorldGridPanel panel;
	
	public MoveListener(Coordinates playerPos, Rank rank, Player player, WorldGridPanel panel){
		this.playerPos = playerPos;
		this.rank = rank;
		this.player = player;
		this.panel = panel;
	}
	
	//this is the only method of KeyListener used
	//for letter keys
	@Override
	public void keyTyped(KeyEvent e) {
		//convert the given key to uppercase
		char key = Character.toUpperCase(e.getKeyChar());
		
		//check if the player moved or not
		//also checks if player's move is valid
		//done before updating the playerLabel
		if(playerPos.playerMove(key, rank.getRank(), 3)) {
			int[] position = playerPos.getPosition();
			panel.setPlayerAt(position[0], position[1]);
			player.addStep();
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
