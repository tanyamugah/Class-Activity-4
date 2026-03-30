public class BodyPart extends MotorPart {

    public BodyPart(String partName, double price) {
        super(partName, price);
    }

    @Override
    public void showPartDetails() {
        System.out.println("Body Part: " + partName + " | Price: Ksh " + price);
    }
}
