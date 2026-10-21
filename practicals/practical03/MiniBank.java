import java.util.Objects;

class Customer implements Cloneable {
    private String name;
    private String email;
    private String mobile;
    private final String customerId;
    private Address address;

    public static class Address {
        private String line;
        private String city;
        private String pincode;

        public Address(String line, String city, String pincode) {
            this.line = line;
            this.city = city;
            this.pincode = pincode;
        }

        public String getLine() { return line; }
        public String getCity() { return city; }
        public String getPincode() { return pincode; }

        @Override
        public String toString() {
            return line + ", " + city + " - " + pincode;
        }
    }

    public Customer(String id, String name, String email, String mobile, Address address) {
        this.customerId = id;
        this.name = name;
        this.email = email;
        this.mobile = mobile;
        this.address = address;
    }

    public Address getAddress() { return address; }
    public String getName() { return name; }
    public String getCustomerId() { return customerId; }

    @Override
    public Customer clone() {
        try {
            Customer copy = (Customer) super.clone();
            if (this.address != null) {
                copy.address = new Address(this.address.line, this.address.city, this.address.pincode);
            }
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    @Override
    public String toString() {
        return "Customer[" + customerId + " | " + name + " | Address: " + address + "]";
    }
}

class Account {
    private final String accountNumber;
    private String ownerName;
    private long balance;
    private boolean active;

    public Account(String accountNumber, String ownerName, long balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
        this.active = true;
    }

    @Override
    public String toString() {
        return accountNumber + " | " + ownerName + " | " + balance + (active ? " | ACTIVE" : " | INACTIVE");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Account account = (Account) o;
        return Objects.equals(accountNumber, account.accountNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(accountNumber);
    }

    public String getAccountNumber() { return accountNumber; }
}

public class MiniBank {
    public static void main(String[] args) {
        Account a1 = new Account("AC0001", "Riya", 4000);
        Account a2 = new Account("AC0001", "Riya Patel", 7000);
        Account a3 = new Account("AC0002", "Harshil", 9500);

        System.out.println("Printing accounts using toString():");
        System.out.println("a1 -> " + a1);
        System.out.println("a2 -> " + a2);
        System.out.println("a3 -> " + a3);

        System.out.println("\nEquality check by accountNumber:");
        System.out.println("a1.equals(a2) [same acc number AC0001]: " + a1.equals(a2));
        System.out.println("a1.equals(a3) [different acc number]: " + a1.equals(a3));

        Customer.Address addr = new Customer.Address("DEPSTAR Campus", "Changa", "388421");
        Customer cust1 = new Customer("CUST101", "Harshil Prajapati", "harshil@depstar.ac.in", "9876543210", addr);
        Customer custClone = cust1.clone();

        System.out.println("\nCustomer & Nested Address:");
        System.out.println("Original: " + cust1);
        System.out.println("Cloned:   " + custClone);

        Object testObj = a1;
        System.out.println("\ninstanceof check:");
        System.out.println("testObj instanceof Account: " + (testObj instanceof Account));
        System.out.println("testObj instanceof Customer: " + (testObj instanceof Customer));
    }
}
