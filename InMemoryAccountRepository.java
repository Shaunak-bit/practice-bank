package Practice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryAccountRepository implements AccountRepository {
    private final Map<String, BankAccount> map = new HashMap<>();

    @Override
    public void save(BankAccount account) {
        map.put(account.getNumber(), account);
    }

    @Override
    public BankAccount findByNumber(String number) {
        return map.get(number);
    }

    @Override
    public List<BankAccount> findAll() {
        return new ArrayList<>(map.values());
    }
}