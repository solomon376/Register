import java.sql.SQLException;
import java.util.Scanner;

public class Executioner {
    public static void main(String[] args) throws SQLException {
        DBConnection dbConnection = new DBConnection();

        dbConnection.initializeConnection();
        dbConnection.testDatabase();

        DataBag db = new DataBag();
        db.build();

        RegSkeleton Reg = new RegSkeleton();
        Reg.constructTable();


        RegInput reg = new RegInput();
        System.out.println("Welcome! Marriage Registration");
        System.out.println("Choose the operation you want to perform");
        System.out.print("1. Test Connection. \n2. Register for Marriage\n3. View Registered Marriages.");
        Scanner take = new Scanner(System.in);
        int userChoice = take.nextInt();
        take.nextLine();
        while (userChoice != 0) {
            switch (userChoice) {
                case 1:
                    dbConnection.testDatabase();
                    break;
                case 2:
                    reg.createRegister();
                    break;
                case 3:
                    reg.viewRegister();
                    break;
                default:
                    ;
                    System.out.println("Option ain't available");
            }
            System.out.println("To exit, type '0'. Else ");
            System.out.println("1. Test Connection. \n2. Register for Marriage\n3. View Registered Marriages.");
            userChoice = take.nextInt();
        }

    }
}