

//09-07-2025
import java.util.Scanner;
class pattern_ex25
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no.of rows:");
		int row=sc.nextInt();
		System.out.println("enter no.of cols:");
		int col=sc.nextInt();
		char ch='a';
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=col;j++)
			{
				if(i+j==row+1||i==j)
					System.out.print(ch+" " );
				else
					System.out.print(" "+" " );

			}
			ch++;
			System.out.println(" ");
		}
	}

}
