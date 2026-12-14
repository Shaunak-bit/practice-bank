package Practice;
import java.util.List;

public interface AccountRepository {
    void save(BankAccount account);
    BankAccount findByNumber(String number);
    List<BankAccount> findAll();
}
