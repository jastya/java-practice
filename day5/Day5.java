package day5;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Day5 {
    public static void main(String[] args) {
        Account savingAccount = new SavingsAccount(1000);
        Account currentAccount = new CurrentAccount(1000);

        List<Account> accounts = new ArrayList<>();
        accounts.add(currentAccount);
        accounts.add(savingAccount);

        for (Account account : accounts) {
            System.out.println(account.monthlyFee());
        }

        // Account newAccount = new Account(1000); // Error: Cannot instantiate the type

        Person p1 = new Person("Jon", 10);
        Person p2 = new Person("Jon", 10);

        System.out.println(p1 == p2); // false
        System.out.println(p1.equals(p2)); // true
        System.out.println(p1.hashCode() == p2.hashCode()); // true

        HashSet<Person> hashSet = new HashSet<>();
        hashSet.add(p1);
        hashSet.add(p2);

        System.out.println(hashSet.size());

        Order order1 = new Order(OrderStatus.PENDING);
        // Order order2 = new Order('HOLD'); // Error: Cannot convert from char to
        // OrderStatus

    }
}
