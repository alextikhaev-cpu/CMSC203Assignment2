import java.util.Scanner;

/**
 * Class: CMSC203
 * Instructor: Ahmed Tarek
 * Description: Driver application that creates a patient and three procedures, then displays information and total charges.
 * Due: 11/11/2025
 * Platform/compiler: Eclipse IDE
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Alex Tikhaev
 */

public class PatientDriverApp {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to Patient Procedure Entry\n");

        // === Get patient info ===
        System.out.print("Enter first name: ");
        String firstName = input.nextLine();

        System.out.print("Enter middle name: ");
        String middleName = input.nextLine();

        System.out.print("Enter last name: ");
        String lastName = input.nextLine();

        System.out.print("Enter street address: ");
        String address = input.nextLine();

        System.out.print("Enter city: ");
        String city = input.nextLine();

        System.out.print("Enter state: ");
        String state = input.nextLine();

        System.out.print("Enter ZIP code: ");
        String zip = input.nextLine();

        System.out.print("Enter phone number (e.g. 301-123-4567): ");
        String phone = input.nextLine();

        System.out.print("Enter emergency contact name: ");
        String emergencyName = input.nextLine();

        System.out.print("Enter emergency contact phone: ");
        String emergencyPhone = input.nextLine();

        // Create Patient object
        Patient patient = new Patient(firstName, middleName, lastName,
                address, city, state, zip, phone, emergencyName, emergencyPhone);

        // Display patient info
        System.out.println("\n==============================");
        displayPatient(patient);
        System.out.println("==============================\n");

        // === Create Procedures ===
        // Procedure 1: uses no-arg constructor
        Procedure procedure1 = new Procedure();
        procedure1.setProcedureName("Physical Exam");
        procedure1.setProcedureDate("11/01/2025");
        procedure1.setPractitionerName("Dr. Irvine");
        procedure1.setCharge(325.00);

        // Procedure 2: uses constructor with name and date
        Procedure procedure2 = new Procedure("X-Ray", "11/05/2025");
        procedure2.setPractitionerName("Dr. Jamison");
        procedure2.setCharge(550.00);

        // Procedure 3: uses full constructor
        Procedure procedure3 = new Procedure("Blood Test", "11/10/2025", "Dr. Smith", 1400.00);

        // Display procedures
        System.out.println("Procedure Details:\n");
        displayProcedure(procedure1);
        displayProcedure(procedure2);
        displayProcedure(procedure3);

        // Calculate and display total charges
        double totalCharges = calculateTotalCharges(procedure1, procedure2, procedure3);
        System.out.printf("\nTotal Charges: $%,.2f\n", totalCharges);

        System.out.println("\nThank you for using the Patient Procedure Entry Program!");

        // Close scanner and exit cleanly
        input.close();
        System.exit(0);
    }

    // === Methods ===

    /** Displays patient info */
    public static void displayPatient(Patient p) {
        System.out.println(p.toString());
    }

    /** Displays procedure info */
    public static void displayProcedure(Procedure proc) {
        System.out.println(proc.toString() + "\n");
    }

    /** Calculates total charges */
    public static double calculateTotalCharges(Procedure p1, Procedure p2, Procedure p3) {
        return p1.getCharge() + p2.getCharge() + p3.getCharge();
    }
}
