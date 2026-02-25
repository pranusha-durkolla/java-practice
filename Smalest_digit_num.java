import java.util.Scanner;
class Smalest_digit_num
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("num");
		int num=sc.nextInt();
		int temp=num;
		int small=num%10;
		
		
		while(num>0)//012
		{
			int ld=num%10;
			if(ld<small)
			{
				small=ld;
			}
			num=num/10;
		}
		System.out.println("the smallest digit in the given number "+temp+"is : "+small);
	}
}
