package Practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;

public class DbInsertTest {
    public static void main(String[] args) {
        Properties props = new Properties();
        try (FileInputStream in = new FileInputStream("db.properties")) {
            props.load(in);
        } catch (IOException e) {
            System.out.println("Cannot read db.properties: " + e.getMessage());
            return;
        }

        String url  = props.getProperty("url");
        String user = props.getProperty("user");
        String pass = props.getProperty("password");

        String insertSql = "INSERT INTO accounts (number, owner, balance, type, interest_rate) VALUES (?, ?, ?, ?, ?)";
        String selectSql = "SELECT owner, balance, type, interest_rate FROM accounts WHERE number = ?";

        try (Connection conn = DriverManager.getConnection(url, user, pass)) {

            // 1. INSERT
            try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
                ps.setString(1, "1001");
                ps.setString(2, "Asha");
                ps.setBigDecimal(3, new BigDecimal("1000"));
                ps.setString(4, "SAVINGS");
                ps.setBigDecimal(5, new BigDecimal("0.05"));
                int rows = ps.executeUpdate();
                System.out.println("Inserted rows: " + rows);
            } catch (SQLException e) {
                System.out.println("Insert failed: " + e.getMessage());
            }

            // 2. SELECT
            try (PreparedStatement ps = conn.prepareStatement(selectSql)) {
                ps.setString(1, "1001");
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        System.out.println("Owner: " + rs.getString("owner"));
                        System.out.println("Balance: " + rs.getBigDecimal("balance"));
                        System.out.println("Type: " + rs.getString("type"));
                        System.out.println("Rate: " + rs.getBigDecimal("interest_rate"));
                    } else {
                        System.out.println("Not found");
                    }
                }
            }

            // 3. SELECT a missing account (should print Not found)
            try (PreparedStatement ps = conn.prepareStatement(selectSql)) {
                ps.setString(1, "9999");
                try (ResultSet rs = ps.executeQuery()) {
                    System.out.println("9999 found? " + rs.next());
                }
            }

        } catch (SQLException e) {
            System.out.println("Failed: " + e.getMessage());
        }
    }
}