// Import necessary Java libraries for the program
import java.util.*;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * FishingApp - Main application class for tracking fishing trips and catches
 * 
 * This program helps anglers log their fishing trips, record fish catches,
 * and analyze their fishing data to improve future outings.
 * 
 * Features:
 * - Add new fishing trips with date, location, weather, and fish catches
 * - View all recorded trips in a formatted display
 * - Calculate and display fishing statistics
 * - Save and load data between program sessions
 */
public class FishingApp {
    // Store all fishing trips in memory during program execution
    private static List<FishingTrip> trips = new ArrayList<>();
    
    // Name of the file where trip data will be saved
    private static final String DATA_FILE = "fishing_data.txt";
    
    // Scanner object to read user input from keyboard
    private static final Scanner scanner = new Scanner(System.in);
    
    /**
     * Main method - Entry point of the program
     * This method runs when the program starts and controls the main program loop
     */
    public static void main(String[] args) {
        // Load any previously saved fishing trip data when program starts
        loadDataFromFile();
        
        // Main program loop - runs until user chooses to exit
        while (true) {
            // Show the main menu options to the user
            displayMainMenu();
            
            // Get the user's menu choice (1-4)
            int choice = getMenuChoice();
            
            // Process the user's choice using a switch statement
            switch (choice) {
                case 1:
                    // User chose to add a new fishing trip
                    addTrip();
                    break;
                case 2:
                    // User chose to view all recorded trips
                    viewAllTrips();
                    break;
                case 3:
                    // User chose to see fishing statistics
                    showStatistics();
                    break;
                case 4:
                    // User chose to exit the program
                    saveDataToFile(); // Save data before exiting
                    System.out.println("Thank you for using Fishing App! Goodbye!");
                    scanner.close(); // Close the input scanner
                    System.exit(0); // End the program
                default:
                    // User entered an invalid choice
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    /**
     * Displays the main menu options to the user
     * This method prints the menu and waits for user input
     */
    private static void displayMainMenu() {
        System.out.println("\n=== FISHING APP ===");
        System.out.println("1. Add Trip");
        System.out.println("2. View All Trips");
        System.out.println("3. Show Statistics");
        System.out.println("4. Exit");
        System.out.print("Enter your choice (1-4): ");
    }
    
    /**
     * Gets and validates the user's menu choice
     * This method ensures the user enters a valid number (1-4)
     * 
     * @return The user's validated menu choice as an integer
     */
    private static int getMenuChoice() {
        // Keep asking for input until user enters a valid number
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number (1-4).");
            scanner.next(); // Clear the invalid input
        }
        return scanner.nextInt(); // Return the valid number
    }
    
    /**
     * Handles the process of adding a new fishing trip
     * This method collects all the information for a fishing trip:
     * - Trip date
     * - Location name
     * - Weather conditions
     * - Fish catches (if any)
     */
    private static void addTrip() {
        // Clear any leftover input from previous menu selection
        scanner.nextLine(); // Consume the newline character
        
        System.out.println("\n=== ADD NEW FISHING TRIP ===");
        
        // Get the trip date from the user with validation
        LocalDate tripDate = getTripDate();
        
        // Get the location where the fishing trip took place
        System.out.print("Enter location name: ");
        String location = scanner.nextLine();
        
        // Get weather and fishing conditions notes
        System.out.print("Enter weather/conditions notes: ");
        String weather = scanner.nextLine();
        
        // Create a new FishingTrip object with the collected information
        FishingTrip trip = new FishingTrip(tripDate, location, weather);
        
        // Add fish catches to this trip (if any fish were caught)
        addFishCatches(trip);
        
        // Add the completed trip to our list of all trips
        trips.add(trip);
        
        System.out.println("Trip added successfully!");
    }
    
    /**
     * Gets and validates a trip date from the user
     * This method ensures the date is in the correct MM-DD-YYYY format
     * 
     * @return A valid LocalDate object representing the trip date
     */
    private static LocalDate getTripDate() {
        // Create a date formatter that expects MM-DD-YYYY format
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd-yyyy");
        LocalDate date = null; // Will hold the valid date
        
        // Keep asking for a date until user enters a valid one
        while (date == null) {
            System.out.print("Enter trip date (MM-DD-YYYY): ");
            String dateStr = scanner.nextLine();
            
            try {
                // Try to parse the user's input as a date
                date = LocalDate.parse(dateStr, formatter);
            } catch (DateTimeParseException e) {
                // If the date format is invalid, show error and ask again
                System.out.println("Invalid date format. Please use MM-DD-YYYY (e.g., 05-15-2024).");
            }
        }
        
        return date; // Return the valid date
    }
    
    /**
     * Handles adding fish catches to a fishing trip
     * This method allows the user to add multiple fish catches to a single trip
     * 
     * @param trip The FishingTrip object to add fish catches to
     */
    private static void addFishCatches(FishingTrip trip) {
        System.out.println("\n=== ADD FISH CATCHES ===");
        
        // Keep asking if user wants to add fish catches until they say no
        while (true) {
            System.out.print("Add a fish catch? (y/n): ");
            String response = scanner.nextLine().toLowerCase(); // Convert to lowercase for easier comparison
            
            // If user doesn't want to add a fish catch, break out of the loop
            if (!response.equals("y") && !response.equals("yes")) {
                break;
            }
            
            // Get the species of fish caught
            System.out.print("Enter fish species: ");
            String species = scanner.nextLine();
            
            // Get the weight of the fish with validation
            double weight = getFishWeight();
            
            // Get the lure or bait used to catch the fish
            System.out.print("Enter lure or bait used: ");
            String lure = scanner.nextLine();
            
            // Create a new FishCatch object with the collected information
            FishCatch fishCatch = new FishCatch(species, weight, lure);
            
            // Add this fish catch to the current trip
            trip.addFishCatch(fishCatch);
            
            System.out.println("Fish catch added!");
        }
    }
    
    /**
     * Gets and validates a fish weight from the user
     * This method ensures the weight is a positive number
     * 
     * @return A valid positive number representing the fish weight in pounds
     */
    private static double getFishWeight() {
        double weight = -1; // Start with invalid weight
        
        // Keep asking for weight until user enters a valid positive number
        while (weight <= 0) {
            System.out.print("Enter fish weight in pounds: ");
            try {
                // Try to convert user input to a number
                weight = Double.parseDouble(scanner.nextLine());
                if (weight <= 0) {
                    System.out.println("Weight must be greater than 0.");
                }
            } catch (NumberFormatException e) {
                // If user enters text instead of a number, show error
                System.out.println("Please enter a valid number.");
            }
        }
        
        return weight; // Return the valid weight
    }
    
    /**
     * Displays all recorded fishing trips in a formatted list
     * This method shows each trip with its details and fish catches
     */
    private static void viewAllTrips() {
        // Check if there are any trips to display
        if (trips.isEmpty()) {
            System.out.println("\nNo trips recorded yet.");
            return; // Exit the method early if no trips exist
        }
        
        // Display header and total trip count
        System.out.println("\n=== ALL FISHING TRIPS ===");
        System.out.println("Total trips: " + trips.size());
        System.out.println();
        
        // Loop through each trip and display its information
        for (int i = 0; i < trips.size(); i++) {
            FishingTrip trip = trips.get(i);
            
            // Display trip number and basic information
            System.out.println("TRIP #" + (i + 1));
            System.out.println("Date: " + trip.getDate().format(DateTimeFormatter.ofPattern("MM-dd-yyyy")));
            System.out.println("Location: " + trip.getLocation());
            System.out.println("Weather: " + trip.getWeather());
            System.out.println("Fish caught: " + trip.getFishCatches().size());
            
            // If any fish were caught, display the details of each catch
            if (!trip.getFishCatches().isEmpty()) {
                System.out.println("Catches:");
                for (FishCatch fish : trip.getFishCatches()) {
                    System.out.println("  - " + fish.getSpecies() + " (" + fish.getWeight() + " lbs) - " + fish.getLure());
                }
            }
            System.out.println(); // Add blank line between trips
        }
    }
    
    /**
     * Calculates and displays fishing statistics
     * This method analyzes all trips and fish catches to provide useful insights
     */
    private static void showStatistics() {
        // Check if there are any trips to analyze
        if (trips.isEmpty()) {
            System.out.println("\nNo trips recorded yet. No statistics available.");
            return; // Exit the method early if no trips exist
        }
        
        System.out.println("\n=== FISHING STATISTICS ===");
        
        // Initialize variables to track statistics
        int totalTrips = trips.size();
        int totalFish = 0;
        double totalWeight = 0;
        FishCatch biggestFish = null; // Will hold the largest fish caught
        Map<String, Integer> lureCount = new HashMap<>(); // Track how often each lure is used
        
        // Loop through all trips and fish to calculate statistics
        for (FishingTrip trip : trips) {
            for (FishCatch fish : trip.getFishCatches()) {
                totalFish++;
                totalWeight += fish.getWeight();
                
                // Track the biggest fish (highest weight)
                if (biggestFish == null || fish.getWeight() > biggestFish.getWeight()) {
                    biggestFish = fish;
                }
                
                // Count how many times each lure was used
                String lure = fish.getLure().toLowerCase(); // Convert to lowercase for consistent counting
                lureCount.put(lure, lureCount.getOrDefault(lure, 0) + 1);
            }
        }
        
        // Display the calculated statistics
        System.out.println("Total trips logged: " + totalTrips);
        System.out.println("Total fish caught: " + totalFish);
        
        // Show biggest fish if any fish were caught
        if (biggestFish != null) {
            System.out.println("Biggest fish: " + biggestFish.getSpecies() + " (" + biggestFish.getWeight() + " lbs)");
        }
        
        // Calculate and show average fish weight if any fish were caught
        if (totalFish > 0) {
            double avgWeight = totalWeight / totalFish;
            System.out.printf("Average fish weight: %.2f lbs%n", avgWeight);
        }
        
        // Find and display the most frequently used lure
        if (!lureCount.isEmpty()) {
            // Find the lure with the highest usage count
            String mostUsedLure = lureCount.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .get().getKey();
            int usageCount = lureCount.get(mostUsedLure);
            System.out.println("Most frequently used lure: " + mostUsedLure + " (" + usageCount + " times)");
        }
        
        System.out.println(); // Add blank line after statistics
    }
    
    /**
     * Loads fishing trip data from the saved file
     * This method reads the data file and reconstructs the trips in memory
     */
    private static void loadDataFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(DATA_FILE))) {
            String line;
            FishingTrip currentTrip = null; // Tracks the trip we're currently building
            
            // Read the file line by line
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("TRIP:")) {
                    // This line contains trip information
                    String[] parts = line.substring(5).split("\\|"); // Remove "TRIP:" and split by pipe
                    LocalDate date = LocalDate.parse(parts[0]); // Parse the date
                    String location = parts[1]; // Get location
                    String weather = parts[2]; // Get weather
                    
                    // Create a new trip with this information
                    currentTrip = new FishingTrip(date, location, weather);
                    trips.add(currentTrip); // Add to our list of trips
                    
                } else if (line.startsWith("FISH:") && currentTrip != null) {
                    // This line contains fish catch information
                    String[] parts = line.substring(5).split("\\|"); // Remove "FISH:" and split by pipe
                    String species = parts[0]; // Get fish species
                    double weight = Double.parseDouble(parts[1]); // Get fish weight
                    String lure = parts[2]; // Get lure used
                    
                    // Create a new fish catch and add it to the current trip
                    FishCatch fishCatch = new FishCatch(species, weight, lure);
                    currentTrip.addFishCatch(fishCatch);
                }
            }
        } catch (FileNotFoundException e) {
            // File doesn't exist yet - this is normal for first-time users
            // No need to show an error message
        } catch (IOException e) {
            // Some other error occurred while reading the file
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
    
    /**
     * Saves fishing trip data to a file for permanent storage
     * This method writes all trips and fish catches to the data file
     */
    private static void saveDataToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_FILE))) {
            // Loop through each trip and save its information
            for (FishingTrip trip : trips) {
                // Write trip information in format: TRIP:date|location|weather
                writer.println("TRIP:" + trip.getDate() + "|" + trip.getLocation() + "|" + trip.getWeather());
                
                // Write each fish catch for this trip
                for (FishCatch fish : trip.getFishCatches()) {
                    // Write fish information in format: FISH:species|weight|lure
                    writer.println("FISH:" + fish.getSpecies() + "|" + fish.getWeight() + "|" + fish.getLure());
                }
            }
        } catch (IOException e) {
            // If there's an error saving the file, show an error message
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
} 