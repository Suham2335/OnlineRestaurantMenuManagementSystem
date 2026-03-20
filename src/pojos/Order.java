package pojos;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private int orderId;
    private LocalDateTime orderTime;
    private String orderStatus;
    private List<OrderItem> orderItems;
    private double totalAmount;

    // Default
    public Order() {
        this.orderId = 0;
        this.orderTime = LocalDateTime.now();
        this.orderStatus = "Pending";
        this.orderItems = new ArrayList<>();
        this.totalAmount = 0.0;
    }

    // Parameterized
    public Order(int orderId) {
        this.orderId = orderId;
        this.orderTime = LocalDateTime.now();
        this.orderStatus = "Pending";
        this.orderItems = new ArrayList<>();
    }

    // Copy
    public Order(Order o) {
        this.orderId = o.orderId;
        this.orderTime = o.orderTime;
        this.orderStatus = o.orderStatus;
        this.orderItems = new ArrayList<>(o.orderItems);
        this.totalAmount = o.totalAmount;
    }

    public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public LocalDateTime getOrderTime() {
		return orderTime;
	}

	public void setOrderTime(LocalDateTime orderTime) {
		this.orderTime = orderTime;
	}

	public String getOrderStatus() {
		return orderStatus;
	}

	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}

	public void addItem(OrderItem item) {
        orderItems.add(item);
        calculateTotal();
    }

    public void calculateTotal() {
        totalAmount = 0;
        for (OrderItem item : orderItems) {
            totalAmount += item.getSubTotal();
        }
    }
    public double getTotalAmount() {
    	return totalAmount;
    }

    public void setStatus(String orderStatus) { 
    	this.orderStatus = orderStatus;
    	}

    @Override
    public String toString() {
        return "Order [ID=" + orderId + ", Status=" + orderStatus + ", Total=" + totalAmount + "]";
    }
}
