public class CandyType{
    private String name;
    private String[] flavors;

    //constructor for standalone candies (no flavors)
    public CandyType(String name){
        this.name = name;
        this.flavors = new String[0];

    }

    public CandyType(String name, String[] flavors){
        this.name = name;
        this.flavors = flavors;
    }

    public String getName(){
        return name;
    }

    public String[] getFlavors(){
        return flavors;
    }
}