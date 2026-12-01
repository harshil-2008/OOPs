package service;
import java.util.*;
import model.*;
public class BankService {
    private final AccountRepository repo;
    public BankService(AccountRepository repo){this.repo=repo;}
    public Account openSavings(String no,String owner,long opening,long min){
        Account a=new SavingsAccount(no,owner,opening,min);repo.add(a);return a;
    }
    public void deposit(String id,long amount){
        Account a=require(id);a.deposit(amount);
    }
    public boolean withdraw(String id,long amount){
        return require(id).withdraw(amount);
    }
    public void transfer(String from,String to,long amount){
        Account a=require(from),b=require(to);
        if(!a.withdraw(amount))throw new IllegalStateException("Insufficient funds or withdrawal not allowed");
        b.deposit(amount);
    }
    public Account require(String id){
        Account a=repo.get(id);if(a==null)throw new IllegalArgumentException("Account not found: "+id);return a;
    }
    public ArrayList<Account> list(){return repo.sortedByBalance();}
}
