import java.util.*;

public class SearchCandies{
    Scanner sc = new Scanner(System.in);
    private Factory[] factories;
    private Candy[] candies;

    public SearchCandies(Factory[] factories, Candy[] candies){
        this.factories = factories;
        this.candies = candies;
    }

    public void searchInterface(int currentRank){
        System.out.println("Please choose a candy (number):");
        System.out.println("1. Candy corn");
        System.out.println("2. Gummy");
        System.out.println("3. Lollipop");
        System.out.println("4. Marshmallow");
        System.out.println("5. Pastillas");
        System.out.println("6. Yema");
        System.out.println("7. Polvoron");
        System.out.println("8. Candy cane");
        System.out.print("Choice: ");
        int choice = sc.nextInt();

        if(choice >= 1 && choice <= 8){
            Candy selectedCandy = candies[choice - 1];
            checkFactories(selectedCandy.getName(), currentRank);
        }else{
            System.out.println("Invalid option.");
        }
    }

    public void checkFactories(String name, int currentRank){
        //initialize to false first
        boolean isFound = false;

        //call the function that will determine number of
        //current available factories
        int searchable = searchableFactories(currentRank);

        for(int i = 0; i < searchable; i++){
            Factory factory = factories[i];

            //for every candy inside a factory
            for(Candy candy: factory.getAvailableCandies()){
                //compare the names
                if(candy.getName().equalsIgnoreCase(name)){
                    //obtain the coordinates of that factory
                    int[] position = factory.getCoordinates();
                    //print out the name and position
                    System.out.println();
                    System.out.println("Factory " + (i + 1) + " at (" + position[0] + ", " + position[1] + ")");
                
                    //get the flavors(if there are any)
                    if(candy.getFlavors().size() == 0){
                        System.out.println();
                        System.out.println("No flavors available.");
                    }
                    else{
                        System.out.println();
                        System.out.println("Available flavors: ");
                        
                        //print the flavors
                        for(int j = 0; j < candy.getFlavors().size(); j++){
                            System.out.println("- " + candy.getFlavors().get(j));
                        }
                        System.out.println();
                    }
                    isFound = true; //changed the boolean value;
                }
            }
        }

        //no candies
        if(!isFound){
            System.out.println("No factory produces the chosen candy.");
        }
    }

    //checks the number of factories that can be searched
    //based on the available/current rank
    public int searchableFactories(int currentRank){
        switch(currentRank){
            case 0:
                return 2;
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 10;
            default:
                return -1;
        }
    }
}