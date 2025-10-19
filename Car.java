// ==================== Car.java ====================
/**
 * Car Class - Implements Vehicle and CarVehicle interfaces
 * Represents a car with specific attributes like doors and fuel type
 * 
 * @author Student Name
 * @version 1.0
 */
class Car implements Vehicle, CarVehicle {
    // Instance variables
    private String make;
    private String model;
    private int year;
    private int numberOfDoors;
    private String fuelType;
    
    /**
     * Constructor to create a Car object
     * @param make Manufacturer of the car
     * @param model Model of the car
     * @param year Year of manufacture
     * @throws IllegalArgumentException if year is invalid
     */
    public Car(String make, String model, int year) {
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
    public void setNumberOfDoors(int doors) {
        if (doors <= 0 || doors > 6) {
            throw new IllegalArgumentException("Number of doors must be between 1 and 6.");
        }
        this.numberOfDoors = doors;
    }
    
    @Override
    public int getNumberOfDoors() {
        return numberOfDoors;
    }
    
    @Override
    public void setFuelType(String fuelType) {
        String lowerFuelType = fuelType.toLowerCase();
        if (!lowerFuelType.equals("petrol") && !lowerFuelType.equals("diesel") && !lowerFuelType.equals("electric")) {
            throw new IllegalArgumentException("Fuel type must be petrol, diesel, or electric.");
        }
        this.fuelType = fuelType;
    }
    
    @Override
    public String getFuelType() {
        return fuelType;
    }
    
    @Override
    public void displayInfo() {
        System.out.println("\n========== CAR DETAILS ==========");
        System.out.println("Make: " + make);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Number of Doors: " + numberOfDoors);
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("=================================\n");
    }
}
