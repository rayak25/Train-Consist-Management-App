import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.Comparator;
import java.util.stream.Collectors;

/**
 * Train Consist Management Application
 * UC1–UC10 Implementation
 *
 * UC1: Initialize Train and Display Consist Summary
 * UC2: Dynamic addition/removal of passenger bogies
 * UC3: Track unique bogie IDs using HashSet
 * UC4: Read-only search of available bogies
 * UC5: Booking request intake queue (FIFO)
 * UC6: Maintain insertion order with uniqueness (LinkedHashSet)
 * UC7: Sort passenger bogies by seating capacity
 * UC8: Filter passenger bogies using Stream API
 * UC9: Group passenger bogies using Stream collectors
 * UC10: Aggregate total seating capacity using Stream reduction
 *
 * Author: rayak25
 * Version: 1.10
 */
public class TrainConsistApp {

    // ================= UC4–UC7 Bogie domain object =================
    static class PassengerBogie {
        String id;
        String type;
        int availableSeats;

        public PassengerBogie(String id, String type, int availableSeats) {
            this.id = id;
            this.type = type;
            this.availableSeats = availableSeats;
        }

        @Override
        public String toString() {
            return id + " | " + type + " | Seats Available: " + availableSeats;
        }
    }

    // ================= UC5 Reservation class =================
    static class Reservation {
        String guestName;
        String roomType;
        int numberOfRooms;

        public Reservation(String guestName, String roomType, int numberOfRooms) {
            this.guestName = guestName;
            this.roomType = roomType;
            this.numberOfRooms = numberOfRooms;
        }

        @Override
        public String toString() {
            return guestName + " | " + roomType + " | Rooms Requested: " + numberOfRooms;
        }
    }

    // ================= UC5 Booking queue =================
    static class BookingRequestQueue {
        private Queue<Reservation> queue = new LinkedList<>();

        public void submitRequest(Reservation reservation) {
            queue.offer(reservation);
            System.out.println("Request submitted: " + reservation);
        }

        public Reservation processNextRequest() {
            return queue.poll();
        }

        public int pendingRequests() {
            return queue.size();
        }
    }

    public static void main(String[] args) {

        // ================= UC1–UC2: Initialize Train and Manage Bogies =================
        System.out.println("======================================");
        System.out.println(" Train Consist Management App ");
        System.out.println("======================================");

        List<String> trainConsist = new ArrayList<>();
        trainConsist.add("Sleeper");
        trainConsist.add("AC Chair");
        trainConsist.add("First Class");
        trainConsist.remove("AC Chair");

        System.out.println("\nFinal bogie list after UC1–UC2: " + trainConsist);

        // ================= UC3: Track Unique Bogie IDs =================
        Set<String> bogieIDs = new HashSet<>();
        bogieIDs.add("B001");
        bogieIDs.add("B002");
        bogieIDs.add("B003");
        bogieIDs.add("B001"); // duplicate ignored
        System.out.println("\nUnique bogie IDs (UC3): " + bogieIDs);

        // ================= UC4: Read-Only Search =================
        List<PassengerBogie> bogieInventory = new ArrayList<>();
        bogieInventory.add(new PassengerBogie("B001", "Sleeper", 40));
        bogieInventory.add(new PassengerBogie("B002", "AC Chair", 0));
        bogieInventory.add(new PassengerBogie("B003", "First Class", 20));

        System.out.println("\nAvailable bogies for assignment (UC4):");
        for (PassengerBogie bogie : bogieInventory) {
            if (bogie.availableSeats > 0) {
                System.out.println(bogie);
            }
        }

        // ================= UC5: Booking Request Intake (FIFO Queue) =================
        System.out.println("\n--- UC5: Booking Request Intake ---");
        BookingRequestQueue bookingQueue = new BookingRequestQueue();
        bookingQueue.submitRequest(new Reservation("Alice", "Single", 1));
        bookingQueue.submitRequest(new Reservation("Bob", "Double", 2));
        bookingQueue.submitRequest(new Reservation("Charlie", "Suite", 1));

        System.out.println("\nProcessing booking requests in FIFO order:");
        while (bookingQueue.pendingRequests() > 0) {
            Reservation nextRequest = bookingQueue.processNextRequest();
            System.out.println("Processing: " + nextRequest);
        }

        // ================= UC6: Maintain Insertion Order with Uniqueness =================
        System.out.println("\n--- UC6: Train Formation with LinkedHashSet ---");
        LinkedHashSet<String> orderedBogieSet = new LinkedHashSet<>();
        orderedBogieSet.add("Engine");
        orderedBogieSet.add("Sleeper");
        orderedBogieSet.add("Cargo");
        orderedBogieSet.add("Guard");
        orderedBogieSet.add("Sleeper"); // duplicate ignored
        System.out.println("Final train formation (ordered & unique): " + orderedBogieSet);

        // ================= UC7: Sort Passenger Bogies by Seating Capacity =================
        System.out.println("\n--- UC7: Sort Passenger Bogies by Capacity ---");
        List<PassengerBogie> passengerBogies = new ArrayList<>();
        passengerBogies.add(new PassengerBogie("B001", "Sleeper", 40));
        passengerBogies.add(new PassengerBogie("B002", "AC Chair", 30));
        passengerBogies.add(new PassengerBogie("B003", "First Class", 20));
        passengerBogies.add(new PassengerBogie("B004", "Sleeper", 50)); // additional for UC9 demo

        passengerBogies.sort(Comparator.comparingInt(b -> b.availableSeats));

        System.out.println("Passenger bogies sorted by seating capacity:");
        passengerBogies.forEach(System.out::println);

        // ================= UC8: Filter Passenger Bogies using Stream API =================
        System.out.println("\n--- UC8: Filter Passenger Bogies by Capacity > 60 ---");
        List<PassengerBogie> largeCapacityBogies = passengerBogies.stream()
                .filter(b -> b.availableSeats > 60)
                .collect(Collectors.toList());

        if (largeCapacityBogies.isEmpty()) {
            System.out.println("No bogies have seating capacity greater than 60.");
        } else {
            System.out.println("Bogies with seating capacity > 60:");
            largeCapacityBogies.forEach(System.out::println);
        }

        // ================= UC9: Group Passenger Bogies using Stream Collectors =================
        System.out.println("\n--- UC9: Group Passenger Bogies by Type ---");
        Map<String, List<PassengerBogie>> groupedBogies = passengerBogies.stream()
                .collect(Collectors.groupingBy(b -> b.type));

        groupedBogies.forEach((type, list) -> {
            System.out.println("Bogie Type: " + type);
            list.forEach(System.out::println);
        });

        // ================= UC10: Aggregate total seating capacity =================
        System.out.println("\n--- UC10: Aggregate Total Seating Capacity ---");
        int totalCapacity = passengerBogies.stream()
                .map(b -> b.availableSeats)
                .reduce(0, Integer::sum);

        System.out.println("Total seating capacity across all bogies: " + totalCapacity);

        System.out.println("\nApplication is running...");
    }
}