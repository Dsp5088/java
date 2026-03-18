import java.util.*;
class Anagram
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		String s1=s.next();
		String s2=s.next();		
		System.out.println(isAnagram(s1,s2)?"Anagram" : "Not an Anagram");
	}

	 public static Boolean isAnagram(String s1, String s2)
	{
		s1=s1.toLowercase();
		s2=s2.toLowercase();
		
		if(s1.lenght()!=s2.lenght())
		{
			return false;
		}
		
		char c1=s1.toCharArray();
		char c2=s2.toCharArray();
		
		Arrays.sort(c1);
		Arrays.sort(c2);
		
		return Arrays.equals(c1,c2);
		
	} 
}