// ==================== VehicleRentalSystem.java ====================
import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * VehicleRentalSystem - Main application class
 * Manages the vehicle rental system and provides user interface
 * 
 * @author Student Name
 * @version 1.0
 */
public class VehicleRentalSystem {
    // ArrayList to store all vehicles
    private static ArrayList<Vehicle> vehicles = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    /**
     * Main method - Entry point of the application
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        boolean running = true;
        
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   WELCOME TO VEHICLE RENTAL SYSTEM    ║");
        System.out.println("╚════════════════════════════════════════╝\n");
        
        while (running) {
            try {
                displayMenu();
                int choice = getIntInput("Enter your choice: ");
                
                switch (choice) {
                    case 1:
                        addCar();
                        break;
                    case 2:
                        addMotorcycle();
                        break;
                    case 3:
                        addTruck();
                        break;
                    case 4:
                        displayAllVehicles();
                        break;
                    case 5:
                        System.out.println("\n╔════════════════════════════════════════╗");
                        System.out.println("║  Thank you for using our system!      ║");
                        System.out.println("╚════════════════════════════════════════╝");
                        running = false;
                        break;
                    default:
                        System.out.println("\n❌ Invalid choice! Please select 1-5.");
                }
            } catch (Exception e) {
                System.out.println("\n❌ Error: " + e.getMessage());
                scanner.nextLine(); // Clear buffer
            }
        }
        
        scanner.close();
    }
    
    /**
     * Displays the main menu
     */
    private static void displayMenu() {
        System.out.println("\n========================================");
        System.out.println("        VEHICLE RENTAL SYSTEM MENU      ");
        System.out.println("========================================");
        System.out.println("1. Add Car");
        System.out.println("2. Add Motorcycle");
        System.out.println("3. Add Truck");
        System.out.println("4. Display All Vehicles");
        System.out.println("5. Exit");
        System.out.println("========================================");
    }
    
    /**
     * Adds a new car to the system
     * Handles user input and validation
     */
    private static void addCar() {
        System.out.println("\n--- ADD NEW CAR ---");
        
        try {
            String make = getStringInput("Enter car make: ");
            String model = getStringInput("Enter car model: ");
            int year = getIntInput("Enter year of manufacture: ");
            
            Car car = new Car(make, model, year);
            
            int doors = getIntInput("Enter number of doors: ");
            car.setNumberOfDoors(doors);
            
            String fuelType = getStringInput("Enter fuel type (petrol/diesel/electric): ");
            car.setFuelType(fuelType);
            
            vehicles.add(car);
            System.out.println("\n✅ Car added successfully!");
            
        } catch (IllegalArgumentException e) {
            System.out.println("\n❌ Error adding car: " + e.getMessage());
        }
    }
    
    /**
     * Adds a new motorcycle to the system
     * Handles user input and validation
     */
    private static void addMotorcycle() {
        System.out.println("\n--- ADD NEW MOTORCYCLE ---");
        
        try {
            String make = getStringInput("Enter motorcycle make: ");
            String model = getStringInput("Enter motorcycle model: ");
            int year = getIntInput("Enter year of manufacture: ");
            
            Motorcycle motorcycle = new Motorcycle(make, model, year);
            
            int wheels = getIntInput("Enter number of wheels: ");
            motorcycle.setNumberOfWheels(wheels);
            
            String type = getStringInput("Enter motorcycle type (sport/cruiser/off-road): ");
            motorcycle.setMotorcycleType(type);
            
            vehicles.add(motorcycle);
            System.out.println("\n✅ Motorcycle added successfully!");
            
        } catch (IllegalArgumentException e) {
            System.out.println("\n❌ Error adding motorcycle: " + e.getMessage());
        }
    }
    
    /**
     * Adds a new truck to the system
     * Handles user input and validation
     */
    private static void addTruck() {
        System.out.println("\n--- ADD NEW TRUCK ---");
        
        try {
            String make = getStringInput("Enter truck make: ");
            String model = getStringInput("Enter truck model: ");
            int year = getIntInput("Enter year of manufacture: ");
            
            Truck truck = new Truck(make, model, year);
            
            double capacity = getDoubleInput("Enter cargo capacity (in tons): ");
            truck.setCargoCapacity(capacity);
            
            String transmission = getStringInput("Enter transmission type (manual/automatic): ");
            truck.setTransmissionType(transmission);
            
            vehicles.add(truck);
            System.out.println("\n✅ Truck added successfully!");
            
        } catch (IllegalArgumentException e) {
            System.out.println("\n❌ Error adding truck: " + e.getMessage());
        }
    }
    
    /**
     * Displays all vehicles in the system
     */
    private static void displayAllVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("\n⚠️  No vehicles in the system yet.");
            return;
        }
        
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║        ALL VEHICLES IN SYSTEM         ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("Total Vehicles: " + vehicles.size());
        
        for (Vehicle vehicle : vehicles) {
            vehicle.displayInfo();
        }
    }
    
    /**
     * Gets string input from user with validation
     * @param prompt Message to display to user
     * @return String entered by user
     */
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        
        if (input.isEmpty()) {
            throw new IllegalArgumentException("Input cannot be empty.");
        }
        
        return input;
    }
    
    /**
     * Gets integer input from user with validation
     * @param prompt Message to display to user
     * @return Integer entered by user
     */
    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        try {
            int value = scanner.nextInt();
            scanner.nextLine(); // Clear buffer
            return value;
        } catch (InputMismatchException e) {
            scanner.nextLine(); // Clear buffer
            throw new IllegalArgumentException("Invalid input. Please enter a valid number.");
        }
    }
    
    /**
     * Gets double input from user with validation
     * @param prompt Message to display to user
     * @return Double entered by user
     */
    private static double getDoubleInput(String prompt) {
        System.out.print(prompt);
        try {
            double value = scanner.nextDouble();
            scanner.nextLine(); // Clear buffer
            return value;
        } catch (InputMismatchException e) {
            scanner.nextLine(); // Clear buffer
            throw new IllegalArgumentException("Invalid input. Please enter a valid number.");
        }
    }
}