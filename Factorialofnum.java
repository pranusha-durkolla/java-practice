import java.util.Scanner;
class Factorialofnum
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter m");
		int m=sc.nextInt();
		
		
		int fact=1;
		for(int i=1;i<=m;i++)
		{
			fact=fact*i;
			{
			
		
			System.out.println("factorial of numbers"+ m +"is "+fact);
			}
			
         }
	}
}