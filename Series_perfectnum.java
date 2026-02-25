import java.util.Scanner;
class  Series_perfectnum
{
	public static void main(String[] args)      //
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int n=sc.nextInt();
		int count=0;
		for(int i=1; ;i++)
		{
			int num=i;
			int sum=0;
		for(int j=1;j<=(num/2);j++)
		{
			if(num%j==0)
			
			{	
			sum=sum+j;
			}
		}
		
			if(sum==num)
			{
               
				count++;
			}
			if(count==n)
			{
				System.out.println(i);
				break;
			}
		}


	}
}

