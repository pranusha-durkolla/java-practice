import java.util.Scanner;
class Pattern_ZigZag_2 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no.of rows");
		int row=sc.nextInt();
		int star=2;
		int space=0;
		int n=1;
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			for(int k=1;k<=star;k++)
			{
             System.out.print(n+++" ");
			}
		//n++;
			star++;
			space++;
		
			System.out.println( );
		}
	}
}
