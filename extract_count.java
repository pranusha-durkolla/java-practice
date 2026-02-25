import java.util.Scanner;
class extract_count 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter num");
		int num=sc.nextInt();
		int count=0;
		int temp=num;
		 
		 while(num>0)
		{
			 count++;
			 
             num=num/10;
		}
		int div=1;
			 for(int i=1;i<=count;i++)
			{
				 div=div*10;
			}
		
			 int square=temp*temp;
		
		int ld=square%div;
			
		System.out.println("ld"+ld);
	}
		
	}

		
		 
		
			 

	
	

