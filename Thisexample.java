class Thisexample
{
	int a,b;
	Thisexample()
	{
		this(20,30);
	}
	Thisexample(int a,int b)
	{
		System.out.println("a is :" +a+" b is:"+b);
	}
        public static void main(String[] args)
	{
		Thisexample exe=new Thisexample();
		Thisexample exe1=new Thisexample(40,50);
	}
}