// ==================== Vehicle.java ====================
/**
 * Vehicle Interface - Defines the contract for all vehicle types
 * This interface ensures all vehicles have basic information methods
 * 
 * @author Student Name
 * @version 1.0
 */
public interface Vehicle {
    /**
     * Gets the manufacturer/make of the vehicle
     * @return String representing the vehicle make
     */
    String getMake();
    
    /**
     * Gets the model of the vehicle
     * @return String representing the vehicle model
     */
    String getModel();
    
    /**
     * Gets the year of manufacture
     * @return int representing the manufacturing year
     */
    int getYear();
    
    /**
     * Displays complete information about the vehicle
     */
    void displayInfo();
}
