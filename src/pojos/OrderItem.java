package pojos;

public class OrderItem {
    private MenuItem orderItem;
    private int quantity;
    private double subTotal;

    // Default
    public OrderItem() {
        this.orderItem = null;
        this.quantity = 0;
        this.subTotal = 0.0;
    }

    // Parameterized
    public OrderItem(MenuItem orderItem, int quantity) {
        this.orderItem = orderItem;
        this.quantity = quantity;
        calculateSubTotal();
    }

    // Copy
    public OrderItem(OrderItem oi) {
        this.orderItem = new MenuItem(oi.orderItem);
        this.quantity = oi.quantity;
        this.subTotal = oi.subTotal;
    }

    
    public MenuItem getOrderItem() {
		return orderItem;
	}

	public void setOrderItem(MenuItem orderItem) {
		this.orderItem = orderItem;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public void calculateSubTotal() {
        if (orderItem != null)
            this.subTotal = orderItem.getPrice() * quantity;
    }

    public double getSubTotal() { 
    	return subTotal; 
    	}

    @Override
    public String toString() {
        return "OrderItem [Item=" + orderItem.getName() + ", Qty=" + quantity + ", SubTotal=" + subTotal + "]";
    }
}
