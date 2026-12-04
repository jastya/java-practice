package day5;

public class Order {
    private OrderStatus orderStatus;

    public Order(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void printOrderStatus(OrderStatus orderStatus) {
        switch (orderStatus) {
            case PENDING:
                System.out.println("Order is pending.");
                break;
            case SHIPPED:
                System.out.println("Order has been shipped.");
                break;
            case DELIVERED:
                System.out.println("Order has been delivered.");
                break;
            case CANCELLED:
                System.out.println("Order has been cancelled.");
                break;
            default:
                System.out.println("Unknown order status.");
        }
    }
}
