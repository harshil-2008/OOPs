class Customer {
    private String name;
    private String email;
    private String mobile;
    private final String customerId;

    private static long customerCounter = 100;

    private static String generateCustomerId() {
        customerCounter++;
        return "CUST" + customerCounter;
    }

    public Customer(String name, String email, String mobile) {
        this.name = name;
        this.email = email;
        this.mobile = mobile;
        this.customerId = generateCustomerId();
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getMobile() { return mobile; }
    public String getCustomerId() { return customerId; }
}

class Account {
    private final String accountNumber;
    private String ownerName;
    private long balance;
    private boolean active;

    private static long accountCounter = 0;

    private static String generateAccountNumber() {
        accountCounter++;
        return String.format("AC%04d", accountCounter);
    }

    public Account(String ownerName, long balance) {
        this.accountNumber = generateAccountNumber();
        this.ownerName = ownerName;
        this.balance = Math.max(0, balance);
        this.active = true;
    }

    public Account(String ownerName) {
        this(ownerName, 0);
    }

    public void deposit(long amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited " + amount + " to " + accountNumber);
        }
    }

    public boolean withdraw(long amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn " + amount + " from " + accountNumber);
            return true;
        } else {
            System.out.println("Withdrawal of " + amount + " failed on " + accountNumber + " (Insufficient balance)");
            return false;
        }
    }

    public String getAccountNumber() { return accountNumber; }
    public String getOwnerName() { return ownerName; }
    public long getBalance() { return balance; }
    public boolean isActive() { return active; }
}

public class MiniBank {
    public static void main(String[] args) {
        Customer c1 = new Customer("Riya Patel", "riya@charusat.edu.in", "9876543210");
        Customer c2 = new Customer("Harshil Prajapati", "harshil@depstar.ac.in", "9123456780");

        System.out.println("Customer 1: ID=" + c1.getCustomerId() + ", Name=" + c1.getName());
        System.out.println("Customer 2: ID=" + c2.getCustomerId() + ", Name=" + c2.getName());

        Account[] accounts = new Account[3];
        accounts[0] = new Account(c1.getName(), 5000);
        accounts[1] = new Account(c2.getName(), 10000);
        accounts[2] = new Account("Aarav Shah");

        System.out.println("\n--- Testing Account Transactions ---");
        accounts[0].deposit(2000);
        accounts[0].withdraw(3000);
        accounts[0].withdraw(10000); // fails

        System.out.println("\n--- Final Balances ---");
        for (Account acc : accounts) {
            System.out.println("Account: " + acc.getAccountNumber() + " | Owner: " + acc.getOwnerName() + " | Balance: " + acc.getBalance());
        }
    }
}
