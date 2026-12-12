import java.util.LinkedList;
import java.util.Scanner;

/*
 * Program 13a: Bus Route Management System using LinkedList.
 * Add stops (beginning / end / position), remove (by name / position),
 * search for a stop and display the complete route.
 */
public class BusRouteManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // LinkedList to store bus stops
        LinkedList<String> busStops = new LinkedList<>();

        int choice;
        String stopName;
        int position;

        do {
            System.out.println("\n===== BUS ROUTE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Bus Stop at Beginning");
            System.out.println("2. Add Bus Stop at End");
            System.out.println("3. Add Bus Stop at Specific Position");
            System.out.println("4. Remove Bus Stop by Name");
            System.out.println("5. Remove Bus Stop by Position");
            System.out.println("6. Search Bus Stop");
            System.out.println("7. Display Complete Route");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter bus stop name: ");
                    stopName = sc.nextLine();

                    busStops.addFirst(stopName);

                    System.out.println("Bus stop added at the beginning successfully.");
                    break;

                case 2:
                    System.out.print("Enter bus stop name: ");
                    stopName = sc.nextLine();

                    busStops.addLast(stopName);

                    System.out.println("Bus stop added at the end successfully.");
                    break;

                case 3:
                    System.out.print("Enter bus stop name: ");
                    stopName = sc.nextLine();

                    System.out.print("Enter position (0 to " + busStops.size() + "): ");
                    position = sc.nextInt();

                    if (position >= 0 && position <= busStops.size()) {
                        busStops.add(position, stopName);
                        System.out.println("Bus stop added successfully at position "
                                + position + ".");
                    } else {
                        System.out.println("Invalid position!");
                    }
                    break;

                case 4:
                    System.out.print("Enter bus stop name to remove: ");
                    stopName = sc.nextLine();

                    if (busStops.remove(stopName)) {
                        System.out.println("Bus stop deleted successfully.");
                    } else {
                        System.out.println("Bus stop not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter position to remove (0 to "
                            + (busStops.size() - 1) + "): ");
                    position = sc.nextInt();

                    if (position >= 0 && position < busStops.size()) {
                        String removedStop = busStops.remove(position);
                        System.out.println(removedStop + " deleted successfully.");
                    } else {
                        System.out.println("Invalid position or route is empty!");
                    }
                    break;

                case 6:
                    System.out.print("Enter bus stop name to search: ");
                    stopName = sc.nextLine();

                    if (busStops.contains(stopName)) {
                        int index = busStops.indexOf(stopName);
                        System.out.println("Bus stop found at position: " + index);
                    } else {
                        System.out.println("Bus stop not found!");
                    }
                    break;

                case 7:
                    if (busStops.isEmpty()) {
                        System.out.println("No bus stops available in the route.");
                    } else {
                        System.out.println("\nComplete Bus Route:");

                        for (int i = 0; i < busStops.size(); i++) {
                            System.out.println((i + 1) + ". " + busStops.get(i));
                        }
                    }
                    break;

                case 8:
                    System.out.println("Exiting Bus Route Management System.");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 8);

        sc.close();
    }
}
