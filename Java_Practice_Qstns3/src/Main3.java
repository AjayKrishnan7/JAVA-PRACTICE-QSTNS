import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Main3 {

    public static void main(String[] args) throws SQLException {

        String conString = "jdbc:mysql://localhost::3306/empdb";
        Connection connection= DriverManager.getConnection(conString,"ajay","password");

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Employee id");
        int id= sc.nextInt();

        PreparedStatement stat= connection.prepareStatement("delete from employee where id=?");
        stat.setInt(1,id);

        int result=stat.executeUpdate();

        if(result==1)
        {
            System.out.println("Employee with id"+id+"deleted successfully");
        }
        else
        {
            System.out.println("Deletion Failed!! No such id present");
        }
        connection.close();
    }

}
