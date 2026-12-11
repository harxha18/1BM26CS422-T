import java.util.Scanner;

public class P08_EmailStringOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student email address: ");
        String rawEmail = sc.nextLine();

        // 9. Trim leading/trailing spaces
        String email = rawEmail.trim();
        System.out.println("Trimmed Email: " + email);

        // 1. Length of email
        System.out.println("Length: " + email.length());

        // 2 & 3. Extract username and domain
        int atIndex = email.indexOf('@');
        if (atIndex != -1) {
            String username = email.substring(0, atIndex);
            String domain = email.substring(atIndex + 1);
            System.out.println("Username: " + username);
            System.out.println("Domain: " + domain);
            System.out.println("Valid BMSCE Domain: " + domain.equals("bmsce.ac.in"));
        }

        // 4. Convert to lowercase
        String lowerEmail = email.toLowerCase();
        System.out.println("Lowercase Email: " + lowerEmail);

        // 5. Check prefix
        System.out.print("Enter prefix to check (e.g., 1bm25): ");
        String prefix = sc.nextLine();
        System.out.println("Starts with '" + prefix + "': " + lowerEmail.startsWith(prefix.toLowerCase()));

        // 6. Ends with valid domain
        System.out.println("Ends with 'bmsce.ac.in': " + lowerEmail.endsWith("bmsce.ac.in"));

        // 7. Replace domain
        String updatedEmail = lowerEmail.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("Updated Email: " + updatedEmail);

        // 8. Contains sequence
        System.out.println("Contains 'cse': " + lowerEmail.contains("cse"));

        // 10. Compare two emails ignoring case
        System.out.print("Enter second email to compare: ");
        String secondEmail = sc.nextLine().trim();
        System.out.println("Emails identical (ignore case): " + email.equalsIgnoreCase(secondEmail));

        sc.close();
    }
}
