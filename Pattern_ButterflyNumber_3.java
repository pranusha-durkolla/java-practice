import java.util.Scanner;
class Pattern_ButterflyNumber_3
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no.of rows");
		int row=sc.nextInt();
		int star=1;
		int space=row-1;
		int count=1;
		
		for(int i=1;i<=row;i++)
		{
         
		//int n=1;
		int j=1;
		for( j=1;j<=star;j++)
		{
         System.out.print(j +" ");
		}
		for(int k=1;k<=space;k++)
		{
         System.out.print(" "+" ");
		}
		
		int m=n-1;
		for(int l=1;l<=star;l++)
		{
         System.out.print(m-- +" ");
		}
		
		if(i<=row/2)
			{

		star++;
		space=space-2;
			}
			else
			{
				star--;
				space=space+2;
			}
			
         System.out.println();


	}
}
}

