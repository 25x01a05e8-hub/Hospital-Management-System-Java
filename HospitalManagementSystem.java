
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Iterator;

public class HospitalManagementSystem {

    static class Patient {
        String id, name, age, gender, contact, illness;

        Patient(String id, String name, String age,
                String gender, String contact, String illness) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.gender = gender;
            this.contact = contact;
            this.illness = illness;
        }

        public String toString() {
            return "Patient ID: " + id
                    + " | Name: " + name
                    + " | Age: " + age
                    + " | Gender: " + gender
                    + " | Contact: " + contact
                    + " | Problem: " + illness;
        }
    }

    static class Doctor {
        String id, name, specialization;

        Doctor(String id, String name, String specialization) {
            this.id = id;
            this.name = name;
            this.specialization = specialization;
        }

        public String toString() {
            return "Doctor ID: " + id
                    + " | Name: " + name
                    + " | Specialization: " + specialization;
        }
    }

    static class Appointment {
        String id, patientId, doctorId, date, time;

        Appointment(String id, String patientId, String doctorId,
                    String date, String time) {
            this.id = id;
            this.patientId = patientId;
            this.doctorId = doctorId;
            this.date = date;
            this.time = time;
        }

        public String toString() {
            return "Appointment ID: " + id
                    + " | Patient: " + patientId
                    + " | Doctor: " + doctorId
                    + " | Date: " + date
                    + " | Time: " + time;
        }
    }

    static ArrayList<Patient> patients = new ArrayList<>();
    static ArrayList<Doctor> doctors = new ArrayList<>();
    static ArrayList<Appointment> appointments = new ArrayList<>();

    static HashMap<String, Patient> patientMap = new HashMap<>();
    static HashMap<String, Doctor> doctorMap = new HashMap<>();

    static HashSet<String> patientIds = new HashSet<>();
    static HashSet<String> doctorIds = new HashSet<>();
    static HashSet<String> appointmentIds = new HashSet<>();

    static Scanner sc = new Scanner(System.in);

    // Register Patient
    static void registerPatient() {
        System.out.println("\n--- PATIENT REGISTRATION ---");

        System.out.print("Enter patient ID: ");
        String id = sc.nextLine().trim();

        if (id.isEmpty() || patientIds.contains(id)) {
            System.out.println("Invalid or already registered patient ID.");
            return;
        }

        System.out.print("Enter patient name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter age: ");
        String age = sc.nextLine().trim();

        System.out.print("Enter gender: ");
        String gender = sc.nextLine().trim();

        System.out.print("Enter contact number: ");
        String contact = sc.nextLine().trim();

        System.out.print("Enter health concern: ");
        String illness = sc.nextLine().trim();

        if (name.isEmpty() || age.isEmpty() || contact.isEmpty()) {
            System.out.println("Name, age and contact are required.");
            return;
        }

        Patient p = new Patient(id, name, age, gender, contact, illness);

        patients.add(p);
        patientMap.put(id, p);
        patientIds.add(id);

        System.out.println("Patient registered successfully.");
    }

    // Add Doctor
    static void addDoctor() {
        System.out.println("\n--- DOCTOR REGISTRATION ---");

        System.out.print("Enter doctor ID: ");
        String id = sc.nextLine().trim();

        if (id.isEmpty() || doctorIds.contains(id)) {
            System.out.println("Invalid or already registered doctor ID.");
            return;
        }

        System.out.print("Enter doctor name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter specialization: ");
        String specialization = sc.nextLine().trim();

        if (name.isEmpty() || specialization.isEmpty()) {
            System.out.println("Doctor name and specialization are required.");
            return;
        }

        Doctor d = new Doctor(id, name, specialization);

        doctors.add(d);
        doctorMap.put(id, d);
        doctorIds.add(id);

        System.out.println("Doctor added successfully.");
    }

    // Display Patients
    static void displayPatients() {
        System.out.println("\n--- PATIENT RECORDS ---");

        if (patients.isEmpty()) {
            System.out.println("No patient records found.");
            return;
        }

        Iterator<Patient> it = patients.iterator();

        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }

    // Display Doctors
    static void displayDoctors() {
        System.out.println("\n--- DOCTOR DETAILS ---");

        if (doctors.isEmpty()) {
            System.out.println("No doctor records found.");
            return;
        }

        for (Doctor d : doctors) {
            System.out.println(d);
        }
    }

    // Search Patient
    static void searchPatient() {
        System.out.print("Enter patient ID to search: ");
        String id = sc.nextLine().trim();

        Patient p = patientMap.get(id);

        if (p == null) {
            System.out.println("Patient not found.");
        } else {
            System.out.println(p);
        }
    }

    // Book Appointment
    static void bookAppointment() {
        System.out.println("\n--- BOOK APPOINTMENT ---");

        System.out.print("Enter appointment ID: ");
        String aid = sc.nextLine().trim();

        if (aid.isEmpty() || appointmentIds.contains(aid)) {
            System.out.println("Invalid or duplicate appointment ID.");
            return;
        }

        System.out.print("Enter patient ID: ");
        String pid = sc.nextLine().trim();

        System.out.print("Enter doctor ID: ");
        String did = sc.nextLine().trim();

        if (!patientMap.containsKey(pid)) {
            System.out.println("Patient ID does not exist.");
            return;
        }

        if (!doctorMap.containsKey(did)) {
            System.out.println("Doctor ID does not exist.");
            return;
        }

        System.out.print("Enter appointment date (DD-MM-YYYY): ");
        String date = sc.nextLine().trim();

        System.out.print("Enter appointment time: ");
        String time = sc.nextLine().trim();

        if (date.isEmpty() || time.isEmpty()) {
            System.out.println("Date and time are required.");
            return;
        }

        Appointment a = new Appointment(aid, pid, did, date, time);

        appointments.add(a);
        appointmentIds.add(aid);

        System.out.println("Appointment booked successfully.");
    }

    // Display Appointments
    static void displayAppointments() {
        System.out.println("\n--- APPOINTMENT LIST ---");

        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }

        for (Appointment a : appointments) {
            System.out.println(a);
        }
    }

    // Main Menu
    static void mainMenu() {
        System.out.println("\n====================================");
        System.out.println("       HOSPITAL MANAGEMENT SYSTEM");
        System.out.println("   USING JAVA COLLECTION FRAMEWORK");
        System.out.println("====================================");

        System.out.println("1. Register Patient");
        System.out.println("2. Add Doctor");
        System.out.println("3. Display Patients");
        System.out.println("4. Display Doctors");
        System.out.println("5. Search Patient");
        System.out.println("6. Book Appointment");
        System.out.println("7. Display Appointments");
        System.out.println("8. Exit");

        System.out.print("Enter your choice: ");
    }

    // Main Method
    public static void main(String[] args) {

        int choice = 0;

        do {
            mainMenu();

            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                choice = 0;
            }

            switch (choice) {

                case 1:
                    registerPatient();
                    break;

                case 2:
                    addDoctor();
                    break;

                case 3:
                    displayPatients();
                    break;

                case 4:
                    displayDoctors();
                    break;

                case 5:
                    searchPatient();
                    break;

                case 6:
                    bookAppointment();
                    break;

                case 7:
                    displayAppointments();
                    break;

                case 8:
                    System.out.println("Thank you for using Hospital Management System.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 8);

        sc.close();
    }
}
