import java.util.Scanner;
class Factorofnum
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter m");
		int m=sc.nextInt();
		
		
		
		for(int i=1;i<=m;i++)
		{
			if(m%i==0)
			{
			
		
			System.out.println("factor of numbers"+ m +"is "+i);
			}
         }
	}
}