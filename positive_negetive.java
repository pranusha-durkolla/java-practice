//wap to check whether a given num is positive negetive or zero
import java.util.Scanner;
class  positive_negetive
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		int num=sc.nextInt();
		if(num>0)
		{
			System.out.println(" number is positive"+num);
		}
		else if(num<0)
		{
			System.out.println("number is negative"+num);
		}
		else
		{
			System.out.println("number equals zero"+num);
		}
			
	}
}
