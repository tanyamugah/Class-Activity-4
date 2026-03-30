public abstract class MotorPart {
    protected String partName;
    protected double price;

    public MotorPart(String partName, double price) {
        this.partName = partName;
        this.price = price;
    }
    //Getters
    public String getPartName(){
        return partName;
    }
    public double getPrice(){
        return price;
    }

    public abstract void showPartDetails();
}