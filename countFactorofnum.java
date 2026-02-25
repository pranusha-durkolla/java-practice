//write a program to count the factors of the given number
import java.util.Scanner;
class countFactorofnum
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
		 System.out.println("count factors of a numbers"+ m +"is "+count);
	}
}