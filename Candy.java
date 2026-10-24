public class Candy{
    private CandyType[] candyTypes;

    public Candy(){
        String[] flavors = {"Ube", "Mango", "Macapuno", "Pandan", "Tablea", "Jackfruit", "Durian"};
        
        this.candyTypes = new CandyType[] {
            new CandyType("Candy Corn", flavors),
            new CandyType("Lollipop", flavors),
            new CandyType("Gummy", flavors),
            new CandyType("Marshmallow", flavors),
            new CandyType("Pastillas", flavors),
            new CandyType("Candy Cane", flavors),
            new CandyType("Yema", flavors),
            new CandyType("Polvoron", flavors)
            
        };
    }

    public CandyType[] getCandyTypes(){
        return candyTypes;
    }
}