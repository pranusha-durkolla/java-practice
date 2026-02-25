
import java.util.Scanner;
class naturalnum3
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter num");
		int num=sc.nextInt();
		System.out.println("enter n");
		int n=sc.nextInt();
		System.out.println("enter "+num+" whole numbers");
		for(int i=num;i>=n;i--)
		{
			System.out.println("numbers:"+i);
			
		}
	}
}
