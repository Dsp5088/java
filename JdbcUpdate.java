import java.sql.*;
import java.util.Scanner;

public class JdbcUpdate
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
	    System.out.print("Enter did to update: ");
                        int uid = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter new dname: ");
                        String uname = sc.nextLine();
			System.out.print("Enter new dlocation: ");
                        String ulocation = sc.nextLine();

                        PreparedStatement ps2 =
                                con.prepareStatement(
                                        "UPDATE Department SET dname=?, dlocation=? WHERE did=?");
                        ps2.setString(1, uname);
                        ps2.setString(2, ulocation);
                        ps2.setInt(3, uid);
                        ps2.executeUpdate();
                        System.out.println("Updated");
		}
		catch (Exception e) {
            e.printStackTrace();
		}
	}
}

	