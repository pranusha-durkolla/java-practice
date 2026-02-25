//SandGlass pattern or HourGlass
import java.util.Scanner;
class pattern_PolydroneAlphabetSandGlass_16
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no.of rows:");
		int row=sc.nextInt();//5
		if(row%2==0)
			row++;
		int star=row;
        int space=0;
		int count=0;
		char m='a';
		//int count=0;
		for(int i=1;i<=row;i++)
		{
			
			for(int j=1;j<=space;j++)//3-1=2
				
			{
          System.out.print(" "+" ");

			}
	         char ch=m;
			for(int k=1;k<=star;k++)//1+2=3+2=5
			{
				if(k<=star/2)
				{
              System.out.print(ch++ +" ");
			} else
				{System.out.print(ch-- +" ");
				}
				
			}
				
			  if(i<=row/2)
				{
				  star= star-2;
				space++;
				m++;
				}
				else
				{
					star= star+2;
					space--;
				m--;
			}
			
		   System.out.println();
		}
		}
	}




 
