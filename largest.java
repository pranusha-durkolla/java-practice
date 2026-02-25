import java.util.Scanner;
class largestNumber 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number1");
		int n1=sc.nextInt();
		System.out.println("enter the number2");
		int n2=sc.nextInt();
		if(n1>n2)
		{
			System.out.println("n1 is lagest number than n2");
		}
		else
		{
			System.out.println("n2 is lagest number than n1");
		}
			
	}
}
