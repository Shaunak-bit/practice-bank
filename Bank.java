package Practice;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Bank {
    private HashMap<String, BankAccount> map = new HashMap<>();

    public void openAccount(BankAccount account) {
        if (map.containsKey(account.getNumber())) {
            throw new DuplicateAccountException("This Account already exists");
        } else {
            map.put(account.getNumber(), account);
        }
    }

    public BankAccount findAccount(String number) {
        BankAccount b = map.get(number);
        if (b == null) {
            throw new AccountNotFoundException("Account not found: " + number);
        }
        return b;
    }
    public List<BankAccount> getAllAccounts(){
        ArrayList<BankAccount> list = new ArrayList<>();

        for(BankAccount a: map.values()){
            list.add(a);
        }

        return list;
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
