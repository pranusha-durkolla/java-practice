import java.util.Scanner;
class sum_mean_digit_count 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter num");
		int num=sc.nextInt();
		int temp=num;
		int temp1=num;
	    int count=0;
		int sum=0;
		while(temp>0)
		{
			count++;
			temp=temp/10;
		}
		if(count<=2)
		{
			System.out.println("no mean digit");
		}
		while(num>0)
		{
			int ld=num%10;
			System.out.println(ld+"is an extreme value");
			num=num/10;
			while(num>=10)
			{
				ld=num%10;

			int expo=1;
			for(int i=1;i<=count;i++)
			{
				expo=expo*ld;
			}
			sum=sum+expo;
			
			num=num/10;
		}
		}
		System.out.println("extreme numbers from given num"+temp1+"is"+sum);
	
}
}

