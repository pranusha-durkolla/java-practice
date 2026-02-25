//WAP to check whether the given number is divisible by 3 or not
import java.util.Scanner;
class  divisible
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number1");
		int num1=sc.nextInt();
		
		if(num1%3==0)
		{
		System.out.println(" divisible by 3: "+num1);
		}
		else
		{
		System.out.println("not divisible by 3: "+num1);
		}
	}
}