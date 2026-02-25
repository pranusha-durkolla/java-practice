import java.util.Scanner;
class Smallarge_digit_num_prime
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("num");
		int num=sc.nextInt();
		int temp=num;
		int large=0;
		int small=9;
		int sum=0;
		
		while(num>0)//308
		{
			int ld=num%10;
			if(ld<small )
			{
				small=ld;
			}
			if(ld>large )
			{
				large=ld;
			}
				
			
			
			num=num/10;
		}
		System.out.println("the smallest digit in the given number "+temp+"is : "+ small +"and"+ large);
         sum=small+large;
		 System.out.println("sum"+sum);
		 if(sum%2==0)
		{
			 System.out.println("is even");
		}else{
			System.out.println("is odd");
		}
		int count=0;
	for(int i=1;i<=sum;i++)
		{
		if(sum%i==0)
			{
			count++;
			}
		}
		if(count==2)
		{
			System.out.println("prime");
		}else{
			System.out.println("not prime");
		}





	}
}
