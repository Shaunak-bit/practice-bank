package Practice;

import java.math.BigDecimal;
import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class PostgresAccountRepository implements AccountRepository {
    private final String url;
    private final String user;
    private final String password;

    public PostgresAccountRepository(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    @Override
    public BankAccount findByNumber(String number) {
        String sql = "SELECT number, owner, balance, type, interest_rate, overdraft_limit "
                + "FROM accounts WHERE number = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, number);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }

                String owner = rs.getString("owner");
                BigDecimal balance = rs.getBigDecimal("balance");
                String type = rs.getString("type");

                if ("SAVINGS".equals(type)) {
                    return new SavingAccount(number, owner, balance, rs.getBigDecimal("interest_rate"));
                } else {
                    return new CurrentAccount(number, owner, balance, rs.getBigDecimal("overdraft_limit"));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database error", e);
        }
    }

    @Override
    public void save(BankAccount account) {
        String sql = "INSERT INTO accounts (number, owner, balance, type, interest_rate, overdraft_limit) "
                + "VALUES (?, ?, ?, ?, ?, ?) "
                + "ON CONFLICT (number) DO UPDATE SET "
                + "owner = EXCLUDED.owner, balance = EXCLUDED.balance, type = EXCLUDED.type, "
                + "interest_rate = EXCLUDED.interest_rate, overdraft_limit = EXCLUDED.overdraft_limit";

        BigDecimal rate = null;
        BigDecimal limit = null;
        if ("SAVINGS".equals(account.getType())) {
            rate = ((SavingAccount) account).getInterestRate();
        } else {
            limit = ((CurrentAccount) account).getOverdraftLimit();
        }

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, account.getNumber());
            ps.setString(2, account.getOwner());
            ps.setBigDecimal(3, account.getBalance());
            ps.setString(4, account.getType());
            ps.setBigDecimal(5, rate);     // null is fine for a NUMERIC column
            ps.setBigDecimal(6, limit);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Database error", e);
        }
    }

    @Override
    public List<BankAccount> findAll() {
        String sql = "SELECT number, owner, balance, type, interest_rate, overdraft_limit FROM accounts";
        List<BankAccount> list = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String number = rs.getString("number");
                String owner = rs.getString("owner");
                BigDecimal balance = rs.getBigDecimal("balance");
                String type = rs.getString("type");

                if ("SAVINGS".equals(type)) {
                    list.add(new SavingAccount(number, owner, balance, rs.getBigDecimal("interest_rate")));
                } else {
                    list.add(new CurrentAccount(number, owner, balance, rs.getBigDecimal("overdraft_limit")));
                }
            }

            return list;
        } catch (SQLException e) {
            throw new RuntimeException("Database error", e);
        }
    }

}