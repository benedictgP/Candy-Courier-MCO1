import java.util.Comparator;


import java.util.ArrayList;
import java.io.*;

public class Leaderboard {
	private ArrayList<LeaderboardEntry>	entries;
	private String fileName;
	
	public Leaderboard(String fileName) {
		this.entries = new ArrayList<LeaderboardEntry>();
		this.fileName = fileName;
	}
	
	//create the file
	public boolean createFile() {
		boolean success = true;	//set to true first, file is created successfully
		
		File file = new File(fileName);
		
		//try creating a file
		//if the file already exists, success turns to false
		try {
			if(!file.exists()) {	//file doesn't yet exist
				file.createNewFile();
			}
		}catch(IOException e){	//file exists 
			success = false;
		}
		return success;
	}
	
	//add an entry (data of the current player)
	public void addEntry(LeaderboardEntry entry) {
		entries.add(entry);
	}
	
	//sort the players in ascending order
	//priority is: rank, days, steps
	public void sortLeaderboard() {
		entries.sort(
				Comparator.comparingInt(LeaderboardEntry::getStarRank)
					.reversed()
					.thenComparingInt(LeaderboardEntry::getDaysSpent)
					.thenComparingInt(LeaderboardEntry::getTotalSteps));
	}
	
	//read the file
	public boolean readLeaderboard(){	//throws exception already, no need to add catch block
		//get the boolean value from createFile
		boolean success = createFile();
		
		entries.clear(); //clears the arraylist
		
		if(success) {
			//try reading the file (if it exists)
			try(BufferedReader reader = 
					new BufferedReader(new FileReader(fileName))){
				
				String line;	//single line of a player's info
				
				while((line = reader.readLine()) != null) {	//while next line has data
					
					if(!line.trim().isEmpty()) {	//checks if next line is empty
						
						String[] data = line.split(",");	//split the string by ,
						
						String name = data[0];	
						//convert the string to int values
						int starRank = Integer.parseInt(data[1]);
						int daysSpent = Integer.parseInt(data[2]);
						int totalSteps = Integer.parseInt(data[3]);
						
						LeaderboardEntry entry = new LeaderboardEntry(
								name, starRank, daysSpent, totalSteps);
						
						addEntry(entry);	
								
					}
				}
			}catch(IOException e) {
				success = false;	//file was not read successfully
			}
		}
		
		return success;		
	}
	
	//write the updated leaderboard into the text file
	public boolean writeLeaderboard(){
		
		try(BufferedWriter writer = 
				new BufferedWriter(new FileWriter(fileName))){
			
			for(LeaderboardEntry entry : entries) {
				writer.write(
						entry.getName() + "," + 
						entry.getStarRank() + "," +
						entry.getDaysSpent() + "," + 
						entry.getTotalSteps());
				
				writer.newLine(); 	//next line of the file
			}
		}catch(IOException e) {
			return false;
		}
		return true;
	}
	
	//save the player's details
	public boolean savePlayer(Player player) {
		boolean success = false;
		
		//if readLeaderboard is successful, it will add the player's data
		//and then, it will try to write it, if it succeeds, then player's data is written
		if(readLeaderboard()) {
			LeaderboardEntry entry = new LeaderboardEntry(
				player.getName(),
				player.getStarRank(),
				player.getDayNumb(),
				player.getTotalSteps());
			
			addEntry(entry);
			sortLeaderboard();
			
			success = writeLeaderboard();
		}
		
		return success;
	}
}
