class Static_variable
{
	int rno;
	String name;
	String campus="AUS";

	Static_variable(int r,String n)
	{
		rno=r;
		name=n;
	}
	void display()	
	{
		System.out.println("rno:"+rno+" Name:"+name+" Campus:"+campus);
	}

	public static void main(String[] args)
	{
		Static_variable sv1 =new Static_variable(1,"Akhil");
		
		Static_variable sv2 =new Static_variable(2,"Yash");
		
		Static_variable sv3 =new Static_variable(3,"Akhil","Acet");
		sv1.display();
		sv2.display();
		sv3.display();
	}
}