package theatre;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;



public final class DBcon {
 private static final String URL =
  "jdbc:mariadb://localhost:3306/theatredemo_db?sslMode=disable";
 private static final String USER = "theatredemo";
 private static final String PASSWORD = "theatredemo123";
 private DBcon() { }
 public static Connection getConnection() throws SQLException {
  return DriverManager.getConnection(URL, USER, PASSWORD);
 }
}