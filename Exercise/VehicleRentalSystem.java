package Exercise;
// Base class
class Vehicle {
    private String licenseNumber;
    private String brand;
    private double rentalCost;

    public Vehicle(String licenseNumber, String brand, double rentalCost) {
        this.licenseNumber = licenseNumber;
        this.brand = brand;
        this.rentalCost = rentalCost;
    }

    // Common methods
    public String getLicenseNumber() {
        return licenseNumber;
    }

    public String getBrand() {
        return brand;
    }

    public double getRentalCost() {
        return rentalCost;
    }

    public void displayInfo() {
        System.out.println("License Number: " + licenseNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rental Cost: $" + rentalCost);
    }

    // Abstract method to be overridden by subclasses for specific rental calculation logic
    public double calculateRentalCost() {
        return rentalCost;
    }
}

// Subclass for Cars
class Car extends Vehicle {
    private double mileage;

    public Car(String licenseNumber, String brand, double rentalCost, double mileage) {
        super(licenseNumber, brand, rentalCost);
        this.mileage = mileage;
    }

    public double getMileage() {
        return mileage;
    }

    @Override
    public double calculateRentalCost() {
        // Rent cars based on mileage
        return getRentalCost() + (mileage * 0.1); // Example: mileage affects rental cost
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Mileage: " + mileage + " miles");
    }
}

// Subclass for Trucks
class Truck extends Vehicle {
    private double payloadCapacity;

    public Truck(String licenseNumber, String brand, double rentalCost, double payloadCapacity) {
        super(licenseNumber, brand, rentalCost);
        this.payloadCapacity = payloadCapacity;
    }

    public double getPayloadCapacity() {
        return payloadCapacity;
    }

    @Override
    public double calculateRentalCost() {
        // Rent trucks based on payload capacity
        return getRentalCost() + (payloadCapacity * 0.2); // Example: payload capacity affects rental cost
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Payload Capacity: " + payloadCapacity + " tons");
    }
}

// Subclass for Motorcycles
class Motorcycle extends Vehicle {
    private String engineType;

    public Motorcycle(String licenseNumber, String brand, double rentalCost, String engineType) {
        super(licenseNumber, brand, rentalCost);
        this.engineType = engineType;
    }

    public String getEngineType() {
        return engineType;
    }

    @Override
    public double calculateRentalCost() {
        // Rent motorcycles based on engine type (e.g., larger engine = higher cost)
        return getRentalCost() + (engineType.equals("V-twin") ? 20 : 10); // Example: engine type affects cost
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Engine Type: " + engineType);
    }
}

// Main class for testing
public class VehicleRentalSystem {
    public static void main(String[] args) {
        // Create different vehicle objects
        Vehicle car = new Car("ABC123", "Toyota", 50, 12000);
        Vehicle truck = new Truck("XYZ789", "Ford", 80, 5); // 5 tons
        Vehicle motorcycle = new Motorcycle("LMN456", "Harley", 30, "V-twin");

        // Display vehicle information and rental costs
        car.displayInfo();
        System.out.println("Total Rental Cost: $" + car.calculateRentalCost() + "\n");

        truck.displayInfo();
        System.out.println("Total Rental Cost: $" + truck.calculateRentalCost() + "\n");

        motorcycle.displayInfo();
        System.out.println("Total Rental Cost: $" + motorcycle.calculateRentalCost() +"\n");}
        
}