package com.xworkz.bank.bankaccount;

import com.xworkz.bank.bankaccount.bankaccount.BankAccount;
import com.xworkz.bank.bankaccount.currentaccount.CurrentAccount;
import com.xworkz.bank.bankaccount.saving.SavingAccount;

public class BankRunner {

    public static void main(String[] args) {

        BankAccount shravuAccount = new BankAccount();
        shravuAccount.credit(20000.00);

        shravuAccount.getBalance();

        BankAccount friendAccount = new BankAccount();
        shravuAccount.transfer(friendAccount,1000.00);

        SavingAccount savingAccount = new SavingAccount();
        shravuAccount.transfer(savingAccount,700.00);

        BankAccount shravuSavingAccount = new SavingAccount();
        shravuSavingAccount.credit(7000.00);
        shravuSavingAccount.debit(999);

        CurrentAccount brotherAccount = new CurrentAccount(2000);
        shravuAccount.transfer(brotherAccount,8000.00);

        CurrentAccount momAccount = new CurrentAccount(2000);
        savingAccount.credit(355);

        CurrentAccount pappaaccount = new CurrentAccount(1000);
        savingAccount.debit(699999);


        BankAccount bankAccount = new CurrentAccount(1000);
        bankAccount.transfer(shravuAccount,3000);

        BankAccount shravuCurrentAccount = new CurrentAccount(1000);
        bankAccount.transfer(shravuCurrentAccount,277000);

        BankAccount brotherCurrentAccount = new CurrentAccount(1000);
        bankAccount.transfer(brotherCurrentAccount,50000);



        BankAccount pappaAccount = new BankAccount();
        momAccount.transfer(pappaAccount,8000);

        BankAccount shravuBankAccount = new BankAccount();
        friendAccount.debit(2000);




        
        System.out.println("The available balance in shravuAccount:"+shravuAccount.getBalance());
        System.out.println("The available balance in friendAccount:"+friendAccount.getBalance());
        System.out.println("The available balance in savingAccount:"+savingAccount.getBalance());
        System.out.println("The available balance in brotherAccount:"+brotherAccount.getBalance());
        System.out.println("The available balance in momAccount:"+momAccount.getBalance());
        System.out.println("The available balance in pappaAccount:"+pappaAccount.getBalance());
        System.out.println("The available balance in CurrentAccount:"+ brotherCurrentAccount.getBalance());

    }
}
