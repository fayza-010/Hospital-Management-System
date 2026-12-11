
package com.mycompany.hospitalmanagementsystem;

public class Doctor extends Person {

    // Private variables
    private String department;
    private String specialization;
    private double salary;

    // Constructor
    public Doctor(int id, String name, int age, String department, double salary, String specialization) {
        super(id, name, age);
        this.department = department;
        this.salary = salary;
        this.specialization = specialization;
    }

    // Getter methods
    public String getDepartment() {
        return department;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getSalary() {
        return salary;
    }

    // Display doctor information
    @Override
    public void displayInfo() {
        System.out.println("\n=================================");
        System.out.println("       DOCTOR DETAILS");
        System.out.println("=================================");
        System.out.println("Doctor ID : " + getId());
        System.out.println("Doctor Name : " + getName());
        System.out.println("Age : " + getAge());
        System.out.println("Department : " + department);
        System.out.println("Specialization : " + specialization);
        System.out.println("Salary : " + salary);
        System.out.println("=================================");
    }
}
