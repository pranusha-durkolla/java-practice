//WAP to check whether given no. is even or odd
import java.util.Scanner;
class  even_odd
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number1");
		int num1=sc.nextInt();
		
		if(num1%2==0)
		{
	    System.out.println("even "+num1);
		}
		else
		{
		System.out.println("odd"+num1);
		}
	}
}