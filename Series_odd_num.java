import java.util.Scanner;
class  Series_odd_num
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int n=sc.nextInt();
		int countodd=0;
		for(int i=1; ;i++)
		{
			int num=i;
		if(num%2!=0)
			{
			System.out.println(num);
			countodd++;
			}
			//termination condition
			if(countodd==n)
			{
				break;
			}


	}
}
}
