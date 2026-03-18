class Student
{
	int std_id;
	String s_name,dept,Qual;
	
	void student_details(int rollno, String name,String Dept)
	{
		this.std_id=rollno;
		this.s_name=name;
		this.dept=Dept;
	}
	
	void qualification_details(String qual)
	{
		this.Qual=qual;
	}

	void display()
	{
		System.out.println(+std_id+" "+s_name+" "+dept+" "+Qual);
	}
 
}
class Studentinp
{
	public static void main(String[] args)
	{
		Student s=new Student();
		s.student_details(1,"Akhil","Aiml");
		s.qualification_details("BTech");
		s.display();
	}

}
