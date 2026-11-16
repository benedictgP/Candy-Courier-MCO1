import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

import javax.swing.*;

public class MainMenu extends JFrame implements ActionListener{

	//use JMenuItem for the options instead of JMenu since they are the 
	//direct action
	
	private JMenuBar mainMenuBar;
	private JMenuItem travelMenu;
	private JMenuItem searchCandiesMenu;
	private JMenuItem viewOrdersMenu;
	private JMenuItem inventoryMenu;
	private JMenuItem infoMenu;
	private JMenuItem quitMenu;
	
	MainMenu(){
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setExtendedState(JFrame.MAXIMIZED_BOTH);	//make the game full screen despite of any device
		this.setLayout(new FlowLayout());
		
		//create the menu bar
		mainMenuBar = new JMenuBar();
		travelMenu = new JMenuItem("Travel");
		searchCandiesMenu = new JMenuItem("Search Candies");
		viewOrdersMenu = new JMenuItem("View Orders");
		inventoryMenu = new JMenuItem("Show Inventory");
		infoMenu = new JMenuItem("Player Info");
		quitMenu = new JMenuItem("Quit Game");
		
		//add listeners for each menu options
		travelMenu.addActionListener(this);
		searchCandiesMenu.addActionListener(this);
		viewOrdersMenu.addActionListener(this);
		inventoryMenu.addActionListener(this);
		infoMenu.addActionListener(this);
		quitMenu.addActionListener(this);
		
		/*
		//create shortcuts for each menu options
		travelMenu.setMnemonic(KeyEvent.VK_F); //Alt + f for file
		searchCandiesMenu.setMnemonic(KeyEvent.VK_E); //Alt + e for edit
		viewOrdersMenu.setMnemonic(KeyEvent.VK_H); //Alt + h for help
		inventoryMenu.setMnemonic(KeyEvent.VK_L); //for load (L)
		infoMenu.setMnemonic(KeyEvent.VK_S); //for load (S)
		quitMenu.setMnemonic(KeyEvent.VK_E); //for load (E) 
		 */
		
		//add the menu options to the bar and set the bar
		mainMenuBar.add(travelMenu);
		mainMenuBar.add(searchCandiesMenu);
		mainMenuBar.add(viewOrdersMenu);
		mainMenuBar.add(inventoryMenu);
		mainMenuBar.add(infoMenu);
		mainMenuBar.add(quitMenu);
		this.setJMenuBar(mainMenuBar);
		this.setVisible(true);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		//create actions for each main menu options
		if (e.getSource() == travelMenu) {
            System.out.println("Travel clicked!");
        }else if (e.getSource() == searchCandiesMenu) {
            System.out.println("Search Candies clicked!");
        }else if (e.getSource() == viewOrdersMenu) {
            System.out.println("View Orders clicked!");
        }else if (e.getSource() == inventoryMenu) {
            System.out.println("Show Inventory clicked!");
        }else if (e.getSource() == infoMenu) {
            System.out.println("Player Info clicked!");
        }else if (e.getSource() == quitMenu) {
            System.exit(0); // Successfully closes the game window
        }
	}
}
