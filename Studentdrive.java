import java.util.*;
class Studentinfo
{
	int id;
	String name;
	Studentinfo(int id, String name)
	{
		this.id=id;
		this.name=name;

		}
	public String toString()
	{
		return id+ " " +name;
	}
}

class NameComparator implements Comparator<Studentinfo>
	{
		public int compare(Studentinfo s1, Studentinfo s2)
		{
			return s1.name.compareTo(s2.name);
		}
	}

class Studentdrive 
{
	public static void main(String args[]){
	
		ArrayList<Studentinfo> li = new ArrayList<>();
		li.add(new Studentinfo(1,"ram"));
		li.add(new Studentinfo(1,"shiva"));
		Collections.sort(li, new NameComparator());
		System.out.println(li);
	}
}