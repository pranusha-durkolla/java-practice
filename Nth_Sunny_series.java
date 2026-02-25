import java.util.Scanner;
class  Nth_Sunny_series
{
	public static void main(String[] args) 
	{
		Scanner sc =new Scanner(System.in);

		System.out.println("Enter any number:");
		int n=sc.nextInt();
		int count=0;
		for(int i=1; ; i++)
		{
			int num=i;
       for(int j=1;j<=num;j++)
		{
			if(j*j==num+1)
			{
				count++;
			}
			
		}

		if(count==n)
			{
			 System.out.println(i);
			
			return;
			}
		}
	}
}