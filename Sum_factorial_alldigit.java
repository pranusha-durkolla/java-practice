import java.util.Scanner;
class Sum_factorial_alldigit
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter m");
		
		int m=sc.nextInt();
		while(m>0)
		{
			//extract the last number
			int ld=m%10;
			int fact=1;
			int sum=0;
            System.out.println("the factorial of "+ld+":-");
			for(int i=1;i<=ld;i++)
		{
			fact=fact*i;
			sum=sum+fact;
		}
		
			
		
			System.out.println("factorial of numbers"+ m +"is "+sum);
			
			
			//remove the last digit
			m=m/10;
			
		}
		
	

	}

}
