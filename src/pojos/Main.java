package pojos;

public class Main {
    public static void main(String[] args) {

        // Create menu items
        MenuItem item1 = new MenuItem(1, "Burger", "Chicken Burger", 250.0, true);
        MenuItem item2 = new MenuItem(2, "Pizza", "Cheese Pizza", 500.0, true);

        // Create category
        Category fastFood = new Category(1, "Fast Food");
        fastFood.addItem(item1);
        fastFood.addItem(item2);

        // Create order
        Order order = new Order(101);

        // Add order items
        OrderItem oi1 = new OrderItem(item1, 2);
        OrderItem oi2 = new OrderItem(item2, 1);

        order.addItem(oi1);
        order.addItem(oi2);

     
        System.out.println(order);
        System.out.println(item1);

        // Generate receipt
        Receipt receipt = new Receipt(1, order.getTotalAmount());
        receipt.displayReceipt();
    }
}
