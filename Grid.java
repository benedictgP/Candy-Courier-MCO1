public class Grid {
    private House[] houses;
    private Factory[] factories;

    public Grid(House[] houses, Factory[] factories){
        this.houses = houses;
        this.factories = factories;
    }

    //check if there is a house in a single tile
    public int houseAt(int row, int col){
        int found = -1;
        int[] houseCoords;

        for(int i = 0; i < houses.length; i++){
            houseCoords = houses[i].getCoordinates();   //get the coordinate of house[i]

            //check if the row & col match the house coor
            if(houseCoords[0] == row && houseCoords[1] == col){
                found = i;
            }
        }
        return found;
    }

    //check if there is a factory in a single tile
    public int factoryAt(int row, int col){
        int found = -1;
        int[] factoryCoords;

        for(int i = 0; i < factories.length; i++){
            factoryCoords = factories[i].getCoordinates();

            //check if the row & col match the factory coor
            if(factoryCoords[0] == row && factoryCoords[1] == col){
                found = i;
            }
        }
        return found;
    }
    
}
