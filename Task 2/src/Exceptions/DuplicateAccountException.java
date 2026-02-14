package Exceptions;

public class DuplicateAccountException extends BankException {
    public DuplicateAccountException() {
        super("Duplicated account.");
    }
}
