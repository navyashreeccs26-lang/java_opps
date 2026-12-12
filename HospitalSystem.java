import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/*
 * Program 12: Hospital Patient Record System (generics + BufferedReader).
 * T1 = Patient ID type, T2 = Doctor Assigned type.
 */

// Generic class
class PatientRecord<T1, T2> {
    T1 patientID;
    T2 doctorAssigned;

    // Store patient details
    void addRecord(T1 patientID, T2 doctorAssigned) {
        this.patientID = patientID;
        this.doctorAssigned = doctorAssigned;
    }

    // Display patient details
    void displayRecord() {
        System.out.println("Patient ID      : " + patientID);
        System.out.println("Doctor Assigned : " + doctorAssigned);
        System.out.println("---------------------------------");
    }
}

public class HospitalSystem {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // First patient record: alphanumeric Patient ID
        PatientRecord<String, String> patient1 = new PatientRecord<String, String>();

        System.out.println("Enter details of Patient 1");

        System.out.print("Enter Alphanumeric Patient ID: ");
        String id1 = br.readLine();

        System.out.print("Enter Doctor Name: ");
        String doctor1 = br.readLine();

        patient1.addRecord(id1, doctor1);

        // Second patient record: numeric Patient ID entered as a String
        PatientRecord<String, String> patient2 = new PatientRecord<String, String>();

        System.out.println("\nEnter details of Patient 2");

        System.out.print("Enter Numeric Patient ID: ");
        String id2 = br.readLine();

        System.out.print("Enter Doctor Name: ");
        String doctor2 = br.readLine();

        patient2.addRecord(id2, doctor2);

        // Display all patient records
        System.out.println("\n===== HOSPITAL PATIENT RECORDS =====");

        System.out.println("\nPatient Record 1:");
        patient1.displayRecord();

        System.out.println("Patient Record 2:");
        patient2.displayRecord();
    }
}
