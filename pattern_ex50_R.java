//cell
//11-07-2025
import java.util.Scanner;
class pattern_ex50_R
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no.of rows:");
		int row=sc.nextInt();
		System.out.println("enter no.of cols:");
		int col=sc.nextInt();
		
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=col;j++)
			{
				if((i==1&&j!=col)
					||(j==1)
					||(i==(row/2)+1&&j!=col)
						||(j==col&&i!=1&&i!=row&&i!=row/2+1)
					||(i==j&&i==row)
					)
					System.out.print("*"+" " );
				else
					System.out.print(" "+" " );

			}
			
			System.out.println(" ");
		}
	}

}
