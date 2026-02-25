
//09-07-2025
import java.util.Scanner;
class pattern_ex24
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no.of rows:");
		int row=sc.nextInt();
		System.out.println("enter no.of cols:");
		int col=sc.nextInt();
		int n=1;
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=col;j++)
			{
				if(i+j==row+1||i==j)
					System.out.print(n+" " );
				else
					System.out.print(" "+" " );

			}
			n++;
			System.out.println(" ");
		}
	}

}
