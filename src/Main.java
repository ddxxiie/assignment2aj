public class Main {
    public static void main(String[] args) {
        Driver alex = new Driver("Alex Kim", "DL-1001");
        Driver maya = new Driver("Maya Lee", "DL-1002");

        Car lexus = new Car("Lexus", 2022, 4, "Hybrid");
        Car mercedes = new Car("Mercedes-Benz", 2023, 4, "Gasoline");
        Car bmw = new Car("BMW", 2021, 4, "Gasoline");
        Motorcycle motorcycle = new Motorcycle("Honda", 2021, false);
        Truck truck = new Truck("Volvo", 2020, 12.5, 3);

        lexus.assignDriver(alex);
        mercedes.assignDriver(maya);
        bmw.assignDriver(alex);
        motorcycle.assignDriver(maya);
        truck.assignDriver(alex);

        Vehicle[] vehicles = {lexus, mercedes, bmw, motorcycle, truck};
        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            vehicle.getDriver().displayDriverInfo();
            System.out.println();
        }
    }
}