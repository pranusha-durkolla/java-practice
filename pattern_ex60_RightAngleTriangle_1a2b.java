//07/07/2025
import java.util.Scanner;
class pattern_ex60_RightAngleTriangle_1a2b 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no.of rows:");
		int row=sc.nextInt();
		//int n=1;

		for(int i=1;i<=row;i++)
		{
			char ch='a';
			for(int j=1;j<=i;j++)
				
			{
				if(i%2==0)
				{
			System.out.print(ch+" ");
			ch++;
				}else{
					System.out.print(j+" ");
				}

			
			}
			
			System.out.println(" ");
		}
	}

}
