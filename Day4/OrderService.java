package day4;

public class OrderService {
    private final NotificationService notificationService;

    public OrderService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void placeOrder(String customer) {
        // Logic to place the order
        System.out.println("Order placed for " + customer);

        // Send notification
        notificationService.send(customer, "Your order has been placed successfully!");
    }
}
