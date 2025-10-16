import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String url = "jdbc:mysql://localhost:3306/";
    private static final String dbusername = "root";
    private static final String dbpassword = "admin";

    public Connection initializeConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(url, dbusername, dbpassword);
        } catch (ClassNotFoundException e) {
                throw  new RuntimeException(e);
        }
    }

    public void testDatabase() {
        try (Connection mysqlLink = initializeConnection()) {
                if (mysqlLink != null){
                    System.out.println("Server successfully connected");
                }
        } catch (SQLException e) {
            System.err.println("Server 404 error " + e.getMessage());
        }
    }
}
