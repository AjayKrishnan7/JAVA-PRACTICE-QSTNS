import java.sql.*;

public class Main1 {

    public static void main(String[] args) throws SQLException {

        String conString = "jdbc:mysql://localhost::3306/empdb";

        Connection connection= DriverManager.getConnection(conString,"ajay","password");

        PreparedStatement stat= connection.prepareStatement("select * from employee where id=?");
                // when a parameter needs to be passed use PreparedStatement

//        stat.setInt(1,id);

        ResultSet resultSet= stat.executeQuery();

        if(resultSet.next())
        {
            System.out.println(resultSet.getInt("id") + " " + resultSet.getString("name") + " " + resultSet.getString("gender") + " " + resultSet.getInt("salary") + " " + resultSet.getString("department"));
        }
        else
        {
//            System.out.println("Employee with id: "+id+"not found");
        }
        connection.close();
    }

}
