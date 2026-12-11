import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class ExamStudent {
    String usn;
    String name;
    Integer marks; // Wrapper object
    Result status;

    ExamStudent(String usn, String name, int rawMarks) {
        this.usn = usn;
        this.name = name;
        this.marks = rawMarks; // Autoboxing: int -> Integer
        evaluateResult();
    }

    void evaluateResult() {
        int m = marks; // Unboxing: Integer -> int
        if (m == -1) {
            status = Result.ABSENT;
        } else if (m >= 40) {
            status = Result.PASS;
        } else {
            status = Result.FAIL;
        }
    }

    void display() {
        System.out.println("USN: " + usn + " | Name: " + name + " | Marks: " + marks + " | Result: " + status);
    }
}

public class P10_ExamResultEnumAutoboxing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        String usn = sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Marks (-1 for Absent): ");
        int marks = sc.nextInt();

        ExamStudent s = new ExamStudent(usn, name, marks);
        System.out.println("\n--- Examination Result ---");
        s.display();

        sc.close();
    }
}
