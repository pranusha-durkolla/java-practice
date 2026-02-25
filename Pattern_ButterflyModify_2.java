import java.util.Scanner;
class Pattern_ButterflyModify_2
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no.of rows");
		int row=sc.nextInt();
		int star=1;
		int space=row-1;
		for(int i=1;i<=row;i++)
		{
         
		
		for(int j=1;j<=star;j++)
		{
			if(i==row/2+1 && j==1)
			{
              System.out.print(" "+" ");
			}else{
         System.out.print("*"+" ");
		}
		}
		for(int k=1;k<=space;k++)
		{
         System.out.print(" "+" ");
		}
		for(int l=1;l<=star;l++)
		{
         if(i==row/2+1 && l==star)
			{
              System.out.print(" "+" ");
			}else{
         System.out.print("*"+" ");
			}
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

