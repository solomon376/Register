import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class RegSkeleton {
DBConnection x= new DBConnection();
static final String sqlTalk = "USE Register";

    public void constructTable(){
            String ConstructTableSql = """
                    CREATE TABLE wedding_register (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        couple_names VARCHAR(255) NOT NULL,
                        parent_names VARCHAR(255),
                        age_groom INT,
                        age_bride INT,
                        wedding_location VARCHAR(255),
                        officiating_minister VARCHAR(255),
                        wedding_date DATE
                    );
                    """;
            try(Connection dataLink = x.initializeConnection();
                Statement sqlStatementInject =dataLink.createStatement()) {
                sqlStatementInject.execute(sqlTalk);
                sqlStatementInject.execute(ConstructTableSql);
                System.out.println("Table CONSTRUCTED");
            } catch (SQLException x){
                System.err.println(x.getMessage());
            }
    }
}
