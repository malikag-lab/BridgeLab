abstract class Vehicle {
    private String vehicleNumber;
    private String type;
    private double rentalRate;

    Vehicle(String vehicleNumber, String type, double rentalRate) {
        this.vehicleNumber = vehicleNumber;
        this.type = type;
        this.rentalRate = rentalRate;
    }

    String getVehicleNumber() {
        return vehicleNumber;
    }

    String getType() {
        return type;
    }

    double getRentalRate() {
        return rentalRate;
    }

    void setRentalRate(double rentalRate) {
        if (rentalRate > 0) {
            this.rentalRate = rentalRate;
        } else {
            System.out.println("Rental rate must be positive!");
        }
    }

    abstract double calculateRentalCost(int days);

    public void displayDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Type: " + type);
        System.out.println("Rental Rate (per day): $" + rentalRate);
    }
}

interface Insurable {
    public double calculateInsurance();
    public String getInsuranceDetails();
}

class Car extends Vehicle implements Insurable {
    private String insurancePolicyNumber;

    Car(String vehicleNumber, double rentalRate, String insurancePolicyNumber) {
        super(vehicleNumber, "Car", rentalRate);
        this.insurancePolicyNumber = insurancePolicyNumber;
    }

    double calculateRentalCost(int days) {
        return getRentalRate() * days;
    }

    public double calculateInsurance() {
        return getRentalRate() * 0.15;
    }

    public String getInsuranceDetails() {
        return "Car Insurance Policy: " + insurancePolicyNumber;
    }
}

class Bike extends Vehicle implements Insurable {
    private String insurancePolicyNumber;

    Bike(String vehicleNumber, double rentalRate, String insurancePolicyNumber) {
        super(vehicleNumber, "Bike", rentalRate);
        this.insurancePolicyNumber = insurancePolicyNumber;
    }

    double calculateRentalCost(int days) {
        return getRentalRate() * days;
    }

    public double calculateInsurance() {
        return getRentalRate() * 0.10;
    }

    public String getInsuranceDetails() {
        return "Bike Insurance Policy: " + insurancePolicyNumber;
    }
}

class Truck extends Vehicle implements Insurable {
    private String insurancePolicyNumber;

    Truck(String vehicleNumber, double rentalRate, String insurancePolicyNumber) {
        super(vehicleNumber, "Truck", rentalRate);
        this.insurancePolicyNumber = insurancePolicyNumber;
    }

    double calculateRentalCost(int days) {
        return getRentalRate() * days + 50;
    }

    public double calculateInsurance() {
        return getRentalRate() * 0.20;
    }

    public String getInsuranceDetails() {
        return "Truck Insurance Policy: " + insurancePolicyNumber;
    }
}

public class VehicleRentalSystem {
    public static void main(String[] args) {
        int rentalDays = 5;

        Vehicle v1 = new Car("CAR123", 100, "C-INS-101");
        v1.displayDetails();
        double rentalCost1 = v1.calculateRentalCost(rentalDays);
        double insuranceCost1 = ((Insurable)v1).calculateInsurance();
        System.out.println("Rental Cost for " + rentalDays + " days: $" + rentalCost1);
        System.out.println("Insurance Cost: $" + insuranceCost1);
        System.out.println("Insurance Details: " + ((Insurable)v1).getInsuranceDetails());
        System.out.println("---------------------------------");

        Vehicle v2 = new Bike("BIKE456", 50, "B-INS-202");
        v2.displayDetails();
        double rentalCost2 = v2.calculateRentalCost(rentalDays);
        double insuranceCost2 = ((Insurable)v2).calculateInsurance();
        System.out.println("Rental Cost for " + rentalDays + " days: $" + rentalCost2);
        System.out.println("Insurance Cost: $" + insuranceCost2);
        System.out.println("Insurance Details: " + ((Insurable)v2).getInsuranceDetails());
        System.out.println("---------------------------------");

        Vehicle v3 = new Truck("TRUCK789", 200, "T-INS-303");
        v3.displayDetails();
        double rentalCost3 = v3.calculateRentalCost(rentalDays);
        double insuranceCost3 = ((Insurable)v3).calculateInsurance();
        System.out.println("Rental Cost for " + rentalDays + " days: $" + rentalCost3);
        System.out.println("Insurance Cost: $" + insuranceCost3);
        System.out.println("Insurance Details: " + ((Insurable)v3).getInsuranceDetails());
        System.out.println("---------------------------------");
    }
}
