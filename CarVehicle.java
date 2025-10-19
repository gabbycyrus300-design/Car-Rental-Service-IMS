// ==================== CarVehicle.java ====================
/**
 * CarVehicle Interface - Defines contract for car-specific attributes
 * Extends vehicle functionality with car-specific properties
 * 
 * @author Student Name
 * @version 1.0
 */
public interface CarVehicle {
    /**
     * Sets the number of doors for the car
     * @param doors Number of doors (must be positive)
     */
    void setNumberOfDoors(int doors);
    
    /**
     * Gets the number of doors
     * @return int representing number of doors
     */
    int getNumberOfDoors();
    
    /**
     * Sets the fuel type for the car
     * @param fuelType Type of fuel (petrol, diesel, or electric)
     */
    void setFuelType(String fuelType);
    
    /**
     * Gets the fuel type
     * @return String representing the fuel type
     */
    String getFuelType();
}
