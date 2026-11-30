import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class MainMenu extends JFrame implements ActionListener{	
	private JMenuBar mainMenuBar;
	private JMenuItem travelMenu;
	private JMenuItem searchCandiesMenu;
	private JMenuItem viewOrdersMenu;
	private JMenuItem inventoryMenu;
	private JMenuItem infoMenu;
	private JMenuItem quitMenu;
	private JLabel statement;
	private JFrame travelFrame;	//the frame from main that was created (for world grid)
	
	//ADD NEEDED FRAMES FOR TRAVEL/WORLD GRID
	private SearchCandiesFrame searchCandiesFrame;
	private ViewOrdersFrame viewOrdersFrame;
	private InventoryFrame inventoryFrame;
	private PlayerFrame playerFrame;
	//ADD FRAME FOR QUIT GAME
	
	public MainMenu(SearchCandiesFrame searchCandiesFrame, ViewOrdersFrame viewOrdersFrame, 
					InventoryFrame inventoryFrame, PlayerFrame playerFrame, JFrame travelFrame){
		
		this.searchCandiesFrame = searchCandiesFrame;
		this.viewOrdersFrame = viewOrdersFrame;
		this.inventoryFrame = inventoryFrame;
		this.playerFrame = playerFrame;
		this.travelFrame = travelFrame;
		
		this.setTitle("Candy Courier Main Menu");	
		this.setLayout(new FlowLayout());
		
		
		//create the menu bar
		mainMenuBar = new JMenuBar();
		travelMenu = new JMenuItem("Travel");
		searchCandiesMenu = new JMenuItem("Search Candies");
		viewOrdersMenu = new JMenuItem("View Orders");
		inventoryMenu = new JMenuItem("Show Inventory");
		infoMenu = new JMenuItem("Player Info");
		quitMenu = new JMenuItem("Quit Game");
		
		statement = new JLabel("Click TRAVEL to go back in travel mode!!", SwingConstants.LEFT); 
		
		this.add(statement, BorderLayout.WEST);
		statement.setFont(new Font("SansSerif", Font.BOLD, 15));
		
		travelMenu.setFont(new Font("SansSerif", Font.BOLD, 20));;
		searchCandiesMenu.setFont(new Font("SansSerif", Font.BOLD, 20));;
		viewOrdersMenu.setFont(new Font("SansSerif", Font.BOLD, 20));;
		inventoryMenu.setFont(new Font("SansSerif", Font.BOLD, 20));;
		infoMenu.setFont(new Font("SansSerif", Font.BOLD, 20));;
		quitMenu.setFont(new Font("SansSerif", Font.BOLD, 20));;
		
		
		//add listeners for each menu options
		travelMenu.addActionListener(this);
		searchCandiesMenu.addActionListener(this);
		viewOrdersMenu.addActionListener(this);
		inventoryMenu.addActionListener(this);
		infoMenu.addActionListener(this);
		quitMenu.addActionListener(this);
		
		//add the menu options to the bar and set the bar
		mainMenuBar.add(travelMenu);
		mainMenuBar.add(searchCandiesMenu);
		mainMenuBar.add(viewOrdersMenu);
		mainMenuBar.add(inventoryMenu);
		mainMenuBar.add(infoMenu);
		mainMenuBar.add(quitMenu);
		this.setJMenuBar(mainMenuBar);
		
		this.pack();
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		//create actions for each main menu options
		if (e.getSource() == travelMenu) {
            System.out.println("Travel clicked!");
            travelFrame.setVisible(true); //reopens the world grid
            this.setVisible(false);		//closes the whole main menu
            
        }else if (e.getSource() == searchCandiesMenu) {
            System.out.println("Search Candies clicked!");    
            searchCandiesFrame.viewSearchCandiesFrame();
            
        }else if (e.getSource() == viewOrdersMenu) {
            System.out.println("View Orders clicked!");
            viewOrdersFrame.viewOrdersFrame();
            
        }else if (e.getSource() == inventoryMenu) {
            System.out.println("Show Inventory clicked!");
            inventoryFrame.openInventory();
            
            
        }else if (e.getSource() == infoMenu) {
            System.out.println("Player Info clicked!");
            playerFrame.viewPlayerInfoFrame();
            
            
        }else if (e.getSource() == quitMenu) {
    
            System.exit(0); // Successfully closes the game window
            //add txt output files
        }
	}
	
/**
* Opens the main menu
*/
	public void openMenu(){
		this.setVisible(true);
	}
}
