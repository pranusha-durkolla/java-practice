import java.util.Scanner;
class  Quotient_remainder1
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number1");
		int num1=sc.nextInt();
		System.out.println("enter the number2");
		int num2=sc.nextInt();
	    int div=num1/num2;
		int mod=num1%num2;
        System.out.println(" division of num"+div);
		System.out.println("modulous number"+mod);
	}
}