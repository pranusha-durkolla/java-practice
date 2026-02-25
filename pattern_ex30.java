//cell
//11-07-2025
import java.util.Scanner;
class pattern_ex30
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
				if(i==1&&j!=1||j==1&&i!=1||i==5&&j!=5||j==5&&i!=5||i==2&&j!=2||j==2&&i!=2||i==4&&j!=4||j==4&&i!=4)
					System.out.print("*"+" " );
				else
					System.out.print(" "+" " );

			}
			
			System.out.println(" ");
		}
	}

}
