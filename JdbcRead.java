import java.sql.*;
import java.util.Scanner;

public class JdbcRead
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
	     Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery("SELECT * FROM Department");
                        while (rs.next()) {
                            System.out.println(
                                    rs.getInt(1) + " " + rs.getString(2)+" " + rs.getString(3));
                        }

		}
		catch (Exception e) {
            e.printStackTrace();
		}
	}
}

	