package day6;

public class Day6 {
    public static void main(String[] args) {
        try {
            int val = 1 / 0;
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: " + e.getMessage());
        } finally {
            System.out.println("This block will always execute");
        }

        try {
            int[] arr = new int[] { 1, 2 };
            int val = arr[2];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index out of bounds: " + e.getMessage());
        } finally {
            System.out.println("This block will always execute");
        }

        try {
            int[] arr = new int[] { 1, 2 };
            int val = arr[2];
            int divide = arr[1] / 0;

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index out of bounds: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: " + e.getMessage());
        } finally {
            System.out.println("This block will always execute");
        }

        try {
            int[] arr = new int[] { 1, 2 };
            int divide = arr[1] / 0;

        } catch (ArrayIndexOutOfBoundsException | ArithmeticException e) {
            System.out.println("There is an exception: " + e.getMessage());
        } finally {
            System.out.println("This block will always execute");
        }

        try {
            int[] arr = new int[] { 1, 2 };
            int divide = arr[1] / 1;
            System.out.println("No exception occurred, result: " + divide);

        } catch (ArrayIndexOutOfBoundsException | ArithmeticException e) {
            System.out.println("There is an exception: " + e.getMessage());
        } finally {
            System.out.println("This block will always execute");
        }

        Account account = new Account(1000);

        try {
            account.deposit(-500);
        } catch (InvalidAmountException | InsufficientBalanceException e) {
            System.out.println("There is an exception: " + e.getMessage());
        } finally {
            System.out.println("This block will always execute");
            System.out.println("Balance: " + account.getBalance());
        }

        try {
            account.withdraw(-2000);
        } catch (InvalidAmountException | InsufficientBalanceException e) {
            System.out.println("There is an exception: " + e.getMessage());
        } finally {
            System.out.println("This block will always execute");
            System.out.println("Balance: " + account.getBalance());
        }

        try {
            account.withdraw(2000);
        } catch (InvalidAmountException | InsufficientBalanceException e) {
            System.out.println("There is an exception: " + e.getMessage());
        } finally {
            System.out.println("This block will always execute");
            System.out.println("Balance: " + account.getBalance());
        }

        // System.out.println(getReminder(10, 10)); // Compiler forces to catch the

        try {
            System.out.println(getRemainder(10, 0));
        } catch (Exception e) {
            System.out.println("There is an exception: " + e.getMessage());
        } finally {
            System.out.println("This block will always execute");
        }

        PersonDto person1 = new PersonDto("John", 30);
        PersonDto person2 = new PersonDto("John", 30);

        System.out.println(person1.equals(person2)); // true
        System.out.println(person1 == person2); // false

        try {
            System.out.println(getRemainder(10, 0));
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            System.out.println("This block will always execute");
        }
        System.out.println(getRemainder2(10, 0));
    }

    static int getRemainder(int a, int b) throws Exception {
        if (b == 0) {
            throw new Exception("Divisor cannot be zero..");
        }
        return a % b;
    }

    static int getRemainder2(int a, int b) throws IllegalArgumentException {
        if (b == 0) {
            throw new IllegalArgumentException("Divisor cannot be zero..");
        }
        return a % b;
    }
}
