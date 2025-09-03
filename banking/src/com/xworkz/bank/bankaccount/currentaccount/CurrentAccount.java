package com.xworkz.bank.bankaccount.currentaccount;

import com.xworkz.bank.bankaccount.bankaccount.BankAccount;

public class CurrentAccount extends BankAccount {


    public CurrentAccount(double minBalance){
        this.credit(minBalance);
    }

}



