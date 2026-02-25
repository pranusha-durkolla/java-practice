import java.util.Scanner;
class Nth_smallest_digit2 
{
	public static void main(String[] args) //num=1234
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter num");
		int num=sc.nextInt();
		System.out.println("enter n value");
		int n=sc.nextInt();
		int count=0;
		for(int i=0;i<=9;i++)
		{
			int temp=num;
			while(temp>0) //111
			{
				
				int ld=temp%10;
				
				if(ld==i)
				{
					count++;
					break;
				}
				temp=temp/10;
			}
			if(count==n)
			{
				System.out.println(i+" is n th smallest value of "+num);
			break;

		}
		
}
if(count!=n)
		{
	System.out.println(" we canot find n th smallest value of "+num);
		}
}
}

