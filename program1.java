import java.util.Scanner;
class program1 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		int num=sc.nextInt();
		if(num>10 && num<25)
		{
			System.out.println("greater than 10 and less than 25  "+num);
		}
		else
		{
			System.out.println("less than 10 and less than 25 "+num);
		}

	}
}
