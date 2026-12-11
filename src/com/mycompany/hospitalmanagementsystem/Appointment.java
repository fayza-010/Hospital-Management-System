
package com.mycompany.hospitalmanagementsystem;

public class Appointment {

    // Private variables
    private int appointmentId;
    private String doctorName;
    private String patientName;
    private String date;
    private String time;

    // Constructor
    public Appointment(int appointmentId, String doctorName, String patientName, String date, String time) {
        this.appointmentId = appointmentId;
        this.doctorName = doctorName;
        this.patientName = patientName;
        this.date = date;
        this.time = time;
    }

    // Getter methods
    public int getAppointmentId() {
        return appointmentId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    // Display appointment information
    public void displayAppointment() {
        System.out.println("\n====================================");
        System.out.println("       APPOINTMENT DETAILS");
        System.out.println("====================================");
        System.out.println("Appointment ID : " + appointmentId);
        System.out.println("Doctor Name : " + doctorName);
        System.out.println("Patient Name : " + patientName);
        System.out.println("Date : " + date);
        System.out.println("Time : " + time);
        System.out.println("====================================");
    }
}
