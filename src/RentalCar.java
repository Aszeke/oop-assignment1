public class RentalCar {
    private static int nextId = 1;

    private final int id;
    private final String model;
    private double pricePerDay;
    private int mileage;
    private boolean available;

    public RentalCar(String model, double pricePerDay, int mileage) {
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Model must not be empty");
        }
        if (mileage < 0) {
            throw new IllegalArgumentException("Mileage must not be negative");
        }
        setPricePerDay(pricePerDay);
        this.model = model;
        this.mileage = mileage;
        this.available = true;
        this.id = nextId++;
    }

    public RentalCar(String model, double pricePerDay) {
        this(model, pricePerDay, 0);
    }

    public int getId() { return id; }
    public String getModel() { return model; }
    public double getPricePerDay() { return pricePerDay; }
    public int getMileage() { return mileage; }
    public boolean isAvailable() { return available; }

    public final void setPricePerDay(double pricePerDay) {
        if (!(pricePerDay > 0)) {
            throw new IllegalArgumentException("Price must be positive");
        }
        this.pricePerDay = pricePerDay;
    }

    public boolean rent() {
        if (!available) return false;
        available = false;
        return true;
    }

    public boolean returnCar(int drivenKm) {
        if (drivenKm < 0) {
            throw new IllegalArgumentException("Driven km must not be negative");
        }
        if (available) return  false;
        mileage += drivenKm;
        available = true;
        return true;
    }

    public double calculateCost(int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("Days must be positive");
        }
        return pricePerDay * days;
    }

    @Override
    public String toString() {
        return "RentalCar #" + id + ":" + model + "," + pricePerDay
                + "KZT/day, " + mileage + " km, "
                + (available ? "available" : "rented");
    }
}
