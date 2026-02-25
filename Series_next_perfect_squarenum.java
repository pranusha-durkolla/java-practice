import java.util.Scanner;
class  Series_next_perfect_squarenum
{
	public static void main(String[] args)      //
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int n=sc.nextInt();
		
		for(int i=n+1; ;i++)//4+1
		{
			int num=i;
			
		for(int j=1;j<=num;j++)
		{
			if(j*j==num)
				
			
			{	
				System.out.println(i);
				return;
			}
		}

		}


	}
}




