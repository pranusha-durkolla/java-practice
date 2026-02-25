import java.util.Scanner;
class pattern_reverseRAT_3
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no.of rows:");
		int row=sc.nextInt();
		
		for(int i=row;i>=1;i--)
		{
			int n=row;
			for(int j=1;j<=i;j++)
				
			{
				
			System.out.print(n +" ");
		n--;
				}
			
			System.out.println();
		}
	}

}