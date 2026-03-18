import java.util.*;
public class Pangramcheck
{
	public static Boolean isPangram(String str)
	{
		boolean[] alpha = new boolean[26];
		str = str.toLowerCase();

		for(int i=0;i<str.length();i++)
		{
			char ch = str.charAt(i);
			if(ch>='a' && ch<='z')
			{
				alpha[ch - 'a']= true;
			}
		}
		
		for(Boolean b: alpha)
		{
			if(!b)
				return false;
		}
		return true;
	}

	public static void main(String[] args)
	{
		String s="The quick brown fox jumps over the lazy dog";
		System.out.println(isPangram(s)? "Pangram" :"Not a Pangram");
	}
}