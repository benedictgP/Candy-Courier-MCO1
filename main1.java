import javax.swing.*;

public class main1{

	public static void main(String[] args) {
		new NameBootUpWindow();	//get the name first of the player
	}
	
	//runs the actual game, saves the player's name in the details portion
	public static void startTheGame(String name) {
		Player player = new Player(name, 0, 0, 1);	
		Rank rank = new Rank();
		Coordinates playerPos = new Coordinates(7,7);
		Inventory p1_inventory = new Inventory();
		
		InventoryFrame p1_inventoryWindow = new InventoryFrame(p1_inventory);
		PlayerFrame p1_playerInfoWindow = new PlayerFrame(player);
		

		// empty arrays: no houses or factories yet, so every tile is a normal tile
		Coordinates c_f1 = new Coordinates(4,10);
		Factory f1 = new Factory("Factory1", 0, c_f1, p1_inventory);
		Candy candyCorn = new Candy("CandyCorn", "Co");
		Candy lollipopF1 = new Candy("Lollipop", "L", "Ube", "Mango", "Macapuno", "Pandan");
		f1.setAvailableCandies(candyCorn, lollipopF1);
	

		Coordinates c_f2 = new Coordinates(10,4);
		Factory f2 = new Factory("Factory2", 0, c_f2, p1_inventory);
		Candy gummyF2 = new Candy("Gummy", "G", "Ube", "Mango", "Macapuno", "Pandan");
		Candy marshmallowF2 = new Candy("Marshmallow", "M", "Ube", "Mango", "Macapuno", "Pandan");
		f2.setAvailableCandies(gummyF2,marshmallowF2);
	

		Coordinates c_f3 = new Coordinates(3,3);
		Factory f3 = new Factory("Factory3", 1, c_f3, p1_inventory);
		Candy pastillasF3 = new Candy("Pastillas", "Pa", "Ube", "Mango", "Macapuno", "Pandan");
		Candy yemaF3 = new Candy("Yema", "Y","Ube", "Mango", "Macapuno", "Pandan");
		Candy polvoronF3 = new Candy("Polvoron", "Po", "Ube", "Mango", "Macapuno", "Pandan");
		f3.setAvailableCandies(pastillasF3, yemaF3, polvoronF3);
	

		Coordinates c_f4 = new Coordinates(12,12);
		Factory f4 = new Factory("Factory4", 2, c_f4, p1_inventory);
		Candy gummyF4 = new Candy("Gummy", "G", "Tablea");
		Candy lollipopF4 = new Candy("Lollipop", "L", "Tablea");
		Candy marshmallowF4 = new Candy ("Marshmallow", "M","Tablea");
		Candy pastillasF4 = new Candy("Pastillas", "Pa", "Tablea");
		Candy yemaF4 = new Candy("Yema", "Y", "Tablea");
		Candy polvoronF4 = new Candy("Polvoron", "Po", "Tablea");
		f4.setAvailableCandies(gummyF4, lollipopF4, marshmallowF4, pastillasF4, yemaF4, polvoronF4);
		

		Coordinates c_f5 = new Coordinates(1,11);
		Factory f5 = new Factory("Factory5", 3, c_f5, p1_inventory);
		Candy gummyF5 = new Candy("Gummy", "G", "Jackfruit", "Durian");
		Candy lollipopF5 = new Candy("Lollipop", "L", "Jackfruit", "Durian");
		Candy marshmallowF5 = new Candy ("Marshmallow", "M", "Jackfruit", "Durian");
		f5.setAvailableCandies(gummyF5, lollipopF5, marshmallowF5);
		

		Coordinates c_f6 = new Coordinates(13,7);
		Factory f6 = new Factory("Factory6", 3, c_f6, p1_inventory);
		Candy lollipopF6 = new Candy("Lollipop", "L", "Ube", "Mango", "Macapuno", "Pandan", "Tablea", "Jackfruit", "Durian");
		f6.setAvailableCandies(lollipopF6);
	

		Coordinates c_f7 = new Coordinates(6,13);
		Factory f7 = new Factory("Factory7", 3, c_f7, p1_inventory);
		Candy gummyF7 = new Candy("Gummy", "G", "Ube", "Mango", "Macapuno", "Pandan", "Tablea", "Jackfruit", "Durian");
		f7.setAvailableCandies(gummyF7);
		

		Coordinates c_f8 = new Coordinates(7,1);
		Factory f8 = new Factory("Factory8", 3, c_f8, p1_inventory);
		Candy marshmallowF8 = new Candy("Marshmallow", "M", "Ube", "Mango", "Macapuno", "Pandan", "Tablea", "Jackfruit", "Durian");
		f8.setAvailableCandies(marshmallowF8);
		

		Coordinates c_f9 = new Coordinates(0,0);
		Factory f9 = new Factory("Factory9", 4, c_f9, p1_inventory);
		Candy candyCane = new Candy("CandyCane", "Ca");
		Candy pastillasF9 = new Candy("Pastillas", "Pa", "Ube", "Mango");
		Candy yemaF9 = new Candy("Yema", "Y", "Ube", "Mango");
		Candy polvoronF9 = new Candy("Polvoron", "Po", "Ube", "Mango");
		f9.setAvailableCandies(candyCorn, candyCane, yemaF9, pastillasF9, polvoronF9);

		Coordinates c_f10 = new Coordinates(14,2);
		Factory f10 = new Factory("Factory10", 4, c_f10, p1_inventory);
		Candy pastillasF10 = new Candy("Pastillas", "Pa", "Macapuno", "Pandan", "Jackfruit", "Durian");
		Candy yemaF10 = new Candy("Yema", "Y", "Macapuno", "Pandan", "Jackfruit", "Durian");
		Candy polvoronF10 = new Candy("Polvoron","Macapuno", "Pandan", "Jackfruit", "Durian");
		f10.setAvailableCandies(pastillasF10, yemaF10, polvoronF10);

		Factory[] factories = {f1, f2, f3, f4, f5, f6, f7, f8, f9, f10};

		Coordinates c_hA = new Coordinates(5,5);
		House hA = new House(c_hA, 100, 'A', 0, p1_inventory);
		hA.setListofOrders("4 CandyCorn", "2 Gummy", "2 Lollipop", "2 Marshmallow");

		Coordinates c_hB = new Coordinates(9,6);
		House hB = new House(c_hB, 150, 'B', 0, p1_inventory);
		hB.setListofOrders("15 CandyCorn");

		Coordinates c_hC = new Coordinates(7,10);
		House hC = new House(c_hC, 250, 'C', 1, p1_inventory);
		hC.setListofOrders("5 Gummy", "5 Marshmallow", "5 Pastillas", "5 Yema", "5 Polvoron");

		Coordinates c_hD = new Coordinates(11,9);
		House hD = new House(c_hD, 400, 'D', 1, p1_inventory);
		hD.setListofOrders("5 CandyCorn", "5 CandyCane", "5 Pastillas", "5 Yema", "5 Polvoron");

		Coordinates c_hE = new Coordinates(2,8);
		House hE = new House(c_hE, 300, 'E', 2, p1_inventory);
		hE.setListofOrders("10 CandyCorn", "5 Pastillas", "5 Yema", "5 Lollipop Ube", "5 Lollipop Macapuno");

		Coordinates c_hF = new Coordinates(12,3);
		House hF = new House(c_hF, 300, 'F', 2, p1_inventory);
		hF.setListofOrders("7 Gummy Tablea", "7 Marshmallow Tablea", "8 Pastillas Tablea", "8 Polvoron Tablea");

		Coordinates c_hG = new Coordinates(6,2);
		House hG = new House(c_hG, 400, 'G', 2, p1_inventory);
		hG.setListofOrders("10 Pastillas Durian", "10 Pastillas Jackfruit", "20 Pastillas");

		Coordinates c_hH = new Coordinates(8,12);
		House hH = new House(c_hH, 300, 'H', 2, p1_inventory);
		hH.setListofOrders("10 Polvoron", "5 Yema", "5 Pastillas", "5 Gummy Mango", "5 Marshmallow Pandan");

		Coordinates c_hI = new Coordinates(1,4);
		House hI = new House(c_hI, 450, 'I', 3, p1_inventory);
		hI.setListofOrders("9 Lollipop Jackfruit", "9 Lollipop Durian", "9 Lollipop Pandan", "9 Lollipop Ube", "9 Lollipop Macapuno");

		Coordinates c_hJ = new Coordinates(4,1);
		House hJ = new House(c_hJ, 350, 'J', 3, p1_inventory);
		hJ.setListofOrders("5 CandyCorn", "6 Marshmallow Mango", "7 Yema Mango", "8 Pastillas Mango", "9 Gummy Mango");

		Coordinates c_hK = new Coordinates(10,1);
		House hK = new House(c_hK, 400, 'K', 3, p1_inventory);
		hK.setListofOrders("10 Gummy Ube", "10 Gummy Mango", "10 Gummy Macapuno", "10 Gummy Pandan");

		Coordinates c_hL = new Coordinates(13,6);
		House hL = new House(c_hL, 300, 'L', 3, p1_inventory);
		hL.setListofOrders("10 Pastillas Ube", "10 Yema Ube", "10 Polvoron Ube");

		Coordinates c_hM = new Coordinates(13,13);
		House hM = new House(c_hM, 300, 'M', 3, p1_inventory);
		hM.setListofOrders("10 Pastillas Pandan", "10 Yema Pandan", "10 Polvoron Pandan");

		Coordinates c_hN = new Coordinates(3,14);
		House hN = new House(c_hN, 250, 'N', 4, p1_inventory);
		hN.setListofOrders("16 CandyCane", "3 Polvoron Jackfruit", "3 Polvoron Durian", "9 Lollipop Tablea");

		Coordinates c_hO = new Coordinates(14,0);
		House hO = new House(c_hO, 1000, 'O', 4, p1_inventory);
		hO.setListofOrders("100 CandyCane");

		Coordinates c_hP = new Coordinates(14,10);
		House hP = new House(c_hP, 250, 'P', 4, p1_inventory);
		hP.setListofOrders("5 CandyCorn", "5 CandyCane", "5 Pastillas Macapuno", "5 Yema Macapuno", "5 Polvoron Macapuno");

		House[] houses = {hA, hB, hC, hD, hE, hF, hG, hH, hI, hJ, hK, hL, hM, hN, hO, hP};
		Grid grid = new Grid(houses, factories);

		
		ViewOrders p1_viewOrders = new ViewOrders(houses);
		ViewOrdersFrame p1_viewOrdersFrame = new ViewOrdersFrame(p1_viewOrders, player);
		
		SearchCandies p1_searchCandies = new SearchCandies(factories);
		SearchCandiesFrame p1_searchCandiesFrame = new SearchCandiesFrame(p1_searchCandies, player);
		
		
		//create object for playerHome
		PlayerHome playerHome = new PlayerHome(new Coordinates(7,7));
		
		JFrame travelFrame = new JFrame("Travel");	//create the variable/object for the world grid/travel option
		
		FactoryGridPanel[] factoryPanels = new FactoryGridPanel[factories.length];
		
		for(int i = 0; i < factories.length; i++) {
			factoryPanels[i] = new FactoryGridPanel(factories[i].getFactoryGrid(), p1_inventory);
		}
		QuitGame quitGame = new QuitGame(player);
		
		//to check first only
		MainMenu p1_mainMenu = new MainMenu(p1_searchCandiesFrame, p1_viewOrdersFrame, p1_inventoryWindow,  p1_playerInfoWindow, travelFrame, quitGame);
		
		WorldGridPanel worldGrid = new WorldGridPanel(grid, p1_mainMenu);	//the main panel for the world grid
		
		//to check first only
		MainMenu p1_mainMenu = new MainMenu(p1_searchCandiesFrame, p1_viewOrdersFrame, p1_inventoryWindow,  p1_playerInfoWindow, travelFrame);
		
		WorldGridPanel worldGrid = new WorldGridPanel(grid, p1_mainMenu);	//the main panel for the world grid
		
		travelFrame.addKeyListener(new MoveListener(playerPos, rank, player, worldGrid, playerHome, grid,
				houses, factories, factoryPanels, p1_inventory));
		
		worldGrid.setPlayerAt(7, 7);
		worldGrid.setTilesAt(0);
		
		travelFrame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);	//only hides the world grid, not permanently close it
		travelFrame.add(worldGrid);
		travelFrame.pack();                            // sizes the window to the panel
		travelFrame.setLocationRelativeTo(null);
		
		travelFrame.setVisible(true); 							//after entering the name, travel frame is automatically opened 
		p1_mainMenu.openMenu();                                 //after entering the name, main menu is automatically opened
		p1_playerInfoWindow.playerDayUpdate(player.getDayNumb());  //after entering the name, travel day number is presented
	}
}
