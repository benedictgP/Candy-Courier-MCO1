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
	@Override
	public void keyTyped(KeyEvent e) {
		if(playerPos.playerMove(e.getKeyChar(), rank.getRank(), 3)) {
			int[] position = playerPos.getPosition();
			panel.setPlayerAt(position[0], position[1]);
			player.addStep();
		}
		
	}

	@Override
	public void keyPressed(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}

}
