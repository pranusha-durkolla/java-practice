//two inner loops(one for space,one for star) and one outer loop
//
//each and every row incremented by 2 stars and i unit redused by space
import java.util.Scanner;
class pattern_HellowDiomand_5
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no.of rows:");
		int row=sc.nextInt();//5
		//if(row%2==0)
			//row++;
		int star=1;
        int space=row/2;
		//int count=0;
		for(int i=1;i<=row;i++)
		{
			
			for(int j=1;j<=space;j++)//3-1=2
				
			{
          System.out.print(" "+" ");

			}
			
			for(int k=1;k<=star;k++)//1+2=3+2=5
			{
				if(k==1||k==star)
				{
              System.out.print("*"+" ");
				}
				else
				{
                    System.out.print(" "+" ");
				}
				
			}
			  if(i<=row/2)
				{
				  star= star+2;
				space--;
				}
				else
				{
					star= star-2;
					space++;
				
			}
			
		   System.out.println();
		}
		}
	}




 
