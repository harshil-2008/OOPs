package model;
public class SavingsAccount extends Account {
    private long minBalance;
    public SavingsAccount(String no,String owner,long opening,long min){super(no,owner,opening);minBalance=min;}
    protected boolean canWithdraw(long amount){return getBalance()-amount>=minBalance;}
    public double interestRate(){return 4.0;}
}
