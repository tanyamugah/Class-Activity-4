public class ShopOwner extends Person implements Discountable {
    private double totalSales;{
        System.out.println(totalSales);
    }
     

    public ShopOwner(String name, int id, double totalSales) {
        super(name, id);
        this.totalSales = totalSales;
    }

    @Override
    public void applyDiscount(double percentage) {
        System.out.println(getName() + " applied " + percentage + "% discount on parts.");
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Shop Owner");
    }
}