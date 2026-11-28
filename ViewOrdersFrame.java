import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;


public class ViewOrdersFrame extends JFrame implements ActionListener{
	private ViewOrders viewOrders;
	private Player player; 
	private DefaultListModel<String> orderInfoModel;
	private JList<String> orderInfoList;
	private JButton exitButton;
	private JLabel viewOrdersLabel;
	
/**
 * 	
 * @param viewOrders
 */
	public ViewOrdersFrame(ViewOrders viewOrders, Player player){
		this.viewOrders = viewOrders;
		this.player = player;
		
		this.setTitle("View Orders");	//title of the view orders window
		this.setLayout(new BorderLayout());
		
		orderInfoModel = new DefaultListModel<String>(); //manages the list of orders of all houses 
		orderInfoList = new JList<>(orderInfoModel);
		orderInfoList.setFont(new Font("SansSerif", Font.PLAIN, 15));
		
		viewOrdersLabel = new JLabel("View Orders", SwingConstants.CENTER); 
		viewOrdersLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
		
		this.add(viewOrdersLabel, BorderLayout.NORTH);
		this.add(new JScrollPane(orderInfoList), BorderLayout.CENTER);
		this.add(buildButtonRow(), BorderLayout.SOUTH);

		this.pack();
		this.setLocationRelativeTo(null); //makes the window center of the screen
		this.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);	//doesn't permanently close the view orders frame			
	}
	
/**
 * 	
 * @return
 */
	private JPanel buildButtonRow(){
		JPanel row = new JPanel();

		exitButton = new JButton("Exit");
		exitButton.setActionCommand("EXIT");
		exitButton.addActionListener(this);
			
		row.add(exitButton);

		return row;	
		
	}
	
/**
 * 
 */
	private void refreshOrders(){
		orderInfoModel.clear();
		House[] houses = viewOrders.getHouses();
		
		for(int i = 0; i < houses.length; i++){
			House house = houses[i];
			
				if(viewOrders.accessibleAtRank(i, player.getStarRank()) == false){
	               orderInfoModel.addElement("House " + (house.getHouseID()) + " is locked. You need to be rank " + house.getRank() + " to unlock it.");
	               orderInfoModel.addElement(" ");
	            }else{
	            	orderInfoModel.addElement("House " + (house.getHouseID()) + ":");
	            	orderInfoModel.addElement("Coordinates: {" + house.getCoordinates()[0] + "," + house.getCoordinates()[1] + "}");
	            	
	            	String orderEntry = "Orders: ";
	            	String separator = "";
	          
	                for(String order : house.getOrders()){
	                	orderEntry +=  separator + order;
	                	separator = ", ";
	                }
	                
	                orderInfoModel.addElement(orderEntry);
	                orderInfoModel.addElement("XP To Be Collected: " + house.getToBeCollectedXP() + "XP");
					orderInfoModel.addElement(" ");	
	            }
					
			}	
		}
	
/**
 * 
 */
	public void viewOrdersFrame(){
		refreshOrders();
		this.setVisible(true);
	}

/**
 * Handles the exit button
 * @param e the event triggered by a button click 
 */
	@Override
	public void actionPerformed(ActionEvent e) {
		String command = e.getActionCommand();
		
		if(command.equals("EXIT")) {
			this.setVisible(false); //closes the view orders frame
		}
		
	}
	
	
}
