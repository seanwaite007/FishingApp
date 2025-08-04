// Import necessary Java libraries for date handling and collections
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * FishingTrip - Class to represent a single fishing trip
 * 
 * This class stores all the information about one fishing trip:
 * - When the trip took place (date)
 * - Where the trip took place (location)
 * - What the weather/conditions were like
 * - What fish were caught during the trip
 * 
 * Each FishingTrip can have multiple fish catches, or none at all.
 */
public class FishingTrip {
    // The date when this fishing trip took place
    private LocalDate date;
    
    // The location where the fishing trip occurred
    private String location;
    
    // Notes about weather and fishing conditions
    private String weather;
    
    // List of all fish caught during this trip
    private List<FishCatch> fishCatches;
    
    /**
     * Constructor - Creates a new fishing trip with the given information
     * 
     * @param date The date of the fishing trip
     * @param location Where the fishing trip took place
     * @param weather Weather and fishing conditions notes
     */
    public FishingTrip(LocalDate date, String location, String weather) {
        this.date = date;
        this.location = location;
        this.weather = weather;
        // Initialize an empty list to store fish catches
        this.fishCatches = new ArrayList<>();
    }
    
    /**
     * Gets the date of this fishing trip
     * 
     * @return The date when the trip took place
     */
    public LocalDate getDate() {
        return date;
    }
    
    /**
     * Gets the location where this fishing trip took place
     * 
     * @return The location name
     */
    public String getLocation() {
        return location;
    }
    
    /**
     * Gets the weather and conditions notes for this trip
     * 
     * @return The weather/conditions description
     */
    public String getWeather() {
        return weather;
    }
    
    /**
     * Gets a copy of all fish catches from this trip
     * Returns a copy instead of the original list for data safety
     * 
     * @return A list containing all fish caught during this trip
     */
    public List<FishCatch> getFishCatches() {
        return new ArrayList<>(fishCatches); // Return a copy for encapsulation
    }
    
    /**
     * Adds a fish catch to this fishing trip
     * 
     * @param fishCatch The fish catch to add to this trip
     */
    public void addFishCatch(FishCatch fishCatch) {
        fishCatches.add(fishCatch);
    }
    
    /**
     * Gets the total number of fish caught during this trip
     * 
     * @return The number of fish caught (0 if no fish were caught)
     */
    public int getTotalFishCaught() {
        return fishCatches.size();
    }
    
    /**
     * Calculates the total weight of all fish caught during this trip
     * 
     * @return The total weight in pounds (0.0 if no fish were caught)
     */
    public double getTotalWeight() {
        // Use Java streams to sum up all fish weights
        return fishCatches.stream()
                .mapToDouble(FishCatch::getWeight)
                .sum();
    }
    
    /**
     * Creates a string representation of this fishing trip
     * This is used when printing trip information
     * 
     * @return A formatted string describing the trip
     */
    @Override
    public String toString() {
        return String.format("Fishing Trip on %s at %s - %d fish caught", 
                           date, location, fishCatches.size());
    }
} 