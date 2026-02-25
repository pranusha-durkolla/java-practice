import java.util.Scanner;
class sum_factorial_eachdigit
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter num");
		int num=sc.nextInt();
		int sum=0;
		while(num>0)
		{
	    int fact=1;
		int ld=num%10;
		for(int i=1;i<=num;i++)
		{
			fact=fact*i;
			sum=sum+i;
			{
			
		
			System.out.println("factor of numbers"+ num +"is "+sum);
			num=num/10;
			}
			
         }
	}
}
}