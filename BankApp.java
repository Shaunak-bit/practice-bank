package Practice;
import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.*;

public class BankApp {

    static void openSavings(Scanner sc, Bank bank) {


        System.out.print("Account number: ");
        String number = sc.nextLine();

        System.out.print("Owner: ");
        String owner = sc.nextLine();

        System.out.print("Starting balance: ");
        BigDecimal balance = new BigDecimal(sc.nextLine());

        System.out.print("Interest rate (e.g. 0.05): ");
        BigDecimal rate = new BigDecimal(sc.nextLine());

        bank.openAccount(new SavingAccount(number, owner, balance, rate));
        System.out.println("Account opened.");
    }
    static void openCurrent(Scanner sc, Bank bank) {
        System.out.print("Account number: ");
        String number = sc.nextLine();

        System.out.print("Owner: ");
        String owner = sc.nextLine();

        System.out.print("Starting balance: ");
        BigDecimal balance = new BigDecimal(sc.nextLine());

        System.out.print("Overdraft limit: ");
        BigDecimal limit = new BigDecimal(sc.nextLine());

        bank.openAccount(new CurrentAccount(number, owner, balance, limit));
        System.out.println("Account opened.");
    }
    static void deposit(Scanner sc, Bank bank){

        System.out.println("Enter your bank no.");
        String number = sc.nextLine();
        System.out.println("Enter the money u want to deposit");
        BigDecimal amount = new BigDecimal(sc.nextLine());


        bank.deposit(number, amount);
        System.out.println("deposited");
    }

    static void withdraw(Scanner sc , Bank bank){
        System.out.println("What is the ur bank no?");
        String no = sc.nextLine();
        System.out.println("How much money want to withdraw?");
        BigDecimal amount = new BigDecimal(sc.nextLine());


        bank.withdraw(no, amount);;
        System.out.println("withdrawing successful");

    }
    static void transfer(Scanner sc , Bank bank){
        System.out.println("Enter your bank no");
        String from = sc.nextLine();
        System.out.println("Enter the bank account u want to transfer");
        String to = sc.nextLine();
        System.out.println("Plz enter the amount u want to tranfer");

        BigDecimal amount = new BigDecimal(sc.nextLine());
        bank.transfer(from,to,amount);
        System.out.println("Amount transferred");
    }
    static void showBalance(Scanner sc,Bank bank){
        System.out.println("Enter your bank no");
        String no = sc.nextLine();

        System.out.println(bank.findAccount(no).getBalance());
    }
    static void showStatement(Scanner sc, Bank bank){
        System.out.println("Enter your bank no");
        String no = sc.nextLine();

        System.out.println(bank.findAccount(no).getHistory());
    }

    public static void main(String[] args) {
        Properties props = new Properties();
        try (FileInputStream in = new FileInputStream("db.properties")) {
            props.load(in);
        } catch (IOException e) {
            System.out.println("Cannot read db.properties: " + e.getMessage());
            return;
        }
        Bank bank = new Bank(new PostgresAccountRepository(
                props.getProperty("url"),
                props.getProperty("user"),
                props.getProperty("password")));

        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            String choice = sc.nextLine();

            try {
                switch (choice) {
                    case "1":
                        openSavings(sc, bank);
                        break;
                    case "2":
                        openCurrent(sc,bank);
                        break;
                    case "3":
                        deposit(sc,bank);
                        break;
                    case "4":
                        withdraw(sc,bank);
                        break;
                    case "5":
                        transfer(sc,bank);
                        break;
                    case "6":
                        showBalance(sc,bank);
                        break;
                    case "7":
                        showStatement(sc, bank);
                        break;
                    case "8":
                        running = false;
                        System.out.println("Goodbye.");
                        break;
                    default:
                        System.out.println("Invalid choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number");
            } catch (DuplicateAccountException e) {
                System.out.println(e.getMessage());
            } catch (AccountNotFoundException e) {
                System.out.println(e.getMessage());
            } catch (InsufficientFundsException e) {
                System.out.println(e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    static void printMenu() {
        System.out.println("1. Open savings account");
        System.out.println("2. Open current account");
        System.out.println("3. Deposit");
        System.out.println("4. Withdraw");
        System.out.println("5. Transfer");
        System.out.println("6. Show balance");
        System.out.println("7. Show statement");
        System.out.println("8. Exit");
        System.out.print("Choose: ");
    }
}
