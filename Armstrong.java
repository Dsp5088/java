import java.util.*;
class Armstrong
{
	public static void main(String[] args)
	{
	  
	     

		Scanner s=new Scanner(System.in);
		System.out.println("Enter the number:");
		int num=s.nextInt();
		int p,r=0,c=num;
                while(num>0)
		{
			p=num%10;
                        num/=10;
			r+=(p*p*p);	
		}
		if(r==c)
		{
			System.out.println("this is Armstrong number...");
		}
		else
		{
			System.out.println("this is not Armstrong number...");

		}
            
	}
}