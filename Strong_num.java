import java.util.Scanner;
class Strong_num
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter num");
		int num=sc.nextInt();
		int sum=0;
		int temp=num;
		while(num>0)
		{
	    int fact=1;
		int ld=num%10;
		for(int i=1;i<=ld;i++)
		{
			fact=fact*i;
		}
		num=num/10;
			sum=sum+fact;
			
		}
		if(sum==temp)
		{
			System.out.println("strong");
		}
			else
			{
				System.out.println("not strong");
			
		
			
			
			}
			
         }
	}
