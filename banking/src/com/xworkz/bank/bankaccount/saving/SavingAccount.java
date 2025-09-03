package com.xworkz.bank.bankaccount.saving;

import com.xworkz.bank.bankaccount.bankaccount.BankAccount;

public class SavingAccount extends BankAccount {
    public SavingAccount () {

    }
    public SavingAccount(double minBalance){
        this.credit(minBalance);

    }
}
