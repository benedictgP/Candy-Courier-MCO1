import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.*;

public class SearchCandiesFrame extends JFrame implements ActionListener{
	private SearchCandies searchCandies;
	private Player player; 
	private DefaultListModel<String> candyLocationModel;
	private JList<String> candyLocationList;
	private JButton submitButton;
	private JButton exitButton;
	private JTextField textField;
	private JLabel searchCandiesInstructions;

	
	public SearchCandiesFrame(SearchCandies searchCandies, Player player){
		this.searchCandies = searchCandies;
		this.player = player;
		
		this.setTitle("Search Candies");
		this.setLayout(new BorderLayout());
		
		candyLocationModel = new DefaultListModel<String>();
		candyLocationList = new JList<>(candyLocationModel);
		candyLocationList.setFont(new Font("SansSerif", Font.PLAIN, 15));
		
		searchCandiesInstructions = new JLabel("Search Candy", SwingConstants.CENTER); 
		searchCandiesInstructions.setFont(new Font("SansSerif", Font.BOLD, 18));
		
		//search candies instruction and search bar are located on the top
		JPanel top = new JPanel(new BorderLayout());
		top.add(searchCandiesInstructions, BorderLayout.NORTH);
		top.add(buildSearchBar(),BorderLayout.SOUTH);
	
		this.add(top, BorderLayout.NORTH);
		this.add(new JScrollPane(candyLocationList), BorderLayout.CENTER);
		this.add(buildButtonRow(), BorderLayout.SOUTH);
		
		this.pack();
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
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
	
	
	
	private JPanel buildSearchBar(){
		JPanel searchBar = new JPanel();
		
		submitButton = new JButton("Submit");
		submitButton.addActionListener(this);
		
		textField = new JTextField();
		//textField.setPreferredSize(new Dimension(250, 40));
		textField.setFont(new Font("SansSerif", Font.PLAIN, 20));
		textField.setForeground(new Color(0x00FF00));	//change color text
		textField.setBackground(Color.black); 	//sets the background color of the search bar
		textField.setCaretColor(Color.white); //set the outline color of caret/blinking
		textField.setText("Enter your desired candy");
		
		searchBar.add(submitButton);
		searchBar.add(textField);

		return searchBar;	
			
	}
	
	private void refreshSearchCandiesFrame(){
		candyLocationModel.clear();
		textField.setEditable(true);
		submitButton.setEnabled(true);
		textField.selectAll();
	
	}
	
	
	private void searchSelectedCandy(String selectedCandyName){
		candyLocationModel.clear();
		
		ArrayList<String> candyLocationResults = searchCandies.checkFactories(selectedCandyName, player.getStarRank());
		
		if(candyLocationResults.isEmpty()) {
			
		}else {
			for(String line : candyLocationResults) {
				candyLocationModel.addElement(line);
			}
		}
	
	}
	

	@Override
	public void actionPerformed(ActionEvent e) {
		String command = e.getActionCommand();
		
		if(command.equals("Submit")) {
			searchSelectedCandy(textField.getText().trim());
			textField.requestFocusInWindow();
		}else if(command.equals("EXIT")) {
			this.setVisible(false); //closes the search candies frame
		}
		
	}
	
/**
* 
*/
	public void viewSearchCandiesFrame(){
		refreshSearchCandiesFrame();
		this.setVisible(true);
		textField.requestFocusInWindow();
	}
	
}
