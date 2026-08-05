import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;

public void exportToCSV() {
    if (planets.isEmpty()) {
        System.out.println("No planets to save. Skipping export.");
        return;
    }

    // Using a try-with-resources block to automatically close the file writer
    try (FileWriter writer = new FileWriter("planets.csv")) {
        // Write the CSV header
        writer.write("Name,Distance(AU),Mass(Earths),Atmosphere,HabitabilityScore\n");
        
        // Loop through and write each planet's data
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