record Customer(int id, String name, String AccType) {}

class BankCustomerDemo
{
    public static void main(String[] args)
    {
        Customer C1 = new Customer(101, "Harshil", "Savings");
        Customer C2 = new Customer(102, "Mahek", "Current");

        System.out.println(C1);
        System.out.println("Name: " + C2.name());
        System.out.println("Account type: " + C2.AccType());
    }
}