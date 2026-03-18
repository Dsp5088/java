class ExceptionThrow
{
	public static void main(String args[])
	{
		int age =15;
		
		if(age<18)
		{
			throw new ArithmeticException("Not eligible for vote!!!");
		}
		else
		{
			System.out.println("Eligible for vote");
		}
		
	} 
}