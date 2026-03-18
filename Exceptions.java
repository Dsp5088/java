class Exceptions
{
	public static void main(String[] args)
	{
		int a=20;
		int b=0;

		try
		{
			int c=a/b;
			//System.out.println(c);
			int arr[]=new int[2];
			arr[5]=10;
			//arr[10]=30;
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Array index error!!!");
		}
		catch(ArithmeticException e)
		{
			System.out.println("Can't divide with Zero");
		}

		finally
		{
			System.out.println("Thankyou!!!");
		}
		
	}
}