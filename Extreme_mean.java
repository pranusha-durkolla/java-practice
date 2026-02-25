import java.util.Scanner;
class Extreme_mean
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter num");
		int num=sc.nextInt();
		int ld1=num%10;
		int temp=num;
		System.out.println("the mean digit in " +num);
 		num=num/10;
		
		while(num>=10)
		{
			//extract the last number
		 int ld=num%10;
			//perform the operation
			System.out.println("enter m " +ld);
			//remove the last digit
			num=num/10;
		}
		System.out.println("the extreme digit in " +temp);
		System.out.println(num);
		System.out.println(ld1);

	}
}
 

		
		
		
		

