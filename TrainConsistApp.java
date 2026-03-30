import java.util.ArrayList;
import java.util.List;

/**
 * Train Consist Management Application
 * UC1: Initialize Train and Display Consist Summary
 *
 * This program initializes an empty train consist
 * and displays the initial state.
 *
 * @author rayak25
 * @version 1.0
 */
public class TrainConsistApp {

    public static void main(String[] args) {

        // Welcome Message
        System.out.println("======================================");
        System.out.println(" Train Consist Management App ");
        System.out.println("======================================");

        // Initialize Train Consist (Dynamic List)
        List<String> trainConsist = new ArrayList<>();

        // Display Initial State
        System.out.println("\nInitializing train consist...");
        System.out.println("Initial bogie count: " + trainConsist.size());

        System.out.println("\nApplication is running...");
    }
}