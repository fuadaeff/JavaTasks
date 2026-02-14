package Exceptions;

public class TransferFailedException extends BankException {
    public TransferFailedException() {
        super("Transfer failed.");
    }
}
