import java.util.Scanner;
class Pattern_AdvanceLevel_1
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no.of rows");
		int row=sc.nextInt();
		int star=1;
		int space=(row*2)-2;
		for(int i=1;i<=row;i++)
		{
         
		
		for(int j=1;j<=star;j++)
		{
         System.out.print("*"+" ");
		}
		for(int k=1;k<=space;k++)
		{
         System.out.print(" "+" ");
		}
		for(int l=1;l<=star;l++)
		{
         System.out.print("*"+" ");
		}
		
		star++;
		space=space-2;
         System.out.println();


	}
}
}

