public class EnginePart extends MotorPart {

    public EnginePart(String partName, double price) {
        super(partName, price);
    }

    @Override
    public void showPartDetails() {
        System.out.println("Engine Part: " + partName + " | Price: Ksh " + price);
    }
}