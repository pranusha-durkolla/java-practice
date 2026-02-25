import java.util.Scanner;
class pattern_reverseMirror_RAT_5
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no.of rows:");
		int row=sc.nextInt();
		int count=1;
		for(int i=1;i<=row;i++)
		{
			
			for(int j=1;j<=row;j++)
				
			{
				if(i<=j)
				{
					if(count%2==0)
					{
                    System.out.print(1+" ");
					}
                   else
				{
	                System.out.print(0+" ");
					count++;
					}
				}else{

			 System.out.print(" "+" ");
				}
				
				}
			
			System.out.println();
		}
	}

}
 
