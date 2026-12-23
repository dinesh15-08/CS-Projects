package AssignmentGroup2;
import java.util.Scanner;

public class Assignment_G2 {

    static Scanner input = new Scanner(System.in);

    
    static Event[] events = new Event[3];

    static int eventCount = 0;

    public static void main(String[] args) {

       
        events[eventCount++] = new AcademicEvent(
            "E001", "Programming Contest", 100.00, 5, 150.00
        );

        events[eventCount++] = new NonAcademicEvent(
            "E002", "Cultural Night", 200.00, 8, 25.00
        );

        events[eventCount++] = new AcademicEvent(
            "E003", "Research Seminar", 150.00, 3, 200.00
        );

        int choice;

        do {

            System.out.println("\n===== EVENT REGISTRATION SYSTEM =====");
            System.out.println("1. Create New Event");
            System.out.println("2. Register Student");
            System.out.println("3. Search for an Event");
            System.out.println("4. Show Events' Information");
            System.out.println("5. Exit");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    createEvent();
                    break;

                case 2:
                    registerStudent();
                    break;

                case 3:
                    searchEvent();
                    break;

                case 4:
                    showEvents();
                    break;

                case 5:
                    System.out.println(
                        "Thank you for using the system."
                    );
                    break;

                default:
                    System.out.println(
                        "Invalid choice. Please try again."
                    );
            }

        } while (choice != 5);

        input.close();
    }

    
    public static int readInt(String message) {

        while (true) {

            System.out.print(message);

            try {

                return Integer.parseInt(input.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println(
                    "Invalid input. Please enter a valid number."
                );
            }
        }
    }

   
    public static double readDouble(String message) {

        while (true) {

            System.out.print(message);

            try {

                double value = Double.parseDouble(
                    input.nextLine().trim()
                );

                if (Double.isFinite(value) && value >= 0) {
                    return value;
                }

                System.out.println(
                    "Please enter a non-negative amount."
                );

            } catch (NumberFormatException e) {

                System.out.println(
                    "Invalid amount. Please enter a valid number."
                );
            }
        }
    }

   
    public static String readText(String message) {

        while (true) {

            System.out.print(message);

            String value = input.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println(
                "Input cannot be empty. Please try again."
            );
        }
    }

   
    public static int findEvent(String id) {

        for (int i = 0; i < eventCount; i++) {

            if (events[i].getEventId().equalsIgnoreCase(id)) {
                return i;
            }
        }

        return -1;
    }

   
    public static void createEvent() {

        System.out.println("\n===== CREATE NEW EVENT =====");

        System.out.println("1. Academic Event");
        System.out.println("2. Non-Academic Event");

        int type = readInt("Select event type: ");

        if (type != 1 && type != 2) {

            System.out.println("Invalid event type.");
            return;
        }

        String id = readText("Enter Event ID: ");

       
        if (findEvent(id) != -1) {

            System.out.println("Event ID already exists.");
            return;
        }

        String name = readText("Enter Event Name: ");

        double expenses = readDouble(
            "Enter Event Expenses (RM): "
        );

       
        if (eventCount == events.length) {

            Event[] newEvents = new Event[events.length * 2];

            for (int i = 0; i < events.length; i++) {
                newEvents[i] = events[i];
            }

            events = newEvents;
        }

      
        if (type == 1) {

            double fund = readDouble(
                "Enter College Fund (RM): "
            );

            events[eventCount] = new AcademicEvent(
                id, name, expenses, 0, fund
            );
        }

       
        else {

            double fee = readDouble(
                "Enter Registration Fee (RM): "
            );

            events[eventCount] = new NonAcademicEvent(
                id, name, expenses, 0, fee
            );
        }

        eventCount++;

        System.out.println("Event created successfully.");
    }

  
    public static void registerStudent() {

        if (eventCount == 0) {

            System.out.println("No events available.");
            return;
        }

        int choice;

        do {

            System.out.println("\n===== AVAILABLE EVENTS =====");

            for (int i = 0; i < eventCount; i++) {

                System.out.println(
                    (i + 1) + ". "
                    + events[i].getEventName()
                    + " (" + events[i].getEventId() + ")"
                );
            }

            System.out.println("0. Exit registration");

            choice = readInt("Choose an event: ");

            if (choice >= 1 && choice <= eventCount) {

                
                events[choice - 1].register();

                System.out.println("Registration successful.");

                System.out.println(
                    "Event: " +
                    events[choice - 1].getEventName()
                );

                System.out.println(
                    "Total participants: "
                    + events[choice - 1].viewRegisteredNumber()
                );

            } else if (choice != 0) {

                System.out.println("Invalid event number.");
            }

        } while (choice != 0);
    }

 
    public static void searchEvent() {

        System.out.println("\n===== SEARCH FOR AN EVENT =====");

        String keyword = readText(
            "Enter Event ID or Event Name: "
        );

        boolean found = false;

        for (int i = 0; i < eventCount; i++) {

            if (events[i].getEventId().equalsIgnoreCase(keyword)
                    || events[i].getEventName().toLowerCase()
                    .contains(keyword.toLowerCase())) {

                System.out.println("\nEvent found:");

                System.out.println(events[i]);

                found = true;
            }
        }

        if (!found) {

            System.out.println("Event not found.");
        }
    }

    
    public static void showEvents() {

        double totalRevenue = 0;

        System.out.println("\n===== EVENTS' INFORMATION =====");

        if (eventCount == 0) {

            System.out.println("No events available.");
            return;
        }

        for (int i = 0; i < eventCount; i++) {

            Event event = events[i];

            System.out.println("\n------------------------------");

            System.out.println("Event Number: " + (i + 1));

           
            System.out.println(event);

           
            double revenue = event.calculateRevenue();

            if (revenue > 0) {

                System.out.println("Status: Profit");

            } else if (revenue < 0) {

                System.out.println("Status: Loss");

            } else {

                System.out.println("Status: Break-even");
            }

            totalRevenue += revenue;
        }

        System.out.println("\n------------------------------");

        System.out.printf(
            "Total Net Revenue: RM %.2f%n",
            totalRevenue
        );

        System.out.println("Total Events: " + eventCount);
    }
}

