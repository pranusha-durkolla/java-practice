//two inner loops(one for space,one for star) and one outer loop
//
//each and every row incremented by 2 stars and i unit redused by space
import java.util.Scanner;
class pattern_ReversPyramid_10
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no.of rows:");
		int row=sc.nextInt();//5
		int star=(row*2)-1;//3+2=5
        int space=0;
		int n=1;
		int count=1;
		//char ch='a';
		for(int i=1;i<=row;i++)
		{
			
			for(int j=1;j<=space;j++)//3-1=2
				
			{
          System.out.print(" "+" ");
			}
			
			
			for(int k=1;k<=star;k++)//1+2=3+2=5
			{
				if(count%2==0)
				{
					System.out.print(1+" ");
				}else{
                   System.out.print('A'+" ");
				}
				count++;
			}
			star=star-2;
			space++;
		   System.out.println();
		}
		}
	}



 
