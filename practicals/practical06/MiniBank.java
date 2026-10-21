import java.util.Scanner;

interface Transactable {
    void deposit(long amount);
    boolean withdraw(long amount);
}

interface InterestBearing {
    double interestRate();
    long getBalance();

    default double yearlyInterest() {
        return (getBalance() * interestRate()) / 100.0;
    }
}

@FunctionalInterface
interface WithdrawRule {
    boolean allow(Account account, long amount);
}

interface Premium {}

abstract class Account implements Transactable, InterestBearing {
    protected String accountNumber;
    protected String ownerName;
    protected long balance;

    public Account(String accNo, String owner, long balance) {
        this.accountNumber = accNo;
        this.ownerName = owner;
        this.balance = balance;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getOwnerName() { return ownerName; }
    @Override public long getBalance() { return balance; }

    @Override
    public void deposit(long amount) {
        if (amount > 0) balance += amount;
    }

    @Override
    public boolean withdraw(long amount) {
        if (amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
}

class SavingsAccount extends Account implements Premium {
    public SavingsAccount(String accNo, String owner, long balance) {
        super(accNo, owner, balance);
    }
    @Override public double interestRate() { return 4.0; }
}

public class MiniBank {
    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount("AC1001", "Harshil Prajapati", 50000);

        System.out.println("Account: " + sa.getAccountNumber() + " | Owner: " + sa.getOwnerName());
        System.out.println("Balance: Rs. " + sa.getBalance());
        System.out.println("Yearly Interest (default method): Rs. " + sa.yearlyInterest());

        // Marker interface check
        if (sa instanceof Premium) {
            System.out.println("Status: PREMIUM ACCOUNT");
        }

        // Functional interface used via Anonymous Class
        WithdrawRule dailyLimitRule = new WithdrawRule() {
            @Override
            public boolean allow(Account account, long amount) {
                return amount <= 20000;
            }
        };

        // Functional interface used via Lambda Expression
        WithdrawRule positiveBalanceRule = (account, amount) -> (account.getBalance() - amount) >= 1000;

        long attemptAmount = 25000;
        System.out.println("\nAttempting withdrawal of Rs. " + attemptAmount);
        System.out.println("DailyLimitRule (Anonymous Class) allow? " + dailyLimitRule.allow(sa, attemptAmount));
        System.out.println("PositiveBalanceRule (Lambda) allow?     " + positiveBalanceRule.allow(sa, attemptAmount));
    }
}
