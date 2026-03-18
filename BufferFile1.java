import java.io.*;
public class BufferFile1
{
      public static void main(String args[]) throws IOException
      {
	   String fileName = "example1.txt";

            BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));
            writer.write("Hello, Akhil!");
            writer.newLine();
            writer.write("This is an example of BufferedWriter.");
            writer.newLine();
            writer.write("BufferedWriter helps improve efficiency.");

	    BufferedReader reader = new BufferedReader(new FileReader(fileName));
            String line;
            System.out.println("Reading from file:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
      }
}