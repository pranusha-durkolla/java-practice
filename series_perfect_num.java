
import java.util.Scanner;
class series_perfect_num 
{
	public static void main(String[] args)         //6---fact=1,2,3,6-----1+2+3=6----6=6
	{
		Scanner sc=new Scanner(System.in);               //if(num%i==0)-----
		System.out.println("enter n value");
		int n=sc.nextInt();
		int count=0;

		for(int i=1;;i++)
		{
         int num=i;
		 int sum=0;
		 for(int j=1;j<=(num/2);j++)
			{
			 sum=sum+j;
			
			}
			if(sum==num)
			{
System.out.println(num);
			 count++;
			}
			
			
			if(count==n)
			{
break;
			}
		}
	}
              
        
	}

