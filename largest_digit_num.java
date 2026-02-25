import java.util.Scanner;
class largest_digit_num
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("num");
		int num=sc.nextInt();
		int large=0;
		int temp=num;
		while(num>0)
		{
			int ld=num%10;
			if(ld>large)
			{
				large=ld;
			}
			num=num/10;
		}
		System.out.println("the largest digit in the given number "+temp+"is : "+large);
	}
}
