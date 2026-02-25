import java.util.Scanner;
class  positiveno
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		int number=sc.nextInt();
		if(number>=0)
		{
			System.out.println(" number is positive"+number);
		}
		else
		{
			System.out.println("number is negative"+number);
		}
			
	}
}
