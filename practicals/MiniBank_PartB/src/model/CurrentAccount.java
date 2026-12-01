package model;
public class CurrentAccount extends Account {
    private long overdraftLimit;
    public CurrentAccount(String no,String owner,long opening,long limit){super(no,owner,opening);overdraftLimit=limit;}
    protected boolean canWithdraw(long amount){return getBalance()-amount>=-overdraftLimit;}
    public double interestRate(){return 0.0;}
}
