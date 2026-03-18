class return_this
{
	int a,b;

	return_this()
	{
		a=20;
		b=30;
	}

	return_this get()
	{
		return this;
	}

	void display()
	{
		System.out.println("A is :"+a+ " B is :"+b);
	}

	public static void main(String[] args)
	{
		return_this re=new return_this();
		re.get().display();
	}
}