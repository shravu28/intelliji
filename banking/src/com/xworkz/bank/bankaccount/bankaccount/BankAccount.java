package com.xworkz.bank.bankaccount.bankaccount;

public class BankAccount {

public BankAccount(){
    super();

    System.out.println("The bankAccount is invoked");
}
    private double balance;

    public double getBalance() {
        return balance;
    }

   public void debit(double amount){
        balance = balance-amount;

    }

    public void  credit(double amount){
        balance = balance+amount;
    }

    public void transfer(BankAccount beneficiaryAccount,double amount){
        this.debit(amount);
        beneficiaryAccount.credit(amount);
    }


}
