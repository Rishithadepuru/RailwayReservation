package Java;
import java.util.*;

public class RailwayReservation {
    private static final Scanner sc = new Scanner(System.in);
    private static final ArrayList<Train> trains = new ArrayList<>();
    private static int passengerID = 1;

    public static void main(String[] args) {
        initializeTrains();

        while (true) {
            System.out.println("\n--- Railway Reservation System ---");
            System.out.println("1. Book Ticket");
            System.out.println("2. Cancel Ticket");
            System.out.println("3. Print Train Details");
            System.out.println("4. Check PNR Status");
            System.out.println("5. Search Train by Class Availability");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int ch = readInt();

            switch (ch) {
                case 1 -> handleBooking();
                case 2 -> handleCancellation();
                case 3 -> printAllTrains();
                case 4 -> checkPNRStatus();
                case 5 -> searchTrainByClass();
                case 6 -> {
                    System.out.println("Exiting... Thank you for using Railway Reservation!");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void initializeTrains() {
        for (int i = 0; i < 2; i++) {
            trains.add(new Train());
        }
    }

    private static void handleBooking() {
        System.out.print("Enter Train ID: ");
        int tid = readInt();
        Train currentTrain = getTrainById(tid);
        if (currentTrain == null) return;

        System.out.print("Enter number of tickets: ");
        int ticketCount = readInt();
        if (ticketCount <= 0) {
            System.out.println("Invalid ticket count.");
            return;
        }

        List<String[]> passengerInfos = new ArrayList<>();

        for (int i = 1; i <= ticketCount; i++) {
            System.out.println("\nEnter details for Passenger " + i + ":");

            System.out.print("Name: ");
            sc.nextLine();
            String name = sc.nextLine();

            System.out.print("Age: ");
            int age = readInt();

            System.out.print("Gender: ");
            String gender = sc.next();

            System.out.print("Class (Sleeper/AC/General): ");
            String cls = sc.next();

            passengerInfos.add(new String[]{name, String.valueOf(age), gender, cls});
        }

        currentTrain.addPassengerDetails(passengerID, passengerInfos);
        System.out.println("Booking Successful! Your PNR: " + tid + "-" + passengerID);
        currentTrain.trainSummary();

        passengerID++;
    }

    private static void handleCancellation() {
        System.out.print("Enter Train ID: ");
        int tid = readInt();
        Train currentTrain = getTrainById(tid);
        if (currentTrain == null) return;

        System.out.print("Enter Passenger ID to cancel: ");
        int pid = readInt();

        currentTrain.cancelTicket(pid);
        currentTrain.trainSummary();
    }

    private static void printAllTrains() {
        for (Train t : trains) {
            if (t.passengerDetails.isEmpty()) {
                System.out.println("No passengers for Train " + t.trainID);
            } else {
                t.printDetails();
            }
        }
    }

    private static void checkPNRStatus() {
        System.out.print("Enter PNR (TrainID-PassengerID): ");
        String pnr = sc.next();

        String[] parts = pnr.split("-");
        if (parts.length != 2) {
            System.out.println("Invalid PNR format.");
            return;
        }

        int tid = Integer.parseInt(parts[0]);
        int pid = Integer.parseInt(parts[1]);

        Train train = getTrainById(tid);
        if (train == null) {
            System.out.println("Invalid Train ID.");
            return;
        }

        if (train.passengerDetails.containsKey(pid)) {
            System.out.println("PNR Status: CONFIRMED");
            System.out.println(train.passengerDetails.get(pid));
        } else {
            System.out.println("PNR Status: Not found or Waitlisted.");
        }
    }

    private static void searchTrainByClass() {
        System.out.print("Enter class to search (Sleeper/AC/General): ");
        String cls = sc.next();

        boolean found = false;
        for (Train t : trains) {
            if (t.seats.containsKey(cls) && t.seats.get(cls) > 0) {
                System.out.println("Train " + t.trainID + " has " + t.seats.get(cls) + " seats available in " + cls);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No trains with available seats in " + cls);
        }
    }

    private static Train getTrainById(int tid) {
        for (Train t : trains) {
            if (t.trainID == tid) return t;
        }
        System.out.println("Invalid Train ID.");
        return null;
    }

    private static int readInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            sc.next();
        }
        return sc.nextInt();
    }
}

