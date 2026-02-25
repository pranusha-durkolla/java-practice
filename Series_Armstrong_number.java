import java.util.Scanner;
class Series_Armstrong_number

{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		
			System.out.println("enter any number");
			int n=sc.nextInt();
			int countarm=0;
			for(int i=1; ; i++)
		{
				int num=i;
				int temp=num;
				int temp1=num;
				int sum=0;
				int count=0;
			while(num>0)
			{  
				count++;
				num=num/10;
			}
			while(temp>0)
		{
				int ld=temp%10;
			int expo=1;
			for(int j=1;j<=count;j++)
			{
				expo=expo*ld;
			
			
			}
			sum+=expo;
			temp=temp/10;
		}
			

			if(sum==temp1)
			{
				System.out.println(i);
				countarm++;
			}
			if(countarm==n)
			{
				
				break;
			}
		}

}
	}