
//09-07-2025
import java.util.Scanner;
class pattern_ex26
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no.of rows:");
		int row=sc.nextInt();
		System.out.println("enter no.of cols:");
		int col=sc.nextInt();
		char ch='a';
		char ch1='a';
		for(int i=1;i<=row;i++)//3
		{
			
			for(int j=1;j<=col;j++)//3
			{
				
				if(i==(col/2)+1)
				{
					System.out.print( ch +" " );
					ch++; 
				}
				else if(j==(row/2)+1)
				{
					System.out.print(ch1+" " );
				}
				else
				{
         System.out.print(" "+" " );
			}
			}
			
			
			System.out.println(" ");
			ch1++;
		}
	}

}
