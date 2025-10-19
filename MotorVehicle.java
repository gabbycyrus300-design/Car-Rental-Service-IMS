// ==================== Motorcycle.java ====================
/**
 * Motorcycle Class - Implements Vehicle and MotorVehicle interfaces
 * Represents a motorcycle with specific attributes like wheels and type
 * 
 * @author Student Name
 * @version 1.0
 */
class Motorcycle implements Vehicle, MotorVehicle {
    // Instance variables
    private String make;
    private String model;
    private int year;
    private int numberOfWheels;
    private String motorcycleType;
    
    /**
     * Constructor to create a Motorcycle object
     * @param make Manufacturer of the motorcycle
     * @param model Model of the motorcycle
     * @param year Year of manufacture
     * @throws IllegalArgumentException if year is invalid
     */
    public Motorcycle(String make, String model, int year) {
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
    public void setNumberOfWheels(int wheels) {
        if (wheels <= 0 || wheels > 3) {
            throw new IllegalArgumentException("Number of wheels must be between 1 and 3.");
        }
        this.numberOfWheels = wheels;
    }
    
    @Override
    public int getNumberOfWheels() {
        return numberOfWheels;
    }
    
    @Override
    public void setMotorcycleType(String type) {
        String lowerType = type.toLowerCase();
        if (!lowerType.equals("sport") && !lowerType.equals("cruiser") && !lowerType.equals("off-road")) {
            throw new IllegalArgumentException("Motorcycle type must be sport, cruiser, or off-road.");
        }
        this.motorcycleType = type;
    }
    
    @Override
    public String getMotorcycleType() {
        return motorcycleType;
    }
    
    @Override
    public void displayInfo() {
        System.out.println("\n====== MOTORCYCLE DETAILS =======");
        System.out.println("Make: " + make);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Number of Wheels: " + numberOfWheels);
        System.out.println("Motorcycle Type: " + motorcycleType);
        System.out.println("=================================\n");
    }
}
/**
 * MotorVehicle Interface - Defines contract for motorcycle-specific attributes
 */
interface MotorVehicle {
    void setNumberOfWheels(int wheels);
    int getNumberOfWheels();
    void setMotorcycleType(String type);
    String getMotorcycleType();
}
