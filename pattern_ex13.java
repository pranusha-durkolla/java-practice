//08/07/2025
// chess board pattern
import java.util.Scanner;
class pattern_ex13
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
				if((i+j)%2==0)
					System.out.print(1+" " );
				else
System.out.print(0+" " );
			}
			
			System.out.println(" ");
		}
	}

}
