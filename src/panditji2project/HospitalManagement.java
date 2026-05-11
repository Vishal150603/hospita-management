package panditji2project;

import panditjiProject.Appointment;
import panditjiProject.Patient;
import panditjiProject.Doctor;

import java.util.ArrayList;
import java.util.Scanner;

public class HospitalManagement {
    private static ArrayList<Patient> patients = new ArrayList<>();
    private static ArrayList<Doctor> doctors = new ArrayList<>();
    private static ArrayList<Appointment> appointments = new ArrayList<>();
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("Hospital Management system");
            System.out.println("1. Add Patient");
            System.out.println("2. Add Doctor");
            System.out.println("3. Schedule Appointment");
            System.out.println("4. View Patient");
            System.out.println("5. View Doctor");
            System.out.println("6. View Appointments");
            System.out.println("0. Exit");
            System.out.println("Enter your choice: ");
            choice = scanner.nextInt();
            switch (choice){
                case 1:
                    addPatient(scanner);
                    break;
                case 2:
                    addDoctor(scanner);
                    break;
                case 3:
                    scheduleAppointment(scanner);
                    break;
                case 4:
                    viewPatient();
                    break;
                case 5:
                    viewDoctor();
                    break;
                case 6:
                    viewAppointment();
                    break;
                case 0:
                    System.out.println("Exiting");
                    break;
                default:
                    System.out.println("Invalid choice. please try again..");
            }
        }while(choice != 0);
    }
    public static void addPatient(Scanner scanner){
        System.out.print("Enter Patient Name: ");
        String name = scanner.next();
        System.out.print("Enter Patient Age: ");
        int age  = scanner.nextInt();
        System.out.print("Enter Patient Gender: ");
        String gender = scanner.next();

        Patient patient = new Patient(name,gender,age);
        patients.add(patient);

        System.out.println("Patient added successfully!");
        System.out.println();
    }
    public static void addDoctor(Scanner scanner){
        System.out.print("Enter Doctor Name: ");
        String name = scanner.next();
        System.out.print("Enter Doctor Speciality: ");
        String speciality  = scanner.next();

        Doctor doctor = new Doctor(name,speciality);
        doctors.add(doctor);

        System.out.println("Doctor added successfully!");
        System.out.println();
    }


    public static void scheduleAppointment(Scanner scanner){
        System.out.print("Enter Patient ID: ");
        int patientId = scanner.nextInt();
        System.out.print("Enter Doctor ID: ");
        int doctorId  = scanner.nextInt();
        System.out.print("Enter Appointment Date (YYYY-MM-DD): ");
        String  date = scanner.next();

        Patient patient = findPatientById(patientId);
        Doctor doctor = findDoctorById(doctorId);

        if(patient !=null && doctor != null){
            Appointment appointment = new Appointment(patient,doctor,date);
            appointments.add(appointment);

            System.out.println("Appointment scheduled successfully!");
            System.out.println();
        }
        else{
            System.out.println("Invalid Patient Id or Doctor Id.");
            System.out.println();
        }

    }


    public static void viewPatient(){
        System.out.println("List of Patients: ");
        for(Patient patient : patients){
            System.out.println(patient);
        }
        System.out.println();
    }


    public static void viewDoctor(){
        System.out.println("List of Doctors: ");
        for(Doctor doctor : doctors){
            System.out.println(doctor);
        }
        System.out.println();
    }


    public static void viewAppointment(){
        System.out.println("List of Appointments: ");
        for(Appointment appointment : appointments){
            System.out.println(appointment);
        }
        System.out.println();
    }

    private static Patient findPatientById(int id){
        for(Patient patient : patients){
            if (patient.getId() == id)
                return patient;
        }
        return null;
    }
    private static Doctor findDoctorById(int id) {
        for (Doctor doctor : doctors) {
            if (doctor.getId() == id)
                return doctor;
        }
        return null;
    }
}
