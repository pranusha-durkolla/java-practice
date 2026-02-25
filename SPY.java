import java.util.Scanner;
class SPY
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter num");
		int num=sc.nextInt();
		
		int rev=0;
		int sum=0;
		int prod=1;
		while(num>0)
		{
			int ld=num%10;
			sum=sum+ld;
			prod=prod*ld;
			

			num=num/10;


	}
	System.out.println("sum"+sum);
			System.out.println("prod"+prod);
	if(sum==prod)
		{
	System.out.println("is a SPY");
		}
	else
		{
		System.out.println("not a sPY");
		}
}
}
