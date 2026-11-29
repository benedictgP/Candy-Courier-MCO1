import javax.swing.JOptionPane;

public class CoordinatesMessage {
	public void invalidMove() {
		JOptionPane.showMessageDialog(null, "Invalid Move.");
	}
	
	public void insufficientRank() {
		JOptionPane.showMessageDialog(null, "Not yet rank 3 above.");
	}
	
	public void invalidDestination() {
		JOptionPane.showMessageDialog(null, "Already hit the rank limitations/grid border");
	}
	
}
