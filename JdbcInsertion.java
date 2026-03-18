import java.sql.*;
import java.util.Scanner;

public class JdbcInsertion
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
	    System.out.print("Enter dept id: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter dept name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter dept location: ");
                        String location = sc.nextLine();

                        PreparedStatement ps1 =
                                con.prepareStatement("INSERT INTO Department VALUES(?,?,?)");
                        ps1.setInt(1, id);
                        ps1.setString(2, name);
                        ps1.setString(3, location);
                        ps1.executeUpdate();
                        System.out.println("Inserted");
		}
		catch (Exception e) {
            e.printStackTrace();
		}
	}
}

	