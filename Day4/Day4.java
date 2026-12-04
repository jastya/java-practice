package Day4;

import java.util.List;

public class Day4 {
    public static void main(String[] args) {
        // Person p = new Student("Asha", "Computer Science");
        // System.out.println(p.describe());

        // Person p2 = new Person("John");
        // System.out.println(p2.describe());

        List<Shape> shapes = List.of(new Circle(5), new Triangle(3, 4), new Rectangle(2, 6));
        double totalArea = 0;
        for (Shape s : shapes) {
            totalArea += s.getArea();
        }
        System.out.println("Total Area: " + totalArea);

        // Shape s = new Shape(); // Error: Cannot instantiate the type Shape
        // Person p1 = new Person("Jon");
        // Person p2 = new Student("Alice", "Mathematics");
        // System.out.println(p1.toString());
        // System.out.println(p2.toString());

        // OrderService orderService1 = new OrderService(new
        // EmailNotificationService());
        // orderService1.placeOrder("Alice@test.com");

        // OrderService orderService2 = new OrderService(new SmsNotificationService());
        // orderService2.placeOrder("9988776655");

        // OrderService orderService3 = new OrderService(new PushNotificationService());
        // orderService3.placeOrder("user123");
    }
}
