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
        System.out.println("Add to full agency: ");
    }
}