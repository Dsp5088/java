import java.util.*;
class Removeduplicates
{
	public  static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		int n=s.nextInt();
		int arr[]=new int[n];
		System.out.println("Enter array Elements:");
		for(int i=0;i<n;i++)
		{
			arr[i]=s.nextInt();
		}
		
		int res=RDE(arr,n);
		System.out.println("Array elements are:");
		for(int i=0;i<n;i++)
		{
			System.out.println(arr[i]+ "");
		}
		res=RDE(arr,n);
		System.out.println("After Removing Elements:");
		for(int i=0;i<n;i++)
		{
			System.out.print(arr[i]+"");
		}

		
	} 
	
	static int RDE(int arr[],int n)
	{
		if(n==0||n==1)
			return n;
		int j=0;
		for(int i=0;i<n-1;i++)
			if(arr[i]!=arr[i+1])
				arr[j++]=arr[i];
				arr[j++]=arr[n-1];
		return j;
	}
}