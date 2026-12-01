package service;
import java.util.*;
import model.Account;
public class AccountRepository {
    private final Map<String,Account> accounts=new HashMap<>();
    public void add(Account a){accounts.put(a.getAccountNumber(),a);}
    public Account get(String id){return accounts.get(id);}
    public ArrayList<Account> all(){return new ArrayList<>(accounts.values());}
    public ArrayList<Account> sortedByBalance(){
        ArrayList<Account> list=all();
        list.sort(Comparator.comparingLong(Account::getBalance).reversed());return list;
    }
}
