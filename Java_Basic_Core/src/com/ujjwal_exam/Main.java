package com.ujjwal_exam;

public class Main
{
    public static void main(String [] args)
    {
    	Account account = new Account();
        Drawer d1 = new Drawer(account);
       
        Depositor c1 = new Depositor(account);
        d1.start();
        c1.start();
    }
}
class Account
{
    private int balance = 0; 
    public synchronized void withdraw (int amount)
    {
        while(this.balance<amount)
        {
             
            try
            {
                System.out.println("Insufficient balance for withdrawal: "+this.balance+". Waiting...");
                wait();
            }
            catch(InterruptedException e)
            {
                e.printStackTrace();
            }
        
            this.balance = this.balance - amount;
            System.out.println("Withdrawn: "+amount+" | Updated Balance: "+this.balance);
        }
    }
    public synchronized void deposit(int amount)
    {
        this.balance =  this.balance + amount;
        System.out.println("Deposited: "+amount+" | Updated Balance: "+this.balance);

        notify();
    }
    

}
class Drawer  extends Thread
{
    private Account account; 
    public Drawer(Account account)
    {
        this.account = account;
    }
    @Override
    public void run()
    {
        int withdrawals[]={100,200};
        for(int withdraw : withdrawals)
        {
           account.withdraw(withdraw);
        }
        
    }
}
class Depositor extends Thread
{
    private Account account;
    public Depositor(Account account)
    {
        this.account = account;
    }
    @Override
    public void run()
    {
        int deposits[]={300};
        for(int withdraw : deposits)
        {
          account.deposit(withdraw);

        }
        
    }
}
