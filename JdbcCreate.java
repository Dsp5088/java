import java.sql.*;
import java.util.Scanner;

public class JdbcCreate 
{

    public static void main(String[] args) 
    {
	try
	{
            // Step 1: Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Create Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/vinni","root","vinni");

            Scanner sc = new Scanner(System.in);
             Statement s = con.createStatement();

              String sql =
                                "CREATE TABLE IF NOT EXISTS College (" +
                                "did INT PRIMARY KEY, " +
                                "dname VARCHAR(50), " +
                                "dlocation VARCHAR(50))";

               s.executeUpdate(sql);
               System.out.println("Table created");
	}
	catch (Exception e) {
            e.printStackTrace();
	}

	}
}