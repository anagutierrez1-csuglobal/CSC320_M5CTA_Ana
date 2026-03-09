import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import java.util.InputMismatchException;

public class CSC320_M5CTA_Ana {
    public static void main(String[] args) {

        // Variable declaration
        Scanner input = new Scanner(System.in);
        int dayChoice;
        double temperature;

        // Initialize days ArrayList with the seven days of the week
        ArrayList<String> days = new ArrayList<>();
        days.add("Monday");
        days.add("Tuesday");
        days.add("Wednesday");
        days.add("Thursday");
        days.add("Friday");
        days.add("Saturday");
        days.add("Sunday");

        // Initialize temperatures ArrayList with null placeholders
        ArrayList<Double> temperatures = new ArrayList<>(Collections.nCopies(7, null));

        // Display welcome message
        System.out.println("=========================================");
        System.out.println("   Weekly Average Temperature Tracker");
        System.out.println("=========================================");

        // Main program loop — runs until user exits
        do {
            // Display menu with current temperature status
            displayMenuWithStatus(days, temperatures);

            // Get valid menu choice from user
            dayChoice = getValidMenuChoice(input);

            // Process user menu choice using decision constructs
            if (dayChoice >= 1 && dayChoice <= 7) {
                System.out.println();
                System.out.println("You selected: " + days.get(dayChoice - 1));

                // Check if day already has a temperature entered
                if (temperatures.get(dayChoice - 1) != null) {
                    System.out.println("Current temperature: " + temperatures.get(dayChoice - 1) + " degrees");
                    System.out.println("(This will be overwritten with new value)");
                }

                // Get valid temperature from user
                temperature = getValidTemperature(input);

                // Store temperature in ArrayList at correct index
                temperatures.set(dayChoice - 1, temperature);
                System.out.println("Temperature recorded successfully!");

            } else if (dayChoice == 8) {
                displayWeeklySummary(days, temperatures);
            } else if (dayChoice == 9) {
                System.out.println();
                System.out.println("Thank you for using the Weekly Temperature Tracker!");
                System.out.println("Goodbye!");
            }

        } while (dayChoice != 9);

        // Close scanner to prevent resource leaks
        input.close();
    }

    // Displays menu with current status of each day's temperature
    public static void displayMenuWithStatus(ArrayList<String> days, ArrayList<Double> temperatures) {
        System.out.println("");
        System.out.println("          Select a Day");
        System.out.println("");

        // Display each day with its entered temperature or "Not entered"
        for (int i = 0; i < days.size(); i++) {
            String day = days.get(i);
            Double temp = temperatures.get(i);

            if (temp != null) {
                System.out.printf("   %d. %-12s [%.1f°]%n", (i + 1), day, temp);
            } else {
                System.out.printf("   %d. %-12s [Not entered]%n", (i + 1), day);
            }
        }
        System.out.println("   8. Display Week Summary");
        System.out.println("   9. Exit Program");
        System.out.println("=========================================");
    }

    // Validates and returns menu choice between 1 and 9
    public static int getValidMenuChoice(Scanner input) {
        int choice = 0;
        boolean validInput = false;

        while (!validInput) {
            System.out.print("Enter your choice (1-9): ");
            try {
                choice = input.nextInt();

                if (choice < 1 || choice > 9) {
                    System.out.println("Error: Please enter a number between 1 and 9");
                } else {
                    validInput = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a number between 1 and 9");
                // Clear invalid input from buffer
                input.next();
            }
        }
        return choice;
    }

    // Validates and returns temperature input within range -50 to 150
    public static double getValidTemperature(Scanner input) {
        double temperature = 0.0;
        boolean validInput = false;

        while (!validInput) {
            System.out.print("Enter the average temperature for this day: ");
            try {
                temperature = input.nextDouble();

                if (temperature < -50 || temperature > 150) {
                    System.out.println("Error: Temperature must be between -50 and 150 degrees");
                } else {
                    validInput = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a numeric temperature value");
                // Clear invalid input from buffer
                input.next();
            }
        }
        return temperature;
    }

    // Displays weekly summary of all entered temperatures and calculates average
    public static void displayWeeklySummary(ArrayList<String> days, ArrayList<Double> temperatures) {
        System.out.println();
        System.out.println("=========================================");
        System.out.println("     Weekly Temperature Summary");
        System.out.println("=========================================");

        // Display each day and temperature
        for (int i = 0; i < days.size(); i++) {
            String day = days.get(i);
            Double temp = temperatures.get(i);
            if (temp != null) {
                System.out.printf("%-12s: %.1f degrees%n", day, temp);
            } else {
                System.out.printf("%-12s: Not entered%n", day);
            }
        }

        // Calculate weekly average from entered temperatures only
        double sum = 0.0;
        int count = 0;

        for (int i = 0; i < temperatures.size(); i++) {
            if (temperatures.get(i) != null) {
                sum += temperatures.get(i);
                count++;
            }
        }

        System.out.println("=========================================");
        if (count > 0) {
            double average = sum / count;
            System.out.printf("Weekly Average: %.1f degrees (based on %d days)%n", average, count);
        } else {
            System.out.println("Weekly Average: No temperatures entered yet");
        }
        System.out.println("=========================================");
    }
}