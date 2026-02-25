//07/07/2025
import java.util.Scanner;
class pattern_RAT_6
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no.of rows:");
		int row=sc.nextInt();
		
        char ch='A';
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=i;j++)
				
			{
				System.out.print(ch+" ");
				ch=(char)(ch-16);
				if(ch<49)
					ch='A';
			}
			
			System.out.println(" ");
		}
	}

}
