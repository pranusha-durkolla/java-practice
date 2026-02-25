import java.util.Scanner;
class series_next_Harshad_number
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter any number");
		int n=sc.nextInt();
		
		for(int i=n+1; ;i++)
		{
			int num=i;

		int sum=0;
		int temp=num;
		while(num>0)
		{
			int ld=num%10;
			sum+=ld;
			num=num/10;
			
		}
		if(temp%sum==0)
		{
			
		System.out.println(i);
			
			break;
			}
		}
	}
}
