//07/07/2025
import java.util.Scanner;
class pattern_ex60_RightAngleTriangle_abc 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no.of rows:");
		int row=sc.nextInt();
		
		for(int i=1;i<=row;i++)
		{
			char ch='a';
			for(int j=1;j<=i;j++)
				
			{
				
			System.out.print(ch+" ");	
ch++;
			}
			
			System.out.println(" ");
		}
	}

}
