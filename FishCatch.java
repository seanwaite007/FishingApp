/**
 * FishCatch - Class to represent a single fish caught during a fishing trip
 * 
 * This class stores all the information about one fish catch:
 * - What type of fish was caught (species)
 * - How much the fish weighed
 * - What lure or bait was used to catch it
 * 
 * Each FishCatch represents one individual fish that was caught.
 */
public class FishCatch {
    // The species/type of fish that was caught (e.g., "Largemouth Bass", "Rainbow Trout")
    private String species;
    
    // The weight of the fish in pounds (e.g., 3.5, 0.8)
    private double weight;
    
    // The lure or bait used to catch this fish (e.g., "Plastic worm", "Spinner")
    private String lure;
    
    /**
     * Constructor - Creates a new fish catch with the given information
     * 
     * @param species The type of fish that was caught
     * @param weight The weight of the fish in pounds
     * @param lure The lure or bait used to catch the fish
     */
    public FishCatch(String species, double weight, String lure) {
        this.species = species;
        this.weight = weight;
        this.lure = lure;
    }
    
    /**
     * Gets the species/type of fish that was caught
     * 
     * @return The fish species name
     */
    public String getSpecies() {
        return species;
    }
    
    /**
     * Gets the weight of the fish in pounds
     * 
     * @return The fish weight as a decimal number
     */
    public double getWeight() {
        return weight;
    }
    
    /**
     * Gets the lure or bait used to catch this fish
     * 
     * @return The lure/bait description
     */
    public String getLure() {
        return lure;
    }
    
    /**
     * Changes the species of this fish catch
     * This method allows updating fish information if needed
     * 
     * @param species The new species name
     */
    public void setSpecies(String species) {
        this.species = species;
    }
    
    /**
     * Changes the weight of this fish catch
     * This method allows updating fish information if needed
     * 
     * @param weight The new weight in pounds
     */
    public void setWeight(double weight) {
        this.weight = weight;
    }
    
    /**
     * Changes the lure used for this fish catch
     * This method allows updating fish information if needed
     * 
     * @param lure The new lure/bait description
     */
    public void setLure(String lure) {
        this.lure = lure;
    }
    
    /**
     * Creates a string representation of this fish catch
     * This is used when displaying fish information to the user
     * 
     * @return A formatted string describing the fish catch
     */
    @Override
    public String toString() {
        return String.format("%s - %.2f lbs (caught with %s)", species, weight, lure);
    }
} 