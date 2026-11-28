import java.util.Scanner;

// Lab 2: class Student with USN and Name, accept/display methods, multiple objects.
class Student {
    private String usn;
    private String name;

    // Accept student details from the user
    public void accept(Scanner sc) {
        System.out.print("  Enter USN: ");
        usn = sc.nextLine().trim();
        System.out.print("  Enter Name: ");
        name = sc.nextLine().trim();
    }

    // Display student details
    public void display() {
        System.out.println("  USN  : " + usn);
        System.out.println("  Name : " + name);
    }
}

public class Lab02_Student {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = Integer.parseInt(sc.nextLine().trim());

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1) + ":");
            students[i] = new Student();
            students[i].accept(sc);
        }

        System.out.println("\n===== Student Details =====");
        for (int i = 0; i < n; i++) {
            System.out.println("Student " + (i + 1) + ":");
            students[i].display();
        }
        sc.close();
    }
}
