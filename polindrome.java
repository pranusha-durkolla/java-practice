import java.util.Scanner;
class polindrome 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter num");
		int num=sc.nextInt();
		int temp=num;
		int rev=0;
		while(num>0)
		{
			int ld=num%10;
			rev=(rev*10)+ld;
			num=num/10;


	}
	if(temp==rev)
		{
	
	System.out.println("polindrome");
		}
		else
		{

		System.out.println("not a polindrome");
		}
}
}
