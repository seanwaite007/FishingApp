# Fishing App - Java Command Line Application

A comprehensive fishing trip logging application that helps anglers track their fishing trips, catches, and analyze their fishing data for better future outings.

## Features

### Input Data Collection
- **Trip Date**: Entered in MM-DD-YYYY format with validation
- **Location Name**: Where the fishing trip took place
- **Weather/Conditions**: Brief notes about weather and fishing conditions
- **Fish Catches**: For each fish caught (zero or more):
  - Species name
  - Weight in pounds
  - Lure or bait used

### Program Actions
1. **Add Trip**: Collect and store fishing trip data
2. **View All Trips**: Display a formatted list of all recorded trips
3. **Show Statistics**: Calculate and display fishing statistics
4. **Exit**: Save data and exit the program

### Statistics Calculated
- Total trips logged
- Total fish caught
- Biggest fish (species + weight)
- Most frequently used lure
- Average fish weight (if at least one fish)

### Data Persistence
- All data is automatically saved to `fishing_data.txt`
- Data is loaded when the program starts
- Simple text-based storage format for easy reading

## How to Compile and Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Command line/terminal access

### Compilation
1. Open a command prompt/terminal in the project directory
2. Compile all Java files:
   ```bash
   javac *.java
   ```

### Running the Application
1. After compilation, run the main class:
   ```bash
   java FishingApp
   ```

### Example Usage

```
=== FISHING APP ===
1. Add Trip
2. View All Trips
3. Show Statistics
4. Exit
Enter your choice (1-4): 1

=== ADD NEW FISHING TRIP ===
Enter trip date (MM-DD-YYYY): 05-15-2024
Enter location name: Lake Michigan
Enter weather/conditions notes: Sunny, light breeze, 75°F

=== ADD FISH CATCHES ===
Add a fish catch? (y/n): y
Enter fish species: Largemouth Bass
Enter fish weight in pounds: 3.5
Enter lure or bait used: Plastic worm
Fish catch added!
Add a fish catch? (y/n): n
Trip added successfully!
```

## File Structure

- `FishingApp.java` - Main application class with menu system and file I/O
- `FishingTrip.java` - Class representing a fishing trip
- `FishCatch.java` - Class representing individual fish catches
- `fishing_data.txt` - Data file (created automatically)
- `README.md` - This documentation file

## Data Storage Format

The application uses a simple text-based format for data storage:

```
TRIP:2024-05-15|Lake Michigan|Sunny, light breeze, 75°F
FISH:Largemouth Bass|3.5|Plastic worm
FISH:Bluegill|0.8|Live worm
```

## Benefits

This application solves the problem of scattered fishing data by providing:
- **Centralized Data Storage**: All fishing information in one place
- **Data-Driven Insights**: Statistics help identify what works best
- **Easy Access**: Simple command-line interface
- **Persistence**: Data is saved between sessions
- **Analysis**: Track patterns in catches, locations, and techniques

Perfect for anglers who want to improve their fishing success through data analysis! 