//wAP to find the quotient and remainder of two numbers
import java.util.Scanner;
class  Quotient_remainder
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number1");
		int num1=sc.nextInt();
		System.out.println("enter the number2");
		int num2=sc.nextInt();
	
		System.out.println(" division of num"+(num1/num2));
		System.out.println("modulous number"+(num1%num2));
	}
}


