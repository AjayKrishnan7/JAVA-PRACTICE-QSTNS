import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Main4 {

    public static void main(String[] args) throws SQLException {

        String conString = "jdbc:mysql://localhost::3306/empdb";
        Connection connection= DriverManager.getConnection(conString,"ajay","password");

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter id");
        int id=sc.nextInt();
        System.out.println("Enter Name");
        String n=sc.nextLine();
        System.out.println("Enter Gender");
        String g=sc.nextLine();
        System.out.println("Enter Age");
        int a=sc.nextInt();
        System.out.println("Enter Salary");
        int s=sc.nextInt();

        PreparedStatement stat= connection.prepareStatement("insert into employees values(?,?,?,?,?");
        stat.setInt(1,id);
        stat.setString(2,n);
        stat.setString(3,g);
        stat.setInt(4,a);
        stat.setInt(5,s);

        int result= stat.executeUpdate();

        if(result==1)
        {
            System.out.println("Successfully inserted id"+id);
        }
        else
        {
            System.out.println("Insertion failed");
        }
    }

}
