package Practice;

import java.io.FileInputStream;
import java.math.BigDecimal;
import java.util.Properties;

public class RepoTest {
    public static void main(String[] args) throws Exception {
        Properties p = new Properties();
        try (FileInputStream in = new FileInputStream("db.properties")) {
            p.load(in);
        }
        PostgresAccountRepository repo = new PostgresAccountRepository(
                p.getProperty("url"), p.getProperty("user"), p.getProperty("password"));

        BankAccount a = repo.findByNumber("1001");
        System.out.println(a == null ? "null" : a.getOwner() + " " + a.getBalance());
        System.out.println(repo.findByNumber("9999"));

        repo.save(new SavingAccount("2001", "Meera", new BigDecimal("500"), new BigDecimal("0.04")));
        BankAccount m = repo.findByNumber("2001");
        System.out.println(m.getBalance());                          // 500.00

        m.deposit(new BigDecimal("100"));
        repo.save(m);                                                // same number: updates, no duplicate error
        System.out.println(repo.findByNumber("2001").getBalance());  // 600.00

        for (BankAccount b : repo.findAll()) {
            System.out.println(b.getNumber() + " " + b.getOwner() + " " + b.getBalance());
        }
    }

}