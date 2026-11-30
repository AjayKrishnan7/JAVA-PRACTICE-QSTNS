import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Main2 {

    public static void main(String[] args) throws SQLException {

        String conString = "jdbc:mysql://localhost::3306/empdb";
        Connection connection= DriverManager.getConnection(conString,"ajay","password");

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Employee id");
        int id= sc.nextInt();
        System.out.println("Enter Department");
        String dept= sc.nextLine();
        System.out.println("Enter Salary");
        int sal= sc.nextInt();

        PreparedStatement stat= connection.prepareStatement("update from employee set departmenty=?,salary=? where id=?");

        stat.setString(1,dept); // 1st qstm mark(1)
        stat.setInt(2,sal);
        stat.setInt(3,id);

        int result= stat.executeUpdate(); // only for select we put executeQuery

        if(result==1)
        {
            System.out.println("Employee with id: "+id+"has been updated");
        }
        else
        {
            System.out.println("Employee with id: "+id+"has not been updated");
        }
    }
}
