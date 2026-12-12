import java.util.Scanner;

public class EmailOps {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter email: ");
        String email = sc.nextLine();

        // 9 first, so the rest works on a clean string
        String trimmed = email.trim();
        System.out.println("9. Trimmed: [" + trimmed + "]");
        email = trimmed;

        // 1
        System.out.println("1. Length: " + email.length());

        int at = email.indexOf('@');
        if (at == -1) { System.out.println("Invalid email: no @"); return; }

        // 2
        String username = email.substring(0, at);
        System.out.println("2. Username: " + username);

        // 3
        String domain = email.substring(at + 1);
        System.out.println("3. Domain: " + domain);
        System.out.println(domain.equals("bmsce.ac.in")
            ? "   Belongs to the institution" : "   Not an institution email");

        // 4
        System.out.println("4. Lowercase: " + email.toLowerCase());

        // 5
        System.out.print("Enter prefix to check: ");
        String prefix = sc.nextLine();
        System.out.println(email.startsWith(prefix)
            ? "5. Email starts with " + prefix : "5. Email does not start with " + prefix);

        // 6
        System.out.println("6. " + (email.endsWith("bmsce.ac.in")
            ? "Ends with bmsce.ac.in" : "Does not end with bmsce.ac.in"));

        // 7
        System.out.println("7. Updated: " + email.replace("bmsce.ac.in", "cse.bmsce.ac.in"));

        // 8
        System.out.print("Enter text to search (e.g. cse, 2025): ");
        String key = sc.nextLine();
        System.out.println("8. " + (email.contains(key)
            ? "Contains " + key : "Does not contain " + key));

        // 10
        System.out.print("Enter first email: ");
        String e1 = sc.nextLine();
        System.out.print("Enter second email: ");
        String e2 = sc.nextLine();
        System.out.println("10. " + (e1.equalsIgnoreCase(e2) ? "Identical (ignoring case)" : "Different"));
    }
}
