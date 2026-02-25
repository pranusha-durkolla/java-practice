import java.util.Scanner;
class sumoffctorsindigit
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter num");
		int num=sc.nextInt();
		
		while(num>0)
		{
			int ld=num%10;
			int sum=0;
			int fact=1;
			
			
			for(int i=1;i<=ld;i++)
			{
				if(ld%i==0)
				{
					
					sum=sum+i;
				}
				
			}
			System.out.println(sum);
			num=num/10;

		}
	}
}