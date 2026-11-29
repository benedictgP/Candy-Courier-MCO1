import javax.swing.JOptionPane;

public class HouseMessages {
	private House house;
	
	public HouseMessages(House house) {
		this.house = house;
	}
	
	public void alreadyAccomplished() {
		JOptionPane.showMessageDialog(null, "You have already delivered candies in this house.");
	}
	
	public void insufficientCandies() {
		JOptionPane.showMessageDialog(null, "Order cannot be delivered. Please collect more candies.");
	}
	
	public boolean confirmDelivery() {
		int choice = JOptionPane.showConfirmDialog(null,
				"Deliver the candies?", 
				"House" + house.getHouseID(), 
				JOptionPane.YES_NO_OPTION);
		//showConfirmDialog returns int value
		return choice == JOptionPane.YES_OPTION;
	}
	
	public void successfulDelivery() {
		JOptionPane.showMessageDialog(null, "Order complete! Gained " 
					+ house.getToBeCollectedXP() + " XPs!");
	}
	
	public void cancelledDeliver() {
		JOptionPane.showMessageDialog(null, "You chose not to deliver.");
	}
}
	
	
