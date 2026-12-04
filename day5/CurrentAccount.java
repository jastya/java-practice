package day5;

public class CurrentAccount extends Account {
    public CurrentAccount(double balance) {
        super(balance);
    }

    @Override
    public double monthlyFee() {
        return 10.0;
    }
}
