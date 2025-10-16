import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DataBag {
DBConnection x = new DBConnection();

    public void build(){
            String DataSql = "CREATE DATABASE IF NOT EXISTS Register";

                try(Connection dataLink = x.initializeConnection();
                    PreparedStatement sqlStatementInject = dataLink.prepareStatement(DataSql)) {
                    sqlStatementInject.execute();
                    System.out.println("Database Created");
                } catch (SQLException e) {
                    System.out.println(e.getMessage());
                }
    }
}
