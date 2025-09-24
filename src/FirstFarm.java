public class FirstFarm {
    private String farmName;
    private int size;
    private int amountOfAnimals;

    //constructor
    public FirstFarm(String farmName, int size, int amountOfAnimals) {
        setFarmName("El-roi");
        setSize(25);
        setAmountOfAnimals(500);
    }

    public void setFarmName(String farmName){
        this.farmName = farmName;
    }
    public void setFarmName(Farm farm){

    }
    public enum Farm {
        Tayo, Emmanuel, Akinkunmi;
    }

    public String getFarmName(){
        return farmName;
    }

    public void setSize(int size){
        this.size = size;
    }

    public int getSize(){
        return size;
    }

    public void setAmountOfAnimals(int amountOfAnimals) {
        this.amountOfAnimals = amountOfAnimals;
    }

    public int getAmountOfAnimals() {
        return amountOfAnimals;
    }
}
