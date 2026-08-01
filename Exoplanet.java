public class Exoplanet {
    private String name;
    private double distanceFromStar; // In AU (Astronomical Units)
    private double mass;             // Relative to Earth
    private String atmosphereType;

    // Constructor
    public Exoplanet(String name, double distanceFromStar, double mass, String atmosphereType) {
        this.name = name;
        this.distanceFromStar = distanceFromStar;
        this.mass = mass;
        this.atmosphereType = atmosphereType;
    }

    // Getters
    public String getName() {
        return name;
    }

    public double getDistanceFromStar() {
        return distanceFromStar;
    }

    public double getMass() {
        return mass;
    }

    public String getAtmosphereType() {
        return atmosphereType;
    }

    public int calculateHabitabilityScore() {
    int score = 0;

    // Distance logic (Goldilocks zone)
    if (this.distanceFromStar >= 0.8 && this.distanceFromStar <= 1.2) {
        score += 50;
    }

    // Mass logic (Requires enough gravity, but not too much)
    if (this.mass >= 0.5 && this.mass <= 2.0) {
        score += 30;
    }

    // Note: Using .equalsIgnoreCase() so it catches "oxygen-nitrogen" or "Oxygen-Nitrogen"
    if (this.atmosphereType != null && this.atmosphereType.equalsIgnoreCase("Oxygen-Nitrogen")) {
        score += 20;
    }

    // Return the final score
    return score;
}

    @Override
    public String toString() {
        return String.format("Planet: %s | Distance: %.2f AU | Mass: %.2f Earths | Atmosphere: %s | Habitability Score: %d/100", 
                            name, distanceFromStar, mass, atmosphereType, calculateHabitabilityScore());
    }
}