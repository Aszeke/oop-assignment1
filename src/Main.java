import java.sql.SQLType;

public class Main {
    public static void main(String[] args) {
        RentalAgency agency = new RentalAgency(3);
        System.out.println("Empty agency:");
        agency.printAll();

        RentalCar camry = new RentalCar("Toyota Camry", 25000,40000);
        RentalCar rio = new RentalCar("Kia Rio", 15000);
        RentalCar cobalt = new RentalCar("Chevrolet Cobalt", 12500, 20000);
        System.out.println("Add Camry: " + agency.add(camry));
        System.out.println("Add rio: " + agency.add(rio));
        System.out.println("Add Cobalt: " + agency.add(cobalt));
        System.out.println("Add to full agency: " + agency.add(new RentalCar("BMW X5", 60000)));

        System.out.println("All cars (" + agency.getSize() + "):" );
        agency.printAll();

        System.out.println("Cost of Camry for 3 days: " + camry.calculateCost(3));
        System.out.println("Rent Camry: " + camry.rent());
        System.out.println("Available cars:");
        for (RentalCar car : agency.getAvailableCars()) {
            System.out.println(car);
        }
        System.out.println("Return Camry after 350 km: " + camry.returnCar(350));
        System.out.println("Camry mileage: " + camry.getMileage());

        rio.setPricePerDay(17000);
        System.out.println("New Rio price: " + rio.getPricePerDay());
        System.out.println("Average price: " + agency.averagePrice());

        System.out.println("Find ID 2: " + agency.findById(2));
        System.out.println("Find ID 99: " + agency.findById(99));
        System.out.println("Remove ID 2: " + agency.removeById(2));
        System.out.println("Remove ID 99: " + agency.removeById(99));
        System.out.println("After removal:");
        agency.printAll();

        try {
            new RentalCar("Lada", -100);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        System.out.println("Program finished normally!!!    XD");
    }
}