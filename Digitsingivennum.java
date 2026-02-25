 import java.util.Scanner;
class Digitsingivennum
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter m");
		int m=sc.nextInt();
		while(m>0)
		{
			//extract the last number
			int ld=m%10;
			//perform the operation
			System.out.println("enter m " +ld);
			//remove the last digit
			m=m/10;
		}
	}


		
		
		
		
}
