import java.util.Scanner;
class SumnumFromMtoN
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter m");
		int m=sc.nextInt();
		System.out.println("enter n");
		int n=sc.nextInt();
		int sum=0;
		System.out.println("the number from "+m+" to "+n);
		for(int i=m;i<=n;i++)
		{
			sum=sum+i;
		}
		
			System.out.println("sum of numbers from "+m+" to "+n+":" +sum);
		
	
		
	}
}