import java.util.Scanner;
class Neon_num
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number");
		int num=sc.nextInt();
		int sum=0;
		int temp=num;
		int square=num*num;
		while(square>0)
		{
			int ld=square%10;
			sum=sum+ld;
			square=square/10;
		}
		if(sum==temp)
		{
			System.out.println("neon number");
		}else{
			System.out.println("not a neon number");
		}

	}
}
