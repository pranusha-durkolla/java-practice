
//07/07/2025
//int count=0;(even count)
//int count=1;(for odd count)
import java.util.Scanner;
class pattern_MirrorRAT_8
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no.of rows:");
		int row=sc.nextInt();
		for(int i=1;i<=row;i++)
		{
		int n=1;
			char ch='a';
			for(int j=1;j<=row;j++)
				{
				if(i+j>=row+1)
					{	
			if(i%2==0)
		System.out.print(ch++ +" ");
		else
System.out.print(n++ +" ");
					}
					else
						System.out.print(" "+" ");

	}

System.out.println();
}
}
}
