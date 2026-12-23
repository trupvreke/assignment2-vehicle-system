public class Main {

    public static void main(String[] args) {

        Driver driver1 = new Driver("Alex Smith", "A12345");
        Driver driver2 = new Driver("John Brown", "B67890");

        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Honda", 2023, false);
        Truck truck = new Truck("Volvo", 2021, 15.5, 6);

        car.assignDriver(driver1);
        motorcycle.assignDriver(driver2);
        truck.assignDriver(driver1);

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle vehicle : vehicles) {

            System.out.println("\n-------------------------");

            vehicle.startEngine();

            vehicle.displayInfo();

            vehicle.stopEngine();

            System.out.println("\nDriver information:");
            vehicle.displayDriverInfo();
        }
    }
}
