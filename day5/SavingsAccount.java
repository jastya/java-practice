package day5;

public class SavingsAccount extends Account {
    public SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    public double monthlyFee() {
        return 0.0;
    }

    // @Override
    // public double getBalance() {
    // return balance;
    // }
}
