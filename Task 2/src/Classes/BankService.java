package Classes;

import Enums.AccountType;
import Enums.SortField;
import Enums.TransactionsType;
import Exceptions.*;
import Interfaces.Repository;

import java.util.*;
import java.util.stream.Collectors;

public class BankService {
    private Repository<Account> accountRepository;
    private Repository<Transaction> transactionRepository;
    private Set<String> owners = new HashSet<>();
    public BankService(Repository<Account> accountRepository,Repository<Transaction> transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }
    public Account createAccount(String owner, AccountType type) throws DuplicateAccountException {
        for(Account a : accountRepository.findAll()) {
            if(a.getOwnerName().equals(owner) && a.getAccountType().equals(type)){
                throw new DuplicateAccountException();
            }
        }
        Account acc = new Account(owner,type);
        accountRepository.save(acc);
        owners.add(owner);
        return acc;
    }
    public void deposit(UUID id,double amount) throws BankException {
        if(amount <= 0) {
            throw new InvalidAmountException();
        }
        Account acc = accountRepository.findById(id).orElseThrow(AccountNotFoundException::new);
        acc.deposit(amount);
        transactionRepository.save(new Transaction(id, TransactionsType.DEPOSIT,amount));
    }
    public void withdraw(UUID id,double amount) throws BankException {
        if(amount <= 0){
            throw new InvalidAmountException();
        }
        Account acc = accountRepository.findById(id).orElseThrow(AccountNotFoundException::new);
        acc.withdraw(amount);
        transactionRepository.save(new Transaction(id,TransactionsType.WITHDRAW,amount));
    }
    public void transfer(UUID from,UUID to,double amount) throws BankException {
        if(amount <= 0) {
            throw new InvalidAmountException();
        }
        Account from_ = accountRepository.findById(from).orElseThrow(AccountNotFoundException::new);
        Account to_ = accountRepository.findById(to).orElseThrow(AccountNotFoundException::new);

        if(from_.getBalance() < amount) {
            throw new InsufficientFundsException();
        }

        from_.withdraw(amount);
        to_.deposit(amount);

        transactionRepository.save(new Transaction(from,TransactionsType.TRANSFER,amount));
    }
    public List<Account> getSorted(SortField field) {
        List<Account> list = accountRepository.findAll();
        Comparator<Account> compare = switch (field) {
            case BALANCE -> Comparator.comparing(Account::getBalance);
            case OWNER -> Comparator.comparing(Account::getOwnerName);
            case TYPE -> Comparator.comparing(Account::getAccountType);
        };
        list.sort(compare);
        return list;
    }
    public List<Account> filter(double min) {
        return accountRepository.findAll().stream().filter(account -> account.getBalance()>min).collect(Collectors.toList());
    }
    public Set<String> uniqueOwners() {
        return new TreeSet<>(owners);
    }
}
