package Practice;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Bank {
    private final AccountRepository repository;

    public Bank(AccountRepository repository) {
        this.repository = repository;
    }

    public void openAccount(BankAccount account) {
        if (repository.findByNumber(account.getNumber()) != null) {
            throw new DuplicateAccountException("This Account already exists");
        }
        repository.save(account);
    }

    public BankAccount findAccount(String number) {
        BankAccount b = repository.findByNumber(number);
        if (b == null) {
            throw new AccountNotFoundException("Account not found: " + number);
        }
        return b;
    }

    public void deposit(String number, BigDecimal amount) {
        BankAccount account = findAccount(number);
        account.deposit(amount);
        repository.save(account);
    }

    public void withdraw(String number, BigDecimal amount) {
        BankAccount account = findAccount(number);
        account.withdraw(amount);
        repository.save(account);
    }
    public List<BankAccount> getAllAccounts() {
        return repository.findAll();
    }
    public void transfer(String fromNo, String toNo, BigDecimal amount) {
        BankAccount source = findAccount(fromNo);
        BankAccount destination = findAccount(toNo);
        if (fromNo.equals(toNo)) {
            throw new IllegalArgumentException("Cannot transfer to the same account");
        }
        source.withdraw(amount);
        destination.deposit(amount);
    }
}
