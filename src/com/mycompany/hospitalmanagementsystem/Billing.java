
package com.mycompany.hospitalmanagementsystem;

public class Billing {

    // Private variables
    private double doctorFee;
    private double medicineCost;
    private double testCost;

    // Constructor
    public Billing(double doctorFee, double medicineCost, double testCost) {
        this.doctorFee = doctorFee;
        this.medicineCost = medicineCost;
        this.testCost = testCost;
    }

    // Getter methods
    public double getDoctorFee() {
        return doctorFee;
    }

    public double getMedicineCost() {
        return medicineCost;
    }

    public double getTestCost() {
        return testCost;
    }

    // Calculate total bill
    public double totalBill() {
        return doctorFee + medicineCost + testCost;
    }

    // Display bill information
    public void displayBill() {
        System.out.println("\n====================================");
        System.out.println("          HOSPITAL BILL");
        System.out.println("====================================");
        System.out.println("Doctor Fee : " + doctorFee);
        System.out.println("Medicine Cost : " + medicineCost);
        System.out.println("Test Cost : " + testCost);
        System.out.println("------------------------------------");
        System.out.println("Total Bill : " + totalBill());
        System.out.println("====================================");
    }
}
