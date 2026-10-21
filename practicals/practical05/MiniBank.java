abstract class Account {
    private final String accountNumber;
    private String ownerName;
    protected long balance;

    public Account(String accountNumber, String ownerName, long balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getOwnerName() { return ownerName; }
    public long getBalance() { return balance; }

    public abstract double interestRate();
    public abstract boolean canWithdraw(long amount);

    public void deposit(long amount) {
        if (amount > 0) balance += amount;
    }

    public boolean withdraw(long amount) {
        if (canWithdraw(amount)) {
            balance -= amount;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return accountNumber + " | " + ownerName + " | Bal: " + balance;
    }
}

class SavingsAccount extends Account {
    private long minBalance;

    public SavingsAccount(String accNo, String owner, long balance, long minBalance) {
        super(accNo, owner, balance);
        this.minBalance = minBalance;
    }

    @Override
    public double interestRate() { return 4.0; }

    @Override
    public boolean canWithdraw(long amount) {
        return (balance - amount) >= minBalance;
    }
}

class CurrentAccount extends Account {
    private long overdraftLimit;

    public CurrentAccount(String accNo, String owner, long balance, long overdraftLimit) {
        super(accNo, owner, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public double interestRate() { return 0.0; }

    @Override
    public boolean canWithdraw(long amount) {
        return (balance - amount) >= -overdraftLimit;
    }

    public long getOverdraftLimit() { return overdraftLimit; }
}

class FixedDepositAccount extends Account {
    public FixedDepositAccount(String accNo, String owner, long balance) {
        super(accNo, owner, balance);
    }

    @Override
    public double interestRate() { return 7.0; }

    @Override
    public boolean canWithdraw(long amount) {
        return false; // locked
    }
}

public class MiniBank {
    public static void main(String[] args) {
        Account[] accounts = {
            new SavingsAccount("AC0001", "Riya Patel", 15000, 2000),
            new CurrentAccount("AC0002", "Tech Innovations", 25000, 50000),
            new FixedDepositAccount("AC0003", "Harshil Prajapati", 100000)
        };

        System.out.println("Polymorphic Interest Rates & Withdrawal Rules:");
        for (Account acc : accounts) {
            System.out.println("\nAccount: " + acc);
            System.out.println("Interest Rate: " + acc.interestRate() + "%");

            // Pattern matching with instanceof
            if (acc instanceof CurrentAccount ca) {
                System.out.println(">> Special Handling: Current Account with Overdraft Limit of Rs. " + ca.getOverdraftLimit());
            }

            boolean canTake50000 = acc.canWithdraw(50000);
            System.out.println("Can withdraw 50000? " + canTake50000);
        }
    }
}
