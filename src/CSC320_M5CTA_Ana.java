import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;

public class CSC320_M5CTA_Ana {

    public static void main(String[] args) {
        // I'm creating a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // I'm creating two ArrayLists to store days and temperatures
        ArrayList<String> days = new ArrayList<>();
        ArrayList<Double> temperatures = new ArrayList<>();

        // I'm declaring variables I'll need
        int dayChoice;              // User's menu selection for which day
        double temperature;         // The temperature value entered by user

        // I'm displaying a welcome message
        System.out.println("=========================================");
        System.out.println("    Weekly Average Temperature Tracker");
        System.out.println("=========================================");


        // INITIALIZING ARRAYLISTS
        // I'm populating the days ArrayList with the seven days of the week
        days.add("Monday");
        days.add("Tuesday");
        days.add("Wednesday");
        days.add("Thursday");
        days.add("Friday");
        days.add("Saturday");
        days.add("Sunday");

        // I'm initializing the temperatures ArrayList with zeros as placeholders
        // I'm using a FOR loop to create space for 7 temperature values
        for (int i = 0; i < 7; i++) {
            temperatures.add(0.0);
        }

        // MAIN PROGRAM LOOP
        // I'm using a do-while loop to keep the program running until user exits
        do {
            // I'm displaying the menu with current temperature status
            displayMenuWithStatus(days, temperatures);

            // I'm getting a valid menu choice from the user
            dayChoice = getValidMenuChoice(input);

            // PROCESSING USER'S MENU CHOICE
            // I'm using decision constructs to handle different menu options
            if (dayChoice >= 1 && dayChoice <= 7) {
                // User selected a specific day (1-7) to enter temperature

                // I'm displaying which day was selected
                // I'm subtracting 1 from dayChoice to account for ArrayList indices starting at 0
                System.out.println();
                System.out.println("You selected: " + days.get(dayChoice - 1));

                // I'm checking if this day already has a temperature using IF decision + ArrayList
                if (temperatures.get(dayChoice - 1) != 0.0) {
                    System.out.println("Current temperature: " + temperatures.get(dayChoice - 1) + " degrees");
                    System.out.println("(This will be overwritten with new value)");
                }

                // I'm getting a valid temperature from the user
                temperature = getValidTemperature(input);

                // I'm storing the temperature in the ArrayList at the correct index
                temperatures.set(dayChoice - 1, temperature);

                System.out.println("Temperature recorded successfully!");

            } else if (dayChoice == 8) {
                // User wants to see the current weekly summary
                displayWeeklySummary(days, temperatures);

            } else if (dayChoice == 9) {
                // User wants to exit the program
                System.out.println();
                System.out.println("Thank you for using the Weekly Temperature Tracker!");
                System.out.println("Goodbye!");
            }

        } while (dayChoice != 9);

        // I'm closing the scanner to prevent resource leaks
        input.close();
    }

    /**
     * This method displays the menu with current status of entered temperatures
     * I use a FOR loop and IF decision to show which days have data
     */
     public static void displayMenuWithStatus(ArrayList<String> days, ArrayList<Double> temperatures) {
         System.out.println("");
         System.out.println("              Select a Day");
         System.out.println("");

        // FOR LOOP + DECISION: Displaying Menu with Status
        // I'm using a FOR loop to display each day with its current status
        for (int i = 0; i < days.size(); i++) {
            // I'm getting the day name and temperature from the ArrayLists
            String day = days.get(i);
            double temp = temperatures.get(i);

            // I'm using an IF statement to check if temperature has been entered
            if (temp != 0.0) {
                // Temperature has been entered so I display it
                System.out.printf("   %d. %-12s [%.1f°]%n", (i + 1), day, temp);
            } else {
                // No temperature entered yet so show "Not entered"
                System.out.printf("   %d. %-12s [Not entered]%n", (i + 1), day);
            }
        }

        System.out.println("   8. Display Week Summary");
        System.out.println("   9. Exit Program");
        System.out.println("=========================================");
    }

    /**
     * This method gets a valid menu choice from the user (1-9)
     * I use a while loop to keep asking until valid input is received
     * This prevents endless loops by validating input
     */
    public static int getValidMenuChoice(Scanner input) {
        // I'm declaring variables for this method
        int choice = 0;
        boolean validInput = false;

        // I'm looping until I get valid input
        while (!validInput) {
            System.out.print("Enter your choice (1-9): ");

            try {
                // I'm trying to read an integer from the user
                choice = input.nextInt();

                // I'm checking if the choice is within valid range (1-9)
                if (choice < 1 || choice > 9) {
                    System.out.println("Error: Please enter a number between 1 and 9");
                } else {
                    // The input is valid
                    validInput = true;
                }

            } catch (InputMismatchException e) {
                // The user entered something that's not a number
                System.out.println("Error: Please enter a number between 1 and 9");
                input.next(); // I'm clearing the invalid input from the buffer
            }
        }

        return choice;
    }

    /**
     * This method gets a valid temperature from the user
     * I validate that the input is numeric and within reasonable range (-50 to 150)
     * I use a while loop to keep asking until valid input is received
     */
    public static double getValidTemperature(Scanner input) {
        // I'm declaring variables for this method
        double temperature = 0.0;
        boolean validInput = false;

        // I'm looping until I get valid input
        while (!validInput) {
            System.out.print("Enter the average temperature for this day: ");

            try {
                // I'm trying to read a double from the user
                temperature = input.nextDouble();

                // I'm checking if temperature is within reasonable range
                if (temperature < -50 || temperature > 150) {
                    System.out.println("Error: Temperature must be between -50 and 150 degrees");
                } else {
                    // The input is valid
                    validInput = true;
                }

            } catch (InputMismatchException e) {
                // The user entered something that's not a number
                System.out.println("Error: Please enter a numeric temperature value");
                input.next(); // I'm clearing the invalid input from the buffer
            }
        }

        return temperature;
    }

    /**
     * This method displays the weekly summary
     * I use FOR loops to iterate through both ArrayLists
     * I use IF decisions to calculate average only for entered temperatures
     */
    public static void displayWeeklySummary(ArrayList<String> days, ArrayList<Double> temperatures) {
        System.out.println();
        System.out.println("=========================================");
        System.out.println("       Weekly Temperature Summary");
        System.out.println("=========================================");

        // FOR LOOP: Displaying Each Day and Temperature
        // I'm using a for loop to display each day with its temperature
        for (int i = 0; i < days.size(); i++) {
            // I'm getting the day and temperature from their respective ArrayLists
            String day = days.get(i);
            double temp = temperatures.get(i);

            // I'm displaying the day and temperature formatted nicely
            System.out.printf("%-12s: %.1f degrees%n", day, temp);
        }

        // FOR LOOP + DECISION: Calculating Weekly Average
        // I'm calculating the weekly average temperature
        double sum = 0.0;
        int count = 0;  // I'm counting how many days have temperatures entered

        // I'm using a FOR loop with IF decision to sum only entered temperatures
        // This demonstrates looping and decision constructs combined with ArrayLists
        for (int i = 0; i < temperatures.size(); i++) {
            // I'm checking if this day has a temperature entered
            if (temperatures.get(i) != 0.0) {
                sum += temperatures.get(i);
                count++;
            }
        }

        // I'm displaying the weekly average
        System.out.println("=========================================");

        // I'm using an IF statement to decide how to calculate average
        if (count > 0) {
            // If at least one temperature was entered, then I calculate the average
            double average = sum / count;
            System.out.printf("Weekly Average: %.1f degrees (based on %d days)%n", average, count);
        } else {
            // If no temperatures entered yet, I display not entered
            System.out.println("Weekly Average: No temperatures entered yet");
        }

        System.out.println("=========================================");
    }
}