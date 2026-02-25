import java.util.Scanner;
class voteeligible 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your age");
		int age=sc.nextInt();
		if(age>=18)
		{
			System.out.println("congratulations!!! you are eligible to vote");
		}
		else
		{
			System.out.println("sorry!! still you are a kid");
		}

	}
}
