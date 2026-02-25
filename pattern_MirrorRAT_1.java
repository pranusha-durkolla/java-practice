//07/07/2025
//int count=0;(even count)
//int count=1;(for odd count)
import java.util.Scanner;
class pattern_MirrorRAT_1
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no.of rows:");
		int row=sc.nextInt();
		System.out.println("enter no.of cols:");
		int col=sc.nextInt();
		char ch='A';
		for(int i=1;i<=row;i++)
		{
			
			
			for(int j=1;j<=col;j++)
				
			{
				 
				if(i+j>=row+1)
				{System.out.print(ch +" ");
					ch=(char) (ch-16);
			     if(ch<49)
					{
					 ch='A';}
					

				}
				else
				{
           System.out.print(" "+" ");
				}

			}
			
			System.out.println();
		}
	}

}
