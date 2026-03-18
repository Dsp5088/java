import java.util.*;
class HashsetCRUD
{
	public static void main(String[] args)
	{
		HashSet<String> hs = new HashSet<>();

		//create
		hs.add("Apple");
		hs.add("Banana");
		hs.add("Grapes");
		System.out.println("After create:"+hs);
		//read
		System.out.println("Read Elements:");
		for(String s: hs)
		{
			System.out.println(s);
		}
		//Update
		hs.remove("Apple");
		hs.add("papaya");
		System.out.println("Updated:"+hs);
		//delete
		hs.remove("Banana");
		System.out.println("After Delete:"+hs);
	}
}