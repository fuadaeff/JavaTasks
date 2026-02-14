package Classes;

import java.util.UUID;
import Enums.AccountType;
import Interfaces.Identifiable;

public class Account implements Identifiable{
    private UUID id;
    private String  ownerName;
    private AccountType accountType;
    private double balance;

    Account(String ownerName,AccountType accountType){
        this.id = UUID.randomUUID();
        this.ownerName = ownerName;
        this.accountType = accountType;
        this.balance = 0;
    }

    public UUID getId() {
        return id;
    }
    public String getOwnerName() {
        return ownerName;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }
    public void withdraw(double amount) {
        balance -= amount;
    }
}
