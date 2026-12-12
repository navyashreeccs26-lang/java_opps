import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;

/*
 * Program 13b: College Placement Registration System.
 * Students are kept in an ArrayList (for ordered display with an Iterator)
 * and in a HashMap with USN as key (for fast search and removal).
 */
class Student {
    String usn;
    String name;
    String branch;
    double cgpa;

    // Constructor
    Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    // Display student details
    void displayStudent() {
        System.out.println("USN    : " + usn);
        System.out.println("Name   : " + name);
        System.out.println("Branch : " + branch);
        System.out.println("CGPA   : " + cgpa);
        System.out.println("--------------------------------");
    }
}

public class PlacementRegistration {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ArrayList to store student records
        ArrayList<Student> studentList = new ArrayList<>();

        // HashMap to store USN as key and Student object as value
        HashMap<String, Student> studentMap = new HashMap<>();

        int choice;

        do {
            System.out.println("\n===== COLLEGE PLACEMENT REGISTRATION =====");
            System.out.println("1. Register Student");
            System.out.println("2. Search Student by USN");
            System.out.println("3. Remove Student Record");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter USN: ");
                    String usn = sc.nextLine();

                    // Check whether USN already exists
                    if (studentMap.containsKey(usn)) {
                        System.out.println("Student with this USN is already registered!");
                        break;
                    }

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine();

                    System.out.print("Enter CGPA: ");
                    double cgpa = sc.nextDouble();
                    sc.nextLine();

                    if (cgpa < 0 || cgpa > 10) {
                        System.out.println("Invalid CGPA! Enter a value between 0 and 10.");
                        break;
                    }

                    // Create Student object
                    Student s = new Student(usn, name, branch, cgpa);

                    // Add student to ArrayList and HashMap
                    studentList.add(s);
                    studentMap.put(usn, s);

                    System.out.println("Student registered successfully!");
                    break;

                case 2:
                    System.out.print("Enter USN to search: ");
                    String searchUSN = sc.nextLine();

                    if (studentMap.containsKey(searchUSN)) {
                        System.out.println("\nStudent Record Found:");
                        Student found = studentMap.get(searchUSN);
                        found.displayStudent();
                    } else {
                        System.out.println("Student record not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter USN to remove: ");
                    String removeUSN = sc.nextLine();

                    if (studentMap.containsKey(removeUSN)) {

                        // Get the Student object before deletion
                        Student removed = studentMap.remove(removeUSN);

                        // Remove the same object from ArrayList
                        studentList.remove(removed);

                        System.out.println("Student record removed successfully!");
                    } else {
                        System.out.println("Student record not found!");
                    }
                    break;

                case 4:
                    if (studentList.isEmpty()) {
                        System.out.println("No students registered!");
                    } else {
                        System.out.println("\n===== REGISTERED STUDENTS =====");

                        // Iterator to traverse ArrayList
                        Iterator<Student> itr = studentList.iterator();

                        while (itr.hasNext()) {
                            Student student = itr.next();
                            student.displayStudent();
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting Placement Registration System.");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}
