public class RentalAgency {
    private final RentalCar[] cars;
    private int size;

    public RentalAgency(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.cars = new RentalCar[capacity];
    }

    public int getSize() { return size; }

    public boolean add(RentalCar car) {
        if (car == null) {
            throw new IllegalArgumentException("Car must not be null");
        }
        if (size == cars.length) return false;
        cars[size] = car;
        size++;
        return true;
    }
    public boolean removeById(int id) {
        for (int i = 0; i < size; i++) {
            if (cars[i].getId() == id) {
                for (int j = i; j < size - 1; j++) {
                    cars[j] = cars[j + 1];
                }
                cars[size - 1] = null;
                size--;
                return true;
            }
        }
        return false;
    }

    public RentalCar findById(int id) {
        for (int i = 0; i < size; i++) {
            if (cars[i].getId() == id) return cars[i];
        }
        return null;
    }

    public double averagePrice() {
        if (size == 0) return 0;
        double sum = 0;
        for (int i = 0; i < size; i++) {
            sum += cars[i].getPricePerDay();
        }
        return sum / size;
    }

    public RentalCar[] getAvailableCars() {
        int count = 0;
        for (int i = 0; i < size; i++) {
            if (cars[i].isAvailable()) count++;
        }
        RentalCar[] result = new RentalCar[count];
        int k = 0;
        for (int i = 0; i < size; i++) {
            if (cars[i].isAvailable()) result[k++] = cars[i];
        }
        return result;
    }

    public void printAll() {
        if (size == 0) {
            System.out.println("No cars in the agency");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.println(cars[i]);
        }
    }
}
