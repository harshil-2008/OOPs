package model;
import java.io.Serializable;
import java.util.Objects;
import model.annotation.Id;
public abstract class Account implements Serializable, Comparable<Account> {
    private static final long serialVersionUID=1L;
    @Id private final String accountNumber;
    private String ownerName;
    private long balance;
    public Account(String no,String owner,long opening){accountNumber=no;ownerName=owner;balance=opening;}
    public String getAccountNumber(){return accountNumber;} public String getOwnerName(){return ownerName;}
    public synchronized long getBalance(){return balance;}
    public synchronized void deposit(long amount){if(amount<=0)throw new IllegalArgumentException("Amount must be positive");balance+=amount;}
    public synchronized boolean withdraw(long amount){if(amount<=0)throw new IllegalArgumentException("Amount must be positive");if(!canWithdraw(amount))return false;balance-=amount;return true;}
    protected abstract boolean canWithdraw(long amount);
    public abstract double interestRate();
    public double yearlyInterest(){return getBalance()*interestRate()/100.0;}
    public int compareTo(Account a){return accountNumber.compareTo(a.accountNumber);}
    public boolean equals(Object o){return o instanceof Account && accountNumber.equals(((Account)o).accountNumber);}
    public int hashCode(){return Objects.hash(accountNumber);}
    public String toString(){return accountNumber+" | "+ownerName+" | "+balance;}
}
