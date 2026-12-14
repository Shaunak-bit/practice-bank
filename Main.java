package Practice;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        testRules();
        testInterest();
        testBank();
        testTransfer();
        testTransaction();
    }

    public static void testRules() {
        System.out.println("--- Rules ---");
        BankAccount a = new SavingAccount(
                "1001",
                "Asha",
                new BigDecimal("1000"),
                new BigDecimal("0.05")
        );
        a.deposit(new BigDecimal("500"));
        System.out.println(a.getBalance());
        a.withdraw(new BigDecimal("200"));
        System.out.println(a.getBalance());
        try {
            a.deposit(new BigDecimal("-50"));
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            a.withdraw(new BigDecimal("-20"));
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            a.withdraw(new BigDecimal("999999"));
        } catch (InsufficientFundsException e) {          // changed
            System.out.println("Caught: " + e.getMessage());
        }
        System.out.println(a.monthlyInterest());
    }

    public static void testInterest() {
        System.out.println("--- Interest ---");
        List<BankAccount> list = new ArrayList<>();
        list.add(new SavingAccount(
                "1001",
                "Asha",
                new BigDecimal("1300"),
                new BigDecimal("0.05")
        ));
        list.add(new CurrentAccount(
                "1002",
                "Ravi",
                new BigDecimal("500"),
                new BigDecimal("1000")
        ));
        for (BankAccount b : list) {
            System.out.println(b.monthlyInterest() + " " + b.getOwner());
        }
    }

    public static void testBank() {
        System.out.println("--- Bank ---");
        Bank bank = new Bank();
        bank.openAccount(new SavingAccount("1001", "Asha", new BigDecimal("1300"), new BigDecimal("0.05")));
        bank.openAccount(new CurrentAccount("1002", "Ravi", new BigDecimal("500"), new BigDecimal("1000")));

        System.out.println(bank.findAccount("1002").getOwner());   // Ravi
        System.out.println(bank.getAllAccounts().size());          // 2
        bank.getAllAccounts().clear();
        System.out.println(bank.getAllAccounts().size());          // still 2

        try {                                                      // new test
            bank.openAccount(new SavingAccount("1001", "Asha", new BigDecimal("1300"), new BigDecimal("0.05")));
        } catch (DuplicateAccountException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {                                                      // new test
            bank.findAccount("9999");
        } catch (AccountNotFoundException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }

    public static void testTransfer() {
        System.out.println("--- Transfer ---");
        Bank bank = new Bank();
        bank.openAccount(new SavingAccount("1001", "Asha", new BigDecimal("1300"), new BigDecimal("0.05")));
        bank.openAccount(new CurrentAccount("1002", "Ravi", new BigDecimal("500"), new BigDecimal("1000")));

        bank.transfer("1001", "1002", new BigDecimal("300"));
        try {
            bank.transfer("1001", "1002", new BigDecimal("99999"));
        } catch (InsufficientFundsException e) {              // changed
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            bank.transfer("1001", "1001", new BigDecimal("10"));
        } catch (IllegalArgumentException e) {                // unchanged
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            bank.transfer("9999", "1002", new BigDecimal("10"));
        } catch (AccountNotFoundException e) {                // changed
            System.out.println("Caught: " + e.getMessage());
        }
        System.out.println(bank.findAccount("1001").getBalance());   // 1000
        System.out.println(bank.findAccount("1002").getBalance());   // 800
    }

    public static void testTransaction() {
        System.out.println("--- Transaction ---");
        BankAccount a = new SavingAccount("1001", "Asha", new BigDecimal("1000"), new BigDecimal("0.05"));
        a.deposit(new BigDecimal("500"));
        a.withdraw(new BigDecimal("200"));
        System.out.println(a.getHistory());              // 2 entries
        a.getHistory().clear();
        System.out.println(a.getHistory().size());       // still 2
        try {
            a.withdraw(new BigDecimal("99999"));
        } catch (InsufficientFundsException e) {         // changed
            System.out.println("Caught: " + e.getMessage());
        }
        System.out.println(a.getHistory().size());       // still 2: rejected call leaves no record
    }
}