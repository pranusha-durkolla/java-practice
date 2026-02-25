import java.util.Scanner;
class NumfromMtoN
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter m");
		int m=sc.nextInt();
		System.out.println("enter n");
		int n=sc.nextInt();
		System.out.println("the number from "+m+" to "+n);
		for(int i=m;i<=n;i++)
		{
			System.out.println("numbers:"+i);
			
		}
	}
}
