import javax.swing.JOptionPane;

public class PlayerHomeMessage {
	public boolean playerIsHome(){
		int choice = JOptionPane.showConfirmDialog(null,
				"You are home. Call it a day?", 
				"You're home!", 
				JOptionPane.YES_NO_OPTION);
		//showConfirmDialog returns int value
		return choice == JOptionPane.YES_OPTION;
	}
	
	
}
