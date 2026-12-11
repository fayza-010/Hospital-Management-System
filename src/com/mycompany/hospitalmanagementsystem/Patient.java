
package com.mycompany.hospitalmanagementsystem;

public class Patient extends Person {

    // Private variables
    private String disease;
    private String phone;
    private String bloodGroup;

    // Constructor
    public Patient(int id, String name, int age, String disease, String phone, String bloodGroup) {
        super(id, name, age);
        this.disease = disease;
        this.phone = phone;
        this.bloodGroup = bloodGroup;
    }

    // Getter methods
    public String getDisease() {
        return disease;
    }

    public String getPhone() {
        return phone;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    // Display patient information
    @Override
    public void displayInfo() {
        System.out.println("\n=================================");
        System.out.println("       PATIENT DETAILS");
        System.out.println("=================================");
        System.out.println("Patient ID : " + getId());
        System.out.println("Patient Name : " + getName());
        System.out.println("Age : " + getAge());
        System.out.println("Disease : " + disease);
        System.out.println("Phone : " + phone);
        System.out.println("Blood Group : " + bloodGroup);
        System.out.println("=================================");
    }
}
