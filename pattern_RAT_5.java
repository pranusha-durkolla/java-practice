//07/07/2025
import java.util.Scanner;
class pattern_RAT_5
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no.of rows:");
		int row=sc.nextInt();
		
        int n=1;
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=i;j++)
				
			{
				System.out.print(n-- +" ");
				if(n== -1)
					n=1;
			
			}
			
			System.out.println(" ");
		}
	}

}
