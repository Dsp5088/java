/*class Earth
{
	/*void Show()
	{
		System.out.println("======================");       
		System.out.println("       EARTH");                 //Super key
		System.out.println("======================");

	}*/

	
	Earth()
	{
		System.out.println("======================");
		System.out.println("       EARTH");
	}
}

class Land extends Earth
{
	/*void Show()
	{	
		super.Show();
		System.out.println("       LAND");
		System.out.println("======================");       //Super key
	}*/
	
	Land()
	{	
		System.out.println("       LAND");
		System.out.println("======================");
	}

}

class Plants extends Land
{
	/*void Show()
	{
		super.Show();
		System.out.println("       PLANT");                //Super key
		System.out.println("======================");
	}*/

	Plants()
	{
		System.out.println("       PLANT");
		System.out.println("======================");
	}

}*/

Interface A
{
	void display();
}

Interface B
{
	void show();
}

class Test implements A, B
{
	public void display()
	{
		System.out.println("interface A----test");
	}

	public void show()
	{
		System.out.println("interface B----test");
	}

}

class Inheritance
{
        public static void main(String[] args)
	{
		/*Land s = new Land();  //single inheritancee
		s.Show();*/

		/*Plants s = new Plants(); // multi inheritance
		s.show();*/
		//Plants s = new Plants();   //constructor
		
	}
}



