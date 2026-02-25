import java.util.Scanner;
class series_prime  
{
	public static void main(String[] args)         //3=1,3---count==2---num%i=0
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int n=sc.nextInt();
		int countprime=0;
		for(int i=1;true;i++)
		{
			int num=i;
			int count=0;
			for(int j=1;j<=num;j++)
			if(num%j==0)
			{
				
				count++;
				
			}
		
		
		
			if(count==2) 
			{
				
countprime++;
				
			}
			if(countprime==n)
			{
				System.out.println(i);
				break;}

			
		}



	}
}



