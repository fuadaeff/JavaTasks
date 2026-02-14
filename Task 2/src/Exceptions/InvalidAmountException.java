package Exceptions;

public class InvalidAmountException extends BankException{
    public InvalidAmountException(){
        super("Invalid amount.");
    }
}
