package Classes;

import Enums.TransactionsType;
import Interfaces.Identifiable;

import java.time.LocalDate;
import java.util.UUID;

public class Transaction implements Identifiable {
    private UUID id;
    private UUID accountId;
    private TransactionsType type;
    private double amount;
    private LocalDate date;

    Transaction(UUID accountId,TransactionsType type,double amount) {
        this.id = UUID.randomUUID();
        this.accountId = id;
        this.type = type;
        this.amount = amount;
        this.date = LocalDate.now();
    }

    public UUID getId() {
        return id;
    }
    public UUID getAccountId() {
        return  accountId;
    }

    public TransactionsType getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }
}
