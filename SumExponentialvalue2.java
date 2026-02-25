import java.util.Scanner;
class SumExponentialvalue2
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		
		System.out.println("enter n value");
		int num=sc.nextInt();
		//count no.of digits
		int temp=num; //15
		int temp2=num;//15
		//count a no.of digit 
		int count=0;
		int sum=0;
		while(temp>0)//15>0,1>00
		{
			count++;//1,2
			System.out.println( "count"+count );
		temp=temp/10;//15/10=1, 1/10=0 loop exit
		
		}
		//extract each digit and find the exponential 
		while(num>0)//15>0,5>0
		{
		int ld=num%10;//15%10=5,5%10=0 loops exits
		System.out.println("ld"+ld );
		int expo=1;
		for(int i=1;i<=count;i++)//count=2
		{
			expo=expo*ld;//1*5=5
			System.out.println("expo"+expo );
		}
			sum=sum+expo;//0+5=5
			num=num/10;//15/10=1
			
			
		}           //24*24=576
			System.out.println("the sum of exponential value of eachdigit by its "+temp2+"is "+sum );
		
			
			}
			
         }

