//write a program to check whether given number is a prime number or not
import java.util.Scanner;
class Primenumornot
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter m");
		int m=sc.nextInt();
		
		int count=0;
		
		for(int i=1;i<=m;i++)
		{
			if(m%i==0)
			{
			
		count++;
			}
			
			
         }
		 
		 
		if(count==2)
			 System.out.println(" given number is prime  "+m);
		 else
			 System.out.println("given number is not a prime "+m);

	}
}