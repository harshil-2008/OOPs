package model;
public class FixedDepositAccount extends Account {
    public FixedDepositAccount(String no,String owner,long opening){super(no,owner,opening);}
    protected boolean canWithdraw(long amount){return false;}
    public double interestRate(){return 7.0;}
}
