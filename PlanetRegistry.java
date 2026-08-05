import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class PlanetRegistry {
    // The list that holds our planets
    private ArrayList<Exoplanet> planets;

    // Constructor
    public PlanetRegistry() {
        this.planets = new ArrayList<>();
    }

    public void addPlanet(Exoplanet planet) {
        planets.add(planet);
        System.out.println("Success: " + planet.getName() + " has been added to the registry.");
    }

    public void displayAllPlanets() {
        if (planets.isEmpty()) {
            System.out.println("The registry is currently empty. Go discover some planets!");
            return;
        }
        
        System.out.println("\n=== AstroLog Exoplanet Registry ===");
        for (Exoplanet planet : planets) {
            System.out.println(planet.toString()); 
        }
        System.out.println("===================================");
    }

    public void findHabitablePlanets() {
    List topCandidates = planets.stream()
        .filter(p -> p.calculateHabitabilityScore() >= 50)
        .sorted(Comparator.comparingInt(Exoplanet::calculateHabitabilityScore).reversed())
        .collect(Collectors.toList());

    if (topCandidates.isEmpty()) {
        System.out.println("No highly habitable planets found yet (Score >= 50).");
        return;
    }

    System.out.println("\n=== Top Habitable Candidates ===");
    topCandidates.forEach(p -> System.out.println(p.toString()));
    System.out.println("================================");
}

    public void exportToCSV() {
        if (planets.isEmpty()) {
            System.out.println("No planets to save. Skipping export.");
            return;
        }

        try (FileWriter writer = new FileWriter("planets.csv")) {
            writer.write("Name,Distance(AU),Mass(Earths),Atmosphere,HabitabilityScore\n");
            
            for (Exoplanet p : planets) {
                writer.write(String.format("%s,%.2f,%.2f,%s,%d\n", 
                    p.getName(), 
                    p.getDistanceFromStar(), 
                    p.getMass(), 
                    p.getAtmosphereType(), 
                    p.calculateHabitabilityScore()));
            }
            System.out.println("Success: Data exported to planets.csv!");
        } catch (IOException e) {
            System.out.println("An error occurred while saving the data: " + e.getMessage());
        }
    }
}