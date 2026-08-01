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

    @Override
    public String toString() {
        return String.format("Planet: %s | Distance: %.2f AU | Mass: %.2f Earths | Atmosphere: %s", 
                             name, distanceFromStar, mass, atmosphereType);
    }
}