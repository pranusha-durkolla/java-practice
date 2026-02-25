//two inner loops(one for space,one for star) and one outer loop
//
//each and every row incremented by 2 stars and i unit redused by space

import java.util.Scanner;
class pattern_MirrorAlphabetDiamond_4
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no.of rows:");
		int row=sc.nextInt();
		if(row%2==0)
			row++;
		int star=1;
		char m='a';
        int space=row/2;
		
		for(int i=1;i<=row;i++)
		{
			
			for(int j=1;j<=space;j++)
				
			{
          System.out.print(" "+" ");

			}
			char ch=m;
			for(int k=1;k<=star;k++)
			{
				if(k<=star/2)
				{
              System.out.print(ch-- +" ");
			  
				}else{
					System.out.print(ch++ +" ");
				}
				
			}
			
			  if(i<=row/2)
				{
				  
					star= star+2;
					space--;
					m++;
				}
				else
				{
				    star= star-2;
					space++;
				    m--;
			}
			
		   System.out.println();
		}
		}
	}




 




 
