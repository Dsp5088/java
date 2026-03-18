import java.io.*;
class EvenOddfile
{
	public static void main(String[] args) throws IoException
	{
		int num[]={1,2,3,4,5,6,7,8,9,10};
		FileWriter evenfile = new FileWriter("Even.txt");
		FileWriter oddfile = new FileWriter("Odd.txt");

		for(int n : num)
		{
			if(n%2==0)
				evenfile.write(n+ "\n");
			else
				oddfile.write(n+ "\n");
				
		
		}
	}
	evenfile.close();
	oddfile.close();
	System.out.println("Even and Odd Files are Generted");
}