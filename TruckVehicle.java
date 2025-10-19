// ==================== Truck.java ====================
/**
 * Truck Class - Implements Vehicle and TruckVehicle interfaces
 * Represents a truck with specific attributes like cargo capacity and transmission
 * 
 * @author Student Name
 * @version 1.0
 */
class Truck implements Vehicle, TruckVehicle {
    // Instance variables
    private String make;
    private String model;
    private int year;
    private double cargoCapacity;
    private String transmissionType;
    
    /**
     * Constructor to create a Truck object
     * @param make Manufacturer of the truck
     * @param model Model of the truck
     * @param year Year of manufacture
     * @throws IllegalArgumentException if year is invalid
     */
    public Truck(String make, String model, int year) {
        if (year < 1900 || year > 2025) {
            throw new IllegalArgumentException("Invalid year. Must be between 1900 and 2025.");
        }
        this.make = make;
        this.model = model;
        this.year = year;
    }
    
    @Override
    public String getMake() {
        return make;
    }
    
    @Override
    public String getModel() {
        return model;
    }
    
    @Override
    public int getYear() {
        return year;
    }
    
    @Override
    public void setCargoCapacity(double capacity) {
        if (capacity <= 0 || capacity > 50) {
            throw new IllegalArgumentException("Cargo capacity must be between 0 and 50 tons.");
        }
        this.cargoCapacity = capacity;
    }
    
    @Override
    public double getCargoCapacity() {
        return cargoCapacity;
    }
    
    @Override
    public void setTransmissionType(String transmission) {
        String lowerTransmission = transmission.toLowerCase();
        if (!lowerTransmission.equals("manual") && !lowerTransmission.equals("automatic")) {
            throw new IllegalArgumentException("Transmission type must be manual or automatic.");
        }
        this.transmissionType = transmission;
    }
    
    @Override
    public String getTransmissionType() {
        return transmissionType;
    }
    
    @Override
    public void displayInfo() {
        System.out.println("\n========= TRUCK DETAILS =========");
        System.out.println("Make: " + make);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Cargo Capacity: " + cargoCapacity + " tons");
        System.out.println("Transmission Type: " + transmissionType);
        System.out.println("=================================\n");
    }
}/**
 * TruckVehicle Interface - Defines contract for truck-specific attributes
 */
interface TruckVehicle {
    void setCargoCapacity(double capacity);
    double getCargoCapacity();
    void setTransmissionType(String transmission);
    String getTransmissionType();
}
