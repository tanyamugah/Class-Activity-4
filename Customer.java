public class Customer extends Person implements Sellable {

    public Customer(String name, int id) {
        super(name, id); // use of super
    }

    @Override
    public void sellPart(String partName, int quantity) {
        System.out.println(getName() + " purchased " + quantity + " " + partName + "(s).");
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Customer");
    }
}
