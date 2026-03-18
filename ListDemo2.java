import java.util.*;
class ListDemo2
{
	public static void main(String[] args)
	{
		ArrayList <String> li =new ArrayList<>();
		li.add("A");
		li.add("k");
		li.add("h");
		li.add("i");
		li.add("l");
		System.out.println(li);
		//read
		System.out.println("Get specified ele from List:" +li.get(3));
		//update
		li.set(0,"V");	
		li.set(1,"i");
		li.set(2,"n");
		li.set(3,"n");
		li.set(4,"i");
		System.out.println("Updated List:"+li);
		//Delete
		li.remove(2);
		System.out.println("After Delation:"+li);

	}


}
