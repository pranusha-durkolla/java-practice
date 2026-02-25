import java.util.Scanner;
class ProductnumFromMtoN
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter m");
		int m=sc.nextInt();
		System.out.println("enter n");
		int n=sc.nextInt();
		int prod=1;
		
		for(int i=m;i<=n;i++)
		{
			prod=prod*i;
		}
		
			System.out.println("product of numbers from "+m+" to "+n+":" +prod);
		
	
		
	}
}