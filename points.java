import java.util.Scanner;
class points 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		int num=sc.nextInt();
		if(num>=90)
			System.out.println("marks: "+num+" grade A");
		else if(num>=80 && num<=90)
			System.out.println("marks: "+num+" grade B");
		else if(num>=70 && num<=80)
			System.out.println("marks: "+num+" grade C");
		else if(num>=60 && num<=70)
			System.out.println("marks: "+num+" grade D");
		else
			System.out.println("marks: "+num+" fail");
	}
}
