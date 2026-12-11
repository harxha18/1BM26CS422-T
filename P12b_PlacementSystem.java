import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;

class PlacementStudent {
    String usn;
    String name;
    String branch;
    double cgpa;

    PlacementStudent(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    public String toString() {
        return "USN: " + usn + " | Name: " + name + " | Branch: " + branch + " | CGPA: " + cgpa;
    }
}

public class P12b_PlacementSystem {
    public static void main(String[] args) {
        ArrayList<PlacementStudent> list = new ArrayList<>();
        HashMap<String, PlacementStudent> map = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Placement Registration System ---");
            System.out.println("1. Register Student");
            System.out.println("2. Search Student by USN");
            System.out.println("3. Remove Student Record");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 1) {
                System.out.print("Enter USN: ");
                String usn = sc.nextLine();
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Branch: ");
                String branch = sc.nextLine();
                System.out.print("Enter CGPA: ");
                double cgpa = Double.parseDouble(sc.nextLine());

                PlacementStudent s = new PlacementStudent(usn, name, branch, cgpa);
                list.add(s);
                map.put(usn, s);
                System.out.println("Student registered successfully.");
            } else if (choice == 2) {
                System.out.print("Enter USN to search: ");
                String usn = sc.nextLine();
                PlacementStudent s = map.get(usn);
                if (s != null) {
                    System.out.println("Record Found -> " + s);
                } else {
                    System.out.println("Student not found.");
                }
            } else if (choice == 3) {
                System.out.print("Enter USN to remove: ");
                String usn = sc.nextLine();
                PlacementStudent removed = map.remove(usn);
                if (removed != null) {
                    list.remove(removed);
                    System.out.println("Student record removed successfully.");
                } else {
                    System.out.println("Student not found.");
                }
            } else if (choice == 4) {
                System.out.println("\nRegistered Students:");
                Iterator<PlacementStudent> it = list.iterator();
                while (it.hasNext()) {
                    System.out.println(it.next());
                }
            } else if (choice == 5) {
                break;
            }
        }
        sc.close();
    }
}
