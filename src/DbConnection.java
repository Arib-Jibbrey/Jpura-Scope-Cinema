import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
    public static Connection getConnection() throws SQLException {

        String url = "jdbc:mariadb://localhost:3306/cinemadb?sslMode=disable";
        String user = "admin";
        String password = "Jpurascope.123";

        return DriverManager.getConnection(url, user, password);
    }
    
}
