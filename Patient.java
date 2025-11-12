/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: (Simulating a program where the user acts as a patient.)
 * Due: 11/11/2025
 * Platform/compiler: Eclipse IDE
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Alex Tikhaev
*/

import java.util.Scanner;

/**
 * Class: CMSC203
 * Instructor: Ahmed Tarek
 * Description: Simulating a program where the user acts as a patient.
 * Due: 11/11/2025
 * Platform/compiler: Eclipse IDE
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Alex Tikhaev
 */

public class Patient {

    // Fields
    private String firstName;
    private String middleName;
    private String lastName;
    private String address;
    private String city;
    private String state;
    private String zip;
    private String phone;
    private String emergencyName;
    private String emergencyPhone;

    // No-arg constructor
    public Patient() {
        this.firstName = "";
        this.middleName = "";
        this.lastName = "";
        this.address = "";
        this.city = "";
        this.state = "";
        this.zip = "";
        this.phone = "";
        this.emergencyName = "";
        this.emergencyPhone = "";
    }

    // Constructor with first, middle, and last name
    public Patient(String firstName, String middleName, String lastName) {
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
    }

    // Constructor with all fields
    public Patient(String firstName, String middleName, String lastName,
                   String address, String city, String state, String zip,
                   String phone, String emergencyName, String emergencyPhone) {
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.phone = phone;
        this.emergencyName = emergencyName;
        this.emergencyPhone = emergencyPhone;
    }

    // Accessors
    public String getFirstName() { return firstName; }
    public String getMiddleName() { return middleName; }
    public String getLastName() { return lastName; }
    public String getAddress() { return address; }
    public String getCity() { return city; }
    public String getState() { return state; }
    public String getZip() { return zip; }
    public String getPhone() { return phone; }
    public String getEmergencyName() { return emergencyName; }
    public String getEmergencyPhone() { return emergencyPhone; }

    // Mutators
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setMiddleName(String middleName) { this.middleName = middleName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setAddress(String address) { this.address = address; }
    public void setCity(String city) { this.city = city; }
    public void setState(String state) { this.state = state; }
    public void setZip(String zip) { this.zip = zip; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setEmergencyName(String emergencyName) { this.emergencyName = emergencyName; }
    public void setEmergencyPhone(String emergencyPhone) { this.emergencyPhone = emergencyPhone; }

    // Build methods
    public String buildFullName() {
        return firstName + " " + middleName + " " + lastName;
    }

    public String buildAddress() {
        return address + ", " + city + ", " + state + " " + zip;
    }

    public String buildEmergencyContact() {
        return emergencyName + " (" + emergencyPhone + ")";
    }

    // toString
    @Override
    public String toString() {
        return "\nPatient Information:\n" +
               "Name: " + buildFullName() + "\n" +
               "Address: " + buildAddress() + "\n" +
               "Phone: " + phone + "\n" +
               "Emergency Contact: " + buildEmergencyContact();
    }

    // MAIN method (user input)
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt user for information
        System.out.print("Enter first name: ");
        String first = input.nextLine();

        System.out.print("Enter middle name: ");
        String middle = input.nextLine();

        System.out.print("Enter last name: ");
        String last = input.nextLine();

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

        // Create patient object with entered info
        Patient patient = new Patient(first, middle, last, address, city, state, zip, phone, emergencyName, emergencyPhone);

        // Display result
        System.out.println(patient.toString());

        input.close();
    }
}
