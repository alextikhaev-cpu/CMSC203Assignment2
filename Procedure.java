import java.util.Scanner;

/**
 * Class: CMSC203
 * Instructor: Ahmed Tarek
 * Description: Represents a medical procedure performed on a patient.
 * Due: 11/11/2025
 * Platform/compiler: Eclipse IDE
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Alex Tikhaev
 */

public class Procedure {

    // Fields
    private String procedureName;
    private String procedureDate;
    private String practitionerName;
    private double charge;

    // No-arg constructor
    public Procedure() {
        this.procedureName = "";
        this.procedureDate = "";
        this.practitionerName = "";
        this.charge = 0.0;
    }

    // Constructor with name and date
    public Procedure(String procedureName, String procedureDate) {
        this.procedureName = procedureName;
        this.procedureDate = procedureDate;
        this.practitionerName = "";
        this.charge = 0.0;
    }

    // Constructor with all fields
    public Procedure(String procedureName, String procedureDate,
                     String practitionerName, double charge) {
        this.procedureName = procedureName;
        this.procedureDate = procedureDate;
        this.practitionerName = practitionerName;
        this.charge = charge;
    }

    // Accessors (getters)
    public String getProcedureName() { return procedureName; }
    public String getProcedureDate() { return procedureDate; }
    public String getPractitionerName() { return practitionerName; }
    public double getCharge() { return charge; }

    // Mutators (setters)
    public void setProcedureName(String procedureName) { this.procedureName = procedureName; }
    public void setProcedureDate(String procedureDate) { this.procedureDate = procedureDate; }
    public void setPractitionerName(String practitionerName) { this.practitionerName = practitionerName; }
    public void setCharge(double charge) { this.charge = charge; }

    // toString method
    @Override
    public String toString() {
        return "\nProcedure Information:\n" +
               "Procedure Name: " + procedureName + "\n" +
               "Date: " + procedureDate + "\n" +
               "Practitioner: " + practitionerName + "\n" +
               String.format("Charge: $%.2f", charge);
    }

    // Main method (interactive)
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the procedure name: ");
        String name = input.nextLine();

        System.out.print("Enter the date of the procedure (MM/DD/YYYY): ");
        String date = input.nextLine();

        System.out.print("Enter the name of the practitioner: ");
        String practitioner = input.nextLine();

        System.out.print("Enter the charge for the procedure: ");
        double charge = input.nextDouble();

        // Create a Procedure object using user input
        Procedure procedure = new Procedure(name, date, practitioner, charge);

        // Display the information
        System.out.println(procedure.toString());

        input.close();
    }
}
