import java.util.Scanner;

/*
 * Program 11: Online Examination Result System (enumerations and autoboxing).
 * Marks >= 40 -> PASS, Marks < 40 -> FAIL, Marks = -1 -> ABSENT.
 */

// Enumeration to represent result status
enum Result { PASS, FAIL, ABSENT }

class Student {
    String usn;
    String name;
    Integer marks;        // wrapper class
    Result resultStatus;  // enum variable

    Student(String usn, String name, Integer marks) {
        this.usn = usn;
        this.name = name;
        this.marks = marks;   // autoboxing (int -> Integer) happens at the call site
        calculateResult();
    }

    void calculateResult() {
        int obtainedMarks = marks;   // unboxing: Integer -> int

        if (obtainedMarks == -1) {
            resultStatus = Result.ABSENT;
        } else if (obtainedMarks >= 40) {
            resultStatus = Result.PASS;
        } else {
            resultStatus = Result.FAIL;
        }
    }

    void displayResult() {
        System.out.println("\n----- Examination Result -----");
        System.out.println("USN           : " + usn);
        System.out.println("Name          : " + name);
        System.out.println("Marks         : " + marks);
        System.out.println("Result Status : " + resultStatus);
    }
}

public class OnlineExamination {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        String usn = sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks (-1 if Absent): ");
        int inputMarks = sc.nextInt();

        if (inputMarks < -1 || inputMarks > 100) {
            System.out.println("Invalid marks! Enter marks between 0 and 100, or -1 for absent.");
        } else {
            Integer marks = inputMarks;   // autoboxing: int -> Integer

            Student s = new Student(usn, name, marks);
            s.displayResult();
        }

        sc.close();
    }
}
