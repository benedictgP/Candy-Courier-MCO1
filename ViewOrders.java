public class ViewOrders{
    private House[] houses;

    public ViewOrders(House[] houses){
        this.houses = houses;
    }

    public boolean accessibleAtRank(int nIndex, int currentRank){
        if(houses[nIndex].getRank() <= currentRank){
            return true;
        }
        else{
            return false;
        }
    }

	public House[] getHouses(){
		return houses;
	}

}