import java.util.Scanner;
class  Series_even_num
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int n=sc.nextInt();
		int countEven=0;
		for(int i=1; ;i++)
		{
			int num=i;
		if(num%2==0)
			{
			System.out.println(num);
			countEven++;
			}
			//termination condition
			if(countEven==n)
			{
				break;
			}


	}
}
}
