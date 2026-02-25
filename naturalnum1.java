//WAP to print 1st n natural num in reverse order
import java.util.Scanner;
class naturalnum1
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("num");
		int n=sc.nextInt();
		
		System.out.println("num");
		int num=sc.nextInt();
        System.out.println("first "+num+" natural num");
		int i=n;
		while(i>=num)
		{
			System.out.println("numbers:"+i);
			i--;
		}
	}
}
