import java.nio.file.*;
import java.util.*;
import model.*;
import service.*;
import util.*;
public class MiniBank {
    public static void main(String[] args)throws Exception{
        AccountRepository repo=new AccountRepository();
        BankService bank=new BankService(repo);
        Path data=Paths.get("data/accounts.dat");
        for(Account a:StatePersister.load(data))repo.add(a);
        Scanner sc=new Scanner(System.in);
        System.out.println("MINIBANK | VVN Branch");
        boolean running=true;
        while(running){
            System.out.println("\\n1. Open savings account  2. Deposit  3. Withdraw  4. Transfer  5. List  6. Exit");
            System.out.print("Choice: ");
            String choice=sc.nextLine();
            try{
                switch(choice){
                    case "1" -> {
                        System.out.print("Account number: ");String no=sc.nextLine();
                        System.out.print("Owner name: ");String name=sc.nextLine();
                        System.out.print("Opening balance: ");long bal=Long.parseLong(sc.nextLine());
                        bank.openSavings(no,name,bal,500);
                        System.out.println("Account opened.");
                    }
                    case "2" -> {
                        System.out.print("Account number: ");String id=sc.nextLine();
                        System.out.print("Amount: ");long amount=Long.parseLong(sc.nextLine());
                        bank.deposit(id,amount);TransactionLog.append(Paths.get("data/logs/transactions.log"),"DEPOSIT "+id+" "+amount);
                        System.out.println("Deposit successful.");
                    }
                    case "3" -> {
                        System.out.print("Account number: ");String id=sc.nextLine();
                        System.out.print("Amount: ");long amount=Long.parseLong(sc.nextLine());
                        System.out.println(bank.withdraw(id,amount)?"Withdrawal successful.":"Withdrawal not allowed.");
                    }
                    case "4" -> {
                        System.out.print("From account: ");String from=sc.nextLine();
                        System.out.print("To account: ");String to=sc.nextLine();
                        System.out.print("Amount: ");long amount=Long.parseLong(sc.nextLine());
                        bank.transfer(from,to,amount);System.out.println("Transfer successful.");
                    }
                    case "5" -> {for(Account a:bank.list())System.out.println(a);}
                    case "6" -> running=false;
                    default -> System.out.println("Invalid choice.");
                }
            }catch(Exception e){System.out.println("Error: "+e.getMessage());}
        }
        Path folder=data.getParent();Files.createDirectories(folder);
        StatePersister.save(repo.all().toArray(new Account[0]),data);
        System.out.println("Data saved. Goodbye.");
    }
}
