public class RentalCarTest {
    public static void main(String[] args) {
        RentalCar car = new RentalCar("Toyota Camry", 25000, 40000);
        check("price is saved", car.getPricePerDay() == 25000);
        check("cost for 3 days", car.calculateCost(3) == 75000);
        check("free car can be rented", car.rent());
        check("rented car cannot be rented again", !car.rent());
        car.returnCar(100);
        check("return adds mileage", car.getMileage() == 40100 && car.isAvailable());
        RentalCar next = new RentalCar("Kia Rio", 15000);
        check("IDs are unique", next.getId() == car.getId() + 1);

        check("mileage 0 is accepted", next.getMileage() == 0);
        RentalAgency agency = new RentalAgency(1);
        check("average of empty agency is 0", agency.averagePrice() == 0);
        check("remove from empty agency", !agency.removeById(1));
        agency.add(car);
        check("add to full agency is refused", !agency.add(next));

        try {
            new RentalCar("Lada", 0);
            check("price 0 is rejected", false);
        } catch (IllegalArgumentException e) {
            check("price 0 is rejected", true);
        }
        try {
            new RentalCar("", 10000);
            check("empty model is rejected", false);
        } catch (IllegalArgumentException e) {
            check("empty model is rejected", true);
        }
    }

    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }
}
