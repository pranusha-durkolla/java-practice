//07/07/2025
import java.util.Scanner;
class pattern_RAT_4
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no.of rows:");
		int row=sc.nextInt();
		
        
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=i;j++)
				
			{
				if(j%2==0)
				{
			System.out.print(1+" ");
				}
			else
				{
				System.out.print('A'+" ");
				}
			
			}
			
			System.out.println(" ");
		}
	}

}
