import java.sql.*;
import java.util.Scanner;

public class Jdbcdelete 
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
		
			System.out.print("Enter did to delete: ");
                        int did = sc.nextInt();
			sc.nextLine();
			System.out.print("Enter dname to delete: ");
			String d_name = sc.nextLine();
			System.out.print("Enter dloc to delete: ");
			String dloc = sc.nextLine();
                        PreparedStatement ps3 =
                                con.prepareStatement(
                                        "DELETE FROM Department WHERE did=? AND dname=? AND dlocation=?");
                        ps3.setInt(1, did);
			ps3.setString(2, d_name);
                        ps3.setString(3, dloc);
                        ps3.executeUpdate();
                        System.out.println("Deleted");
                        

             
	}
	catch (Exception e) {
            e.printStackTrace();
	}

	}
}