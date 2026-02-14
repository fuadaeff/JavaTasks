package Exceptions;

public class InsufficientFundsException extends BankException{
    public InsufficientFundsException(){
        super("Your account doesn't have enough balance.");
    }
}
