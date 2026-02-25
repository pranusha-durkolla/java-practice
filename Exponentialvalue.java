import java.util.Scanner;
class Exponentialvalue
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter x value");
		int x=sc.nextInt();
		System.out.println("enter n value");
		int n=sc.nextInt();
		
		
		int expo=1;
		for(int i=1;i<=n;i++)
		{
			expo=expo*x;
			{
			
		
			System.out.println("  exponential power of number "+x+" is "+expo);
			}
			
         }
	}
}