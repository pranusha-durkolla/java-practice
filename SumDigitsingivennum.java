import java.util.Scanner;
class SumDigitsingivennum
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter m");
		int sum=0;
		int m=sc.nextInt();
		while(m>0)
		{
			//extract the last number
			int ld=m%10;
			//perform the operation
			sum=sum+ld;
			//remove the last digit
			m=m/10;
			
		}
		
		System.out.println("sum of numbers " +sum);

	}


		
		
		
		
}
