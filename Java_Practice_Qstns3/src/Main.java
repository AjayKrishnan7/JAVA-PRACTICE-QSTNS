import java.sql.*;

public class Main {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {

        String conString="jdbc:mysql://localhost:3306/empdb"; // sql is in localhost3306, empdb is the database we are trying to load and we are trying to establishing connectivity.

//        Class.forName("com.mysql.cj.jdbc.Driver"); Automatically gets loaded.
        Connection con=DriverManager.getConnection(conString,"ajay","password");

        Statement stat=con.createStatement();
        ResultSet rs= stat.executeQuery("select * from employee");

        while(rs.next())
        {
            System.out.println(rs.getInt("id")+" "+rs.getString("name")+" "+rs.getString("gender")+" "+rs.getInt("salary")+" "+rs.getString("department"));
        }
        con.close();
    }
}
