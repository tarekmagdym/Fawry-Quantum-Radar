package model;

import java.util.ArrayList;

public class Fine {

    private String plateNumber;
    private ArrayList<Violation> violations;
    private int totalAmount;

    public Fine(String plateNumber, ArrayList<Violation> violations) {
        this.plateNumber = plateNumber;
        this.violations = violations;
        this.totalAmount = calculateTotal();
    }

    private int calculateTotal() {
        int total = 0;

        for (Violation violation : violations) {
            total += violation.getFee();
        }

        return total;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public ArrayList<Violation> getViolations() {
        return violations;
    }

    public void setViolations(ArrayList<Violation> violations) {
        this.violations = violations;
        this.totalAmount = calculateTotal();
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    @Override
    public String toString() {
        return "Fine{" +
                "plateNumber='" + plateNumber + '\'' +
                ", totalAmount=" + totalAmount +
                '}';
    }
}