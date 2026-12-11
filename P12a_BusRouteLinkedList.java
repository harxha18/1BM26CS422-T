import java.util.LinkedList;
import java.util.Scanner;

public class P12a_BusRouteLinkedList {
    public static void main(String[] args) {
        LinkedList<String> route = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        route.add("Majestic");
        route.add("Basavanagudi");
        route.add("Jayanagar");

        while (true) {
            System.out.println("\n--- Bus Route Management ---");
            System.out.println("1. Add Stop at Beginning");
            System.out.println("2. Add Stop at End");
            System.out.println("3. Add Stop at Position");
            System.out.println("4. Remove Stop by Name");
            System.out.println("5. Remove Stop by Position");
            System.out.println("6. Search Stop");
            System.out.println("7. Display Route");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 1) {
                System.out.print("Enter stop name: ");
                route.addFirst(sc.nextLine());
                System.out.println("Stop added at beginning.");
            } else if (choice == 2) {
                System.out.print("Enter stop name: ");
                route.addLast(sc.nextLine());
                System.out.println("Stop added at end.");
            } else if (choice == 3) {
                System.out.print("Enter position (0 to " + route.size() + "): ");
                int pos = Integer.parseInt(sc.nextLine());
                System.out.print("Enter stop name: ");
                String stop = sc.nextLine();
                if (pos >= 0 && pos <= route.size()) {
                    route.add(pos, stop);
                    System.out.println("Stop added at position " + pos + ".");
                } else {
                    System.out.println("Invalid position.");
                }
            } else if (choice == 4) {
                System.out.print("Enter stop name to remove: ");
                String stop = sc.nextLine();
                if (route.remove(stop)) {
                    System.out.println("Stop removed successfully.");
                } else {
                    System.out.println("Stop not found.");
                }
            } else if (choice == 5) {
                System.out.print("Enter position to remove: ");
                int pos = Integer.parseInt(sc.nextLine());
                if (pos >= 0 && pos < route.size()) {
                    System.out.println("Removed: " + route.remove(pos));
                } else {
                    System.out.println("Invalid position.");
                }
            } else if (choice == 6) {
                System.out.print("Enter stop name to search: ");
                String stop = sc.nextLine();
                int idx = route.indexOf(stop);
                if (idx != -1) {
                    System.out.println("Stop '" + stop + "' found at position " + idx + ".");
                } else {
                    System.out.println("Stop not found.");
                }
            } else if (choice == 7) {
                System.out.println("Current Bus Route: " + route);
            } else if (choice == 8) {
                break;
            }
        }
        sc.close();
    }
}
