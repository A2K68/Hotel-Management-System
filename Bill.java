

import java.time.LocalDate;

public class Bill {
    private int billId;
    private int customerId;
    private double totalAmount;
    private LocalDate generatedOn;

    public Bill(int billId, int customerId, double totalAmount, LocalDate generatedOn) {
        this.billId = billId;
        this.customerId = customerId;
        this.totalAmount = totalAmount;
        this.generatedOn = generatedOn;
    }

    public int getBillId() { return billId; }
    public int getCustomerId() { return customerId; }
    public double getTotalAmount() { return totalAmount; }
    public LocalDate getGeneratedOn() { return generatedOn; }
}