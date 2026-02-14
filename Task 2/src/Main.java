import Classes.Account;
import Classes.BankService;
import Classes.InMemoryRepository;
import Classes.Transaction;
import Enums.AccountType;
import Enums.SortField;
import Exceptions.BankException;
import Exceptions.DuplicateAccountException;
import Interfaces.Repository;

import java.util.UUID;

public class Main {
    public static void main(String[] args) {

        Repository<Account> accountRepository = new InMemoryRepository<>();
        Repository<Transaction> transactionRepository = new InMemoryRepository<>();
        BankService service = new BankService(accountRepository,transactionRepository);
        Account account_1 = null;
        try {
            account_1 = service.createAccount("Fuad", AccountType.SAVINGS);
        } catch (DuplicateAccountException e) {
            throw new RuntimeException(e);
        }
        Account account_2 = null;
        try {
            account_2 = service.createAccount("ekber", AccountType.CHECKING);
        } catch (DuplicateAccountException e) {
            throw new RuntimeException(e);
        }
        try {
            Account account_3 = service.createAccount("Mirze",AccountType.BUSINESS);
        } catch (DuplicateAccountException e) {
            throw new RuntimeException(e);
        }
        try {
            service.deposit(account_1.getId(),1500);
        } catch (BankException e) {
            throw new RuntimeException(e);
        }
        try {
            service.deposit(account_2.getId(),500);
        } catch (BankException e) {
            throw new RuntimeException(e);
        }
        try {
            service.deposit(account_1.getId(),-100);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        try {
            service.withdraw(account_2.getId(),1000);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        try {
            service.transfer(account_1.getId(), UUID.randomUUID(),200);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Sorted by balance: ");
        service.getSorted(SortField.BALANCE).forEach(System.out::println);

        System.out.println("Balance > 900: ");
        service.filter(900).forEach(System.out::println);

        System.out.println("All Owners: ");
        service.uniqueOwners().forEach(System.out::println);


    }
}