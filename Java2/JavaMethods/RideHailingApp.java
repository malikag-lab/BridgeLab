abstract class Vehicle {
    private String vehicleId;
    private String driverName;
    private double ratePerKm;

    Vehicle(String vehicleId, String driverName, double ratePerKm) {
        this.vehicleId = vehicleId;
        this.driverName = driverName;
        this.ratePerKm = ratePerKm;
    }

    String getVehicleId() {
        return vehicleId;
    }

    String getDriverName() {
        return driverName;
    }

    double getRatePerKm() {
        return ratePerKm;
    }

    void setRatePerKm(double ratePerKm) {
        if (ratePerKm > 0) {
            this.ratePerKm = ratePerKm;
        } else {
            System.out.println("Rate must be positive!");
        }
    }

    public void getVehicleDetails() {
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Driver Name: " + driverName);
        System.out.println("Rate per Km: $" + ratePerKm);
    }

    abstract double calculateFare(double distance);
}

interface GPS {
    public String getCurrentLocation();
    public void updateLocation(String newLocation);
}

class Car extends Vehicle implements GPS {
    private String currentLocation;

    Car(String vehicleId, String driverName, double ratePerKm, String initialLocation) {
        super(vehicleId, driverName, ratePerKm);
        this.currentLocation = initialLocation;
    }

    double calculateFare(double distance) {
        return getRatePerKm() * distance;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public void updateLocation(String newLocation) {
        currentLocation = newLocation;
        System.out.println("Car location updated to: " + currentLocation);
    }
}

class Bike extends Vehicle implements GPS {
    private String currentLocation;

    Bike(String vehicleId, String driverName, double ratePerKm, String initialLocation) {
        super(vehicleId, driverName, ratePerKm);
        this.currentLocation = initialLocation;
    }

    double calculateFare(double distance) {
        return getRatePerKm() * distance * 0.8; 
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public void updateLocation(String newLocation) {
        currentLocation = newLocation;
        System.out.println("Bike location updated to: " + currentLocation);
    }
}

class Auto extends Vehicle implements GPS {
    private String currentLocation;

    Auto(String vehicleId, String driverName, double ratePerKm, String initialLocation) {
        super(vehicleId, driverName, ratePerKm);
        this.currentLocation = initialLocation;
    }

    double calculateFare(double distance) {
        return getRatePerKm() * distance * 1.2; 
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public void updateLocation(String newLocation) {
        currentLocation = newLocation;
        System.out.println("Auto location updated to: " + currentLocation);
    }
}

public class RideHailingApp {
    public static void main(String[] args) {
        double tripDistance = 10; 

        Vehicle v1 = new Car("CAR101", "Alice", 15, "Downtown");
        v1.getVehicleDetails();
        System.out.println("Trip Fare for " + tripDistance + " km: $" + v1.calculateFare(tripDistance));
        ((GPS)v1).updateLocation("Uptown");
        System.out.println("Current Location: " + ((GPS)v1).getCurrentLocation());
        System.out.println("---------------------------------");

        Vehicle v2 = new Bike("BIKE202", "Bob", 10, "Central Park");
        v2.getVehicleDetails();
        System.out.println("Trip Fare for " + tripDistance + " km: $" + v2.calculateFare(tripDistance));
        ((GPS)v2).updateLocation("City Mall");
        System.out.println("Current Location: " + ((GPS)v2).getCurrentLocation());
        System.out.println("---------------------------------");

        Vehicle v3 = new Auto("AUTO303", "Charlie", 12, "Station");
        v3.getVehicleDetails();
        System.out.println("Trip Fare for " + tripDistance + " km: $" + v3.calculateFare(tripDistance));
        ((GPS)v3).updateLocation("Airport");
        System.out.println("Current Location: " + ((GPS)v3).getCurrentLocation());
        System.out.println("---------------------------------");
    }
}
