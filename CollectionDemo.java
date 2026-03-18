import java.util.*;
class CollectionDemo
{
	public static void main(String[] args)
	{
		ArrayList<String> li =new ArrayList<>();
		li.add("A");
		li.add("k");
		li.add("h");
		li.add("i");
		li.add("l");
		System.out.println(li);
		
		Set<String> set = new HashSet<>(li);
		System.out.println(set);

		Map<Integer, String> map=new HashMap<>();
		map.put(1,"V");
		map.put(2,"i");
		System.out.println(map);
	}
}