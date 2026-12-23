import java.util.Objects;

public abstract class Vehicle {
    protected final String brand;
    private final int year;
    private final DriverAssignment assignment = new DriverAssignment();

    // Each vehicle owns its assignment; the assigned driver may be shared.
    private static final class DriverAssignment {
        private Driver driver;
    }

    protected Vehicle(String brand, int year) {
        this.brand = Objects.requireNonNull(brand, "brand");
        this.year = year;
    }

    // A driver can be assigned to more than one vehicle.
    public final void assignDriver(Driver driver) {
        assignment.driver = Objects.requireNonNull(driver, "driver");
    }

    // Package-private access keeps the helper available to Main and tests.
    final Driver getDriver() {
        if (assignment.driver == null) {
            throw new IllegalStateException("No driver assigned");
        }
        return assignment.driver;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Vehicle: " + brand + " (" + year + ")");
    }
}
