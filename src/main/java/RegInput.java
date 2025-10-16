import java.sql.*;
import java.util.Scanner;

public class RegInput {
    DBConnection x =new DBConnection();
    String RegisterCouple = """
    INSERT INTO wedding_register (
    couple_names,
    parent_names,
    age_groom,
    age_bride,
    wedding_location,
    officiating_minister
) VALUES (
            ?, ?, ?, ?, ?, ?
            );
            """;

    Scanner takeUserInput = new Scanner(System.in);
String UseDB = "Use Register";

    public void  createRegister(){
try(Connection connector = x.initializeConnection();
        PreparedStatement sqlStatement = connector.prepareStatement(RegisterCouple)) {
            System.out.print("Enter the couple names respectively");
             String cuName = takeUserInput.nextLine();

            System.out.print("Enter the couple parent's names");
            String pName = takeUserInput.nextLine();

            System.out.print("Enter the groom's Age");
            int gAge = takeUserInput.nextInt();

    System.out.print("Enter the bride's Age");
    int bAge = takeUserInput.nextInt();

    System.out.print("Input the Wedding Location");
    String geo = takeUserInput.next();

    System.out.print("Choose the Officiating Minister \nKhaleed\nDRE\nATL Jacob\nMetroo\nMustard: ");
    String minister = takeUserInput.next();

    sqlStatement.setString(1, cuName);
    sqlStatement.setString(2, pName);
    sqlStatement.setInt(3, gAge);
    sqlStatement.setInt(4, bAge);
    sqlStatement.setString(5, geo);
    sqlStatement.setString(6, minister);


    //execution
    sqlStatement.execute(UseDB);
    int rowsInserted = sqlStatement.executeUpdate();
    //check successful
    if (rowsInserted > 0) System.out.println("Registration Successful");
} catch (SQLException e) {
    System.err.println(e.getMessage());
}
}

    public void viewRegister() {
        String viewRecordsSql = """
                 select * from wedding_register;
                """;
        try (Connection connector = x.initializeConnection();
             Statement sqlStatement = connector.createStatement();
        ) {
            sqlStatement.executeUpdate(RegSkeleton.sqlTalk);
            try (ResultSet sqlOutput = sqlStatement.executeQuery(viewRecordsSql);) {
                System.out.println("ALL WEDDING REGISTERED ");
                while (sqlOutput.next()) {
                    int id = sqlOutput.getInt("id");
                    String cName = sqlOutput.getString("couple_names");
                    String pName = sqlOutput.getString("parent_names");
                    int gAge = sqlOutput.getInt("age_groom");
                    int bAge = sqlOutput.getInt("age_bride");
                    String geo = sqlOutput.getString("wedding_location");
                    String minister = sqlOutput.getString("officiating_minister");

                    System.out.println("---------------------------------------------------------");
                    System.out.println("User ID: " + id);
                    System.out.println("Couples Name: " + cName);
                    System.out.println("Parent Name: " + pName);
                    System.out.println("Groom's AGe: " + gAge);
                    System.out.println("Bride's Age: " + bAge);
                    System.out.println("Wedding Location: " + geo);
                    System.out.println("Officiating Minister " + minister);
                    System.out.println("---------------------------------------------------------");
                }
            } catch (SQLException x) {
                System.err.println("What went wrong: " + x.getMessage());
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    }