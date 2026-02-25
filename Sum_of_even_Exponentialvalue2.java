import java.util.Scanner;
class Sum_of_even_Exponentialvalue2
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		
		System.out.println("enter n value");
		int num=sc.nextInt();
		//count no.of digits
		int temp=num;
		int temp2=num;
		//count a no.of digit 
		int count=0;
		int sum=0;
		while(temp>0)
		{
			count++;
		temp=temp/10;
		
		}
		//extract each digit and find the exponential 
		while(num>0)
		{
			
		int ld=num%10;
		if(ld%2==0)
			{
			
		int expo=1;
		for(int i=1;i<=count;i++)
		{
			expo=expo*ld;
		}
			sum=sum+expo;
			}
			num=num/10;
			
		}           
			
		
			System.out.println("the sum of exponential value of each digit by its "+temp2+"is "+sum );
			
			}
			
         }