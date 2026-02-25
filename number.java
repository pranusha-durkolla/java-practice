//WAP if the numver is divis
import java.util.Scanner;
class  fizz_buzz
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		int num=sc.nextInt();
		int a=3;
		int b=5;
		if(num%3==0 && num%5==0)
		{
			System.out.println(" number is fizzbuzz"+num);
		}
		else if(num%3==0)
		{
			System.out.println("number is fizz"+num);
		}
		else
		{
			System.out.println("number is buzz"+num);

		}	
	}
}
