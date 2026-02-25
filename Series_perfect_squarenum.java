import java.util.Scanner;
class  Series_perfect_squarenum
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
			
		for(int j=1;j<=num;j++)
		{
			if(j*j==num)
			
			{	
				count++;
				
			}
		}
		
			if(count==n)
			{
				System.out.println(i);
				break;
			}
		}


	}
}



