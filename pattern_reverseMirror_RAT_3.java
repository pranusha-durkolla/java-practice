import java.util.Scanner;
class pattern_reverseMirror_RAT_3
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no.of rows:");
		int row=sc.nextInt();
		char ch='e';
		for(int i=1;i<=row;i++)
		{
			
			for(int j=1;j<=row;j++)
				
			{
				if(i<=j)
				{
			System.out.print(ch+" ");
				}
				else
				{
System.out.print(" "+" ");
				}
				}
			ch--;
			System.out.println();
		}
	}

}
 
