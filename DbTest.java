package Practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DbTest {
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

        try (Connection conn = DriverManager.getConnection(url, user, pass)) {
            System.out.println("Connected: " + !conn.isClosed());
        } catch (SQLException e) {
            System.out.println("Failed: " + e.getMessage());
        }
    }
}