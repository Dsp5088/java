class Static_block
{
	 static int a=10;
	 static int b;

	static
	{
		b=a*4;
	}
	
	public static void main(String[] arg)
	{
		System.out.println("b is:"+b);
	}
}
