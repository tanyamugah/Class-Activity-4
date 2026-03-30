import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.File;
import java.io.IOException;

public class main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<MotorPart> partsList = new ArrayList<>();

        try {
            System.out.println("Enter customer name:");
            String name = scanner.nextLine();

            System.out.println("Enter customer ID:");
            int id = scanner.nextInt();

            scanner.nextLine();

            System.out.println("Enter motor part name:");
            String partName = scanner.nextLine();

            System.out.println("Enter part price:");
            double price = scanner.nextDouble();

            System.out.println("Enter quantity:");
            int quantity = scanner.nextInt();

            Customer customer = new Customer(name, id);
            EnginePart engine = new EnginePart(partName, price);

            partsList.add(engine);
            partsList.add(new BodyPart("Side Mirror", 2500));

            customer.displayRole();
            customer.sellPart(partName, quantity);

            System.out.println("\nAvailable Parts:");
            for (MotorPart part : partsList) {
                part.showPartDetails();
            }

            // SAVE FILE
            FileWriter writer = new FileWriter("parts.txt");

            for (MotorPart part : partsList) {
                writer.write(part.getPartName() + " - " + part.getPrice() + "\n");
            }

            writer.close();
            System.out.println("\nData saved to file.");

            // READ FILE
            File file = new File("parts.txt");
            Scanner reader = new Scanner(file);

            System.out.println("\nReading from file:");
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("File error occurred.");
        } catch (Exception e) {
            System.out.println("Invalid input! Please enter correct data.");
        } finally {
            scanner.close();
            System.out.println("\nProgram ended safely.");
        }
    }
}