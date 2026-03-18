import java.util.*;
class HashtableCRUD
{
	public static void main(String[] args)
	{
		Hashtable<Integer,String> hs = new Hashtable<>();

		//create
		hs.put(1,"Apple");
		hs.put(2,"Banana");
		hs.put(3,"Grapes");
		System.out.println("After create:"+hs);
		//read
		System.out.println("Read Elements"+hs.get(1));
		
		//Update
		hs.remove(1);
		hs.put(1,"Papaya");
		System.out.println("Updated:"+hs);
		//delete
		hs.remove(2);
		System.out.println("After Delete:"+hs);
	}
}