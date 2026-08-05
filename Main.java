import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Initialize Scanner and Registry
        Scanner scanner = new Scanner(System.in);
        PlanetRegistry registry = new PlanetRegistry();
        boolean running = true;

        System.out.println("Welcome to the AstroLog Exoplanet Tracker!");

        // Create the while loop for the menu
        while (running) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Add Planet");
            System.out.println("2. View All");
            System.out.println("3. Find Habitable Candidates");
            System.out.println("4. Exit");
            System.out.print("Choose an option (1-4): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    // Prompt for data, create object, and save it
                    System.out.print("Enter planet name: ");
                    String name = scanner.nextLine();
                    
                    System.out.print("Enter distance from star (in AU, e.g., 1.0): ");
                    double distance = Double.parseDouble(scanner.nextLine());
                    
                    System.out.print("Enter mass (relative to Earth, e.g., 1.0): ");
                    double mass = Double.parseDouble(scanner.nextLine());
                    
                    System.out.print("Enter atmosphere type (e.g., Oxygen-Nitrogen): ");
                    String atmosphere = scanner.nextLine();

                    Exoplanet newPlanet = new Exoplanet(name, distance, mass, atmosphere);
                    registry.addPlanet(newPlanet);
                    break;
                    
                case "2":
                    registry.displayAllPlanets();
                    break;
                    
                case "3":
                    registry.findHabitablePlanets();
                    break;
                    
                case "4":
                    System.out.println("Saving data...");
                    registry.exportToCSV(); 
                    System.out.println("Shutting down AstroLog. Goodbye!");
                    running = false;
                    break;
                    
                default:
                    System.out.println("Invalid option. Please enter 1, 2, 3, or 4.");
            
            }
        }
        
        // Clean up resources
        scanner.close();
    }
}
