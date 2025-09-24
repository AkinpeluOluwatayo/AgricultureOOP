public class SecondFarm extends FirstFarm{
    private String secondFarmName;
    private int secondFarmsize;
    private int secondFarmAmountOfAnimals;

    public SecondFarm(String farmName, int size, int amountOfAnimals) {
        super(farmName, size, amountOfAnimals);
    }


  public void setSecondFarmName(String  secondFarmName ){
        this.secondFarmName = secondFarmName;
    }
    public String getSecondFarmName(){
        return secondFarmName;
    }
      public void setSecondFarmsize(int secondFarmsize){
        this.secondFarmsize = secondFarmsize;
    }
    public int getSecondFarmsize(){
        return secondFarmsize;
    }
    public void setSecondFarmAmountOfAnimals(int secondFarmAmountOfAnimals) {
        this.secondFarmAmountOfAnimals = secondFarmAmountOfAnimals;
    }
    public int getSecondFarmAmountOfAnimals() {
        return secondFarmAmountOfAnimals;
    }




}
