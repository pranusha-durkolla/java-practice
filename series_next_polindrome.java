import java.util.Scanner;
class series_next_polindrome 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter num");
		int number=sc.nextInt();
		for(int i=number+1; ;i++)
		{
			int num=i;
		int rev=0;
		while(num>0)
		{
			int ld=num%10;
			rev=(rev*10)+ld;
			num=num/10;


	}
		
	if(rev==i)
		{
	
	System.out.println(i);
	break;
		}
		
		}
	}
}
