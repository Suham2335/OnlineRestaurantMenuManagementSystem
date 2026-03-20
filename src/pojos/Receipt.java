package pojos;

import java.time.LocalDateTime;

public class Receipt {
    private int receiptId;
    private LocalDateTime issuedAt;
    private double totalAmount;

    // Default
    public Receipt() {
        this.receiptId = 0;
        this.issuedAt = LocalDateTime.now();
        this.totalAmount = 0.0;
    }

    // Parameterized
    public Receipt(int receiptId, double totalAmount) {
        this.receiptId = receiptId;
        this.totalAmount = totalAmount;
        this.issuedAt = LocalDateTime.now();
    }

    // Copy
    public Receipt(Receipt r) {
        this.receiptId = r.receiptId;
        this.issuedAt = r.issuedAt;
        this.totalAmount = r.totalAmount;
    }

    public int getReceiptId() {
		return receiptId;
	}

	public void setReceiptId(int receiptId) {
		this.receiptId = receiptId;
	}

	public LocalDateTime getIssuedAt() {
		return issuedAt;
	}

	public void setIssuedAt(LocalDateTime issuedAt) {
		this.issuedAt = issuedAt;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public void displayReceipt() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Receipt [ID=" + receiptId + ", Time=" + issuedAt + ", Total=" + totalAmount + "]";
    }
}
