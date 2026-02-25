import java.util.Scanner;
class pattern_reverseRAT_4
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no.of rows:");
		int row=sc.nextInt();
		char ch='a';
		for(int i=row;i>=1;i--)
		{
			
			for(int j=1;j<=i;j++)
				
			{
				
			System.out.print(ch +" ");
		ch++;
				}
			
			System.out.println();
		}
	}

}