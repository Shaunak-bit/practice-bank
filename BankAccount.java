package Practice;

import java.math.BigDecimal;
import java.util.ArrayList;


public  abstract class BankAccount  {

    private final ArrayList<Transaction> list = new ArrayList<>();
    private final String Account;
    private final String owner;
    private BigDecimal balance;

    public BankAccount(String Account,String owner,BigDecimal balance){
        if(balance.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("Balance must be >0");
        }

        this.Account = Account;
        this.owner = owner;
        this.balance = balance;
    }
    public String getNumber(){
        return Account;
    }
    public String getOwner(){
        return owner;
    }
    public BigDecimal getBalance(){
        return balance;
    }
    public ArrayList<Transaction> getHistory(){
        return new ArrayList<>(list);
    }

    public abstract BigDecimal monthlyInterest();

    public void deposit(BigDecimal amount){
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        balance = balance.add((amount));
        list.add(new Transaction(TransactionType.DEPOSIT, amount));
    }
    public void withdraw(BigDecimal amount){
        if (amount.compareTo(BigDecimal.ZERO)<=0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }

        if (amount.compareTo(balance) > 0) {
            throw new InsufficientFundsException("Insufficient funds");
        }
        balance = balance.subtract(amount);
        list.add(new Transaction(TransactionType.WITHDRAW,amount));
    }
    public abstract String getType();
}
