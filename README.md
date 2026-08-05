# AstroLog: Exoplanet Habitability Tracker 🪐

AstroLog is a Java-based command-line engine that processes data about newly discovered exoplanets and calculates a "Habitability Index" to determine their likelihood of supporting life.

This project was developed to demonstrate Object-Oriented Programming (OOP) principles, modern Java 8+ features, file I/O operations, and a standard Agile/GitHub project management workflow.

## 🚀 Features

*   **Habitability Scoring Algorithm:** Evaluates planets based on their proximity to the Goldilocks zone (distance from star), mass, and atmospheric composition.
*   **Advanced Data Processing:** Utilizes modern **Java Streams and Lambdas** to filter, sort, and rank the most habitable exoplanet candidates efficiently.
*   **Data Persistence:** Automatically exports session data to a `planets.csv` file upon application exit using Java File I/O (`FileWriter`).
*   **Interactive CLI:** A robust, scanner-based command-line interface with input sanitization.

## Technical Stack

*   **Language:** Java (JDK 8+)
*   **Key Libraries:** `java.util.ArrayList`, `java.util.Scanner`, `java.util.stream.*`, `java.io.FileWriter`
*   **Workflow:** Agile Kanban (GitHub Projects), Issue Tracking, Pull Request-driven development.

## How to Run

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/yourusername/AstroLog.git](https://github.com/yourusername/AstroLog.git)
   cd AstroLog```

2. **Compile the Java files:**
   ```bash
   javac Main.java Exoplanet.java PlanetRegistry.java```

3. **Run the application:**
   ```bash
   java Main```


## Usage Example
When you run the application, you will be greeted with the main menu:
```
Welcome to the AstroLog Exoplanet Tracker!

--- Main Menu ---
1. Add Planet
2. View All
3. Find Habitable Candidates
4. Exit
Choose an option (1-4): 
```

### Adding a Planet
Select 1 and follow the prompts to log a new exoplanet:
*   **Name**: Kepler-186f
*   **Distance from Star (AU)**: 0.43
*   **Mash (Earths)**: 1.1
*   **Atmosphere**: Oxygen-Nitrogen

### Finding Candidates
Select 3 to trigger the Java Streams engine, which will filter out any planets with a score below 50 and sort the remaining candidates from best to worst.

### Exporting Data
Select 4 to safely shut down the app. The system will automatically generate or update a planets.csv file in your project directory containing all logged data.