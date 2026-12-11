
package com.mycompany.hospitalmanagementsystem;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<Doctor> doctors = new ArrayList<>();
        ArrayList<Patient> patients = new ArrayList<>();

        int choice = 0;

        // Login system
        String username;
        String password;

        System.out.println("======================================");
        System.out.println("      SMART HOSPITAL MANAGEMENT");
        System.out.println("======================================");

        while (true) {

            System.out.print("Enter Username : ");
            username = input.next();

            System.out.print("Enter Password : ");
            password = input.next();

            if (username.equals("TeamOSM") && password.equals("1234")) {
                System.out.println("\nLogin Successful.\n");
                break;
            } else {
                System.out.println("Wrong Username or Password!\n");
            }
        }

        do {

            System.out.println("\n========================================");
            System.out.println("      SMART HOSPITAL MANAGEMENT");
            System.out.println("========================================");
            System.out.println("1. Add Doctor");
            System.out.println("2. Add Patient");
            System.out.println("3. Book Appointment");
            System.out.println("4. Generate Bill");
            System.out.println("5. Display Doctors");
            System.out.println("6. Display Patients");
            System.out.println("7. Search Doctor");
            System.out.println("8. Search Patient");
            System.out.println("9. Total Doctors");
            System.out.println("10. Total Patients");
            System.out.println("11. Delete Doctor");
            System.out.println("12. Delete Patient");
            System.out.println("13. Exit");
            System.out.println("========================================");
            System.out.print("Enter Choice : ");

            try {
                choice = input.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid Choice!");
                input.nextLine();
                choice = 0;
                continue;
            }

            switch (choice) {

                // Add Doctor
                case 1:
                    try {
                        System.out.print("Doctor ID : ");
                        int id = input.nextInt();
                        input.nextLine();

                        System.out.print("Doctor Name : ");
                        String name = input.nextLine();

                        System.out.print("Age : ");
                        int age = input.nextInt();
                        input.nextLine();

                        System.out.print("Department : ");
                        String department = input.nextLine();

                        System.out.print("Specialization : ");
                        String specialization = input.nextLine();

                        System.out.print("Salary : ");
                        double salary = input.nextDouble();

                        Doctor d = new Doctor(id, name, age, department, salary, specialization);
                        doctors.add(d);

                        System.out.println("\nDoctor Added Successfully.");

                    } catch (Exception e) {
                        System.out.println("Invalid Input!");
                        input.nextLine();
                    } finally {
                        System.out.println("Operation Completed.");
                    }
                    break;

                // Add Patient
                case 2:
                    try {
                        System.out.print("Patient ID : ");
                        int id = input.nextInt();
                        input.nextLine();

                        System.out.print("Patient Name : ");
                        String name = input.nextLine();

                        System.out.print("Age : ");
                        int age = input.nextInt();
                        input.nextLine();

                        System.out.print("Disease : ");
                        String disease = input.nextLine();

                        System.out.print("Phone : ");
                        String phone = input.nextLine();

                        System.out.print("Blood Group : ");
                        String bloodGroup = input.nextLine();

                        Patient p = new Patient(id, name, age, disease, phone, bloodGroup);
                        patients.add(p);

                        System.out.println("\nPatient Added Successfully.");

                    } catch (Exception e) {
                        System.out.println("Invalid Input!");
                        input.nextLine();
                    } finally {
                        System.out.println("Operation Completed.");
                    }
                    break;

                // Book Appointment
                case 3:
                    try {
                        System.out.print("Appointment ID : ");
                        int appointmentId = input.nextInt();
                        input.nextLine();

                        System.out.print("Doctor Name : ");
                        String doctorName = input.nextLine();

                        System.out.print("Patient Name : ");
                        String patientName = input.nextLine();

                        System.out.print("Appointment Date : ");
                        String date = input.nextLine();

                        System.out.print("Appointment Time : ");
                        String time = input.nextLine();

                        Appointment a = new Appointment(
                                appointmentId, doctorName, patientName, date, time);

                        System.out.println("\nAppointment Booked Successfully.");
                        a.displayAppointment();

                    } catch (Exception e) {
                        System.out.println("Invalid Input!");
                        input.nextLine();
                    } finally {
                        System.out.println("Appointment Operation Completed.");
                    }
                    break;

                // Generate Bill
                case 4:
                    try {
                        System.out.print("Doctor Fee : ");
                        double doctorFee = input.nextDouble();

                        System.out.print("Medicine Cost : ");
                        double medicine = input.nextDouble();

                        System.out.print("Test Cost : ");
                        double test = input.nextDouble();

                        Billing b = new Billing(doctorFee, medicine, test);

                        System.out.println();
                        b.displayBill();

                    } catch (Exception e) {
                        System.out.println("Invalid Input!");
                        input.nextLine();
                    } finally {
                        System.out.println("Billing Operation Completed.");
                    }
                    break;

                // Display Doctors
                case 5:
                    if (doctors.isEmpty()) {
                        System.out.println("\nNo Doctor Found.");
                    } else {
                        System.out.println("\n========= DOCTOR LIST =========");

                        for (Doctor d : doctors) {
                            d.displayInfo();
                        }
                    }
                    break;

                // Display Patients
                case 6:
                    if (patients.isEmpty()) {
                        System.out.println("\nNo Patient Found.");
                    } else {
                        System.out.println("\n========= PATIENT LIST =========");

                        for (Patient p : patients) {
                            p.displayInfo();
                        }
                    }
                    break;

                // Search Doctor
                case 7:
                    try {
                        System.out.print("Enter Doctor ID : ");
                        int searchId = input.nextInt();

                        boolean found = false;

                        for (Doctor d : doctors) {
                            if (d.getId() == searchId) {
                                d.displayInfo();
                                found = true;
                                break;
                            }
                        }

                        if (!found) {
                            System.out.println("Doctor Not Found.");
                        }

                    } catch (Exception e) {
                        System.out.println("Invalid Input!");
                        input.nextLine();
                    } finally {
                        System.out.println("Search Completed.");
                    }
                    break;

                // Search Patient
                case 8:
                    try {
                        System.out.print("Enter Patient ID : ");
                        int searchId = input.nextInt();

                        boolean found = false;

                        for (Patient p : patients) {
                            if (p.getId() == searchId) {
                                p.displayInfo();
                                found = true;
                                break;
                            }
                        }

                        if (!found) {
                            System.out.println("Patient Not Found.");
                        }

                    } catch (Exception e) {
                        System.out.println("Invalid Input!");
                        input.nextLine();
                    } finally {
                        System.out.println("Search Completed.");
                    }
                    break;

                // Total Doctors
                case 9:
                    System.out.println("\nTotal Doctors : " + doctors.size());
                    break;

                // Total Patients
                case 10:
                    System.out.println("\nTotal Patients : " + patients.size());
                    break;

                // Delete Doctor
                case 11:
                    try {
                        System.out.print("Enter Doctor ID to Delete : ");
                        int deleteId = input.nextInt();

                        boolean deleted = false;

                        for (int i = 0; i < doctors.size(); i++) {
                            if (doctors.get(i).getId() == deleteId) {
                                doctors.remove(i);
                                deleted = true;
                                break;
                            }
                        }

                        if (deleted) {
                            System.out.println("Doctor Deleted Successfully.");
                        } else {
                            System.out.println("Doctor Not Found.");
                        }

                    } catch (Exception e) {
                        System.out.println("Invalid Input!");
                        input.nextLine();
                    }
                    break;

                // Delete Patient
                case 12:
                    try {
                        System.out.print("Enter Patient ID to Delete : ");
                        int deleteId = input.nextInt();

                        boolean deleted = false;

                        for (int i = 0; i < patients.size(); i++) {
                            if (patients.get(i).getId() == deleteId) {
                                patients.remove(i);
                                deleted = true;
                                break;
                            }
                        }

                        if (deleted) {
                            System.out.println("Patient Deleted Successfully.");
                        } else {
                            System.out.println("Patient Not Found.");
                        }

                    } catch (Exception e) {
                        System.out.println("Invalid Input!");
                        input.nextLine();
                    }
                    break;

                // Exit
                case 13:
                    System.out.println("\n=================================");
                    System.out.println("   Thank You for Using Our System");
                    System.out.println("          Visit Again!");
                    System.out.println("=================================");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 13);

        input.close();
    }
}
