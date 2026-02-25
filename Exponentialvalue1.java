import java.util.Scanner;
class Exponentialvalue1
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		
		System.out.println("enter n value");
		int num=sc.nextInt();
		//count no.of digits
		int temp=num;
		int count=0;
		
		while(num>0)
		{
		count++;
		num=num/10;
		}
		//Exponential value
		int expo=1;
		for(int i=1;i<=count;i++)
		{
			expo=expo*temp;//24*1,
			
			{              //24*24=576
			
		
			System.out.println("  exponential power of number "+expo );
			
			}
			
         }
	}
}
