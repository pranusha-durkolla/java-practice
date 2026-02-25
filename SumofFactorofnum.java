//WAP sum of the factors of the given number
import java.util.Scanner;
class SumofFactorofnum
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter m");
		int m=sc.nextInt();
		
		
		int sum=0;
		for(int i=1;i<=m;i++)
		{
			if(m%i==0)
			{
				sum=sum+i;
			
		
			System.out.println(" sum of factors of number"+ m +"is "+sum);
			}
         }
	}
}