public class Grid {
    private House[] houses;
    private Factory[] factories;

    public Grid(House[] houses, Factory[] factories){
        this.houses = houses;
        this.factories = factories;
    }

    public void drawGrid(int currentRank){

        // draw the grid
        // let r be rows, c be columns
        for (int r = 0; r < 15; r++) {
            for (int c = 0; c < 15; c++) {
                
                //for rank 0
                if(r >= 4 && r <= 10 && c >= 4 && c <= 10){
                    if(houseAt(r,c) != -1)
                        System.out.print("H  ");
                    else if(factoryAt(r,c) != -1)
                        System.out.print("F  ");
                    else if(r == 7 && c == 7)
                        System.out.print("@  ");
                    else
                        System.out.print("0  ");
                } 
                //for rank 1
                else if(r >= 3 && r <= 11 && c >= 3 && c <= 11){
                    if(currentRank >= 1){
                        if(houseAt(r,c) != -1)
                            System.out.print("H  ");
                        else if(factoryAt(r,c) != -1)
                            System.out.print("F  ");
                        else
                            System.out.print("1  ");
                    }
                    else
                        System.out.print("X  ");
                }
                //for rank 2
                else if(r >= 2 && r <= 12 && c >= 2 && c <= 12){
                    if(currentRank >= 2){
                        if(houseAt(r,c) != -1)
                            System.out.print("H  ");
                        else if(factoryAt(r,c) != -1)
                            System.out.print("F  ");
                        else
                            System.out.print("2  ");
                    }
                    else
                        System.out.print("X  ");
                }
                //for rank 3
                else if(r >= 1 && r <= 13 && c >= 1 && c <= 13){
                    if(currentRank >= 3){
                        if(houseAt(r,c) != -1)
                            System.out.print("H  ");
                        else if(factoryAt(r,c) != -1)
                            System.out.print("F  ");
                        else
                            System.out.print("3  ");
                    }
                    else
                        System.out.print("X  ");
                }
                //for rank 4
                else if(r >= 0 && r <= 14 && c >= 0 && c <= 14){
                    if(currentRank >= 4){
                        if(houseAt(r,c) != -1)
                            System.out.print("H  ");
                        else if(factoryAt(r,c) != -1)
                            System.out.print("F  ");
                        else
                            System.out.print("4  ");
                    }
                    else
                        System.out.print("X  ");
                }
            }
            System.out.println();
            System.out.println();
        }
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
