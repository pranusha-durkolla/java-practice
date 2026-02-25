import java.util.Scanner;
class  series_Nth_TwistedPrime1{
 public static boolean checkPrime(int num)
{
	int count=0;
	for (int i=1;i<=num ;i++ )
	{
		if(num%i==0)
		count++;
	}
	if(count==2)
	{
		return true;
	}
	else
	{
		return false;
	}
}
public static int reversenumber(int num)
{
	int rev=0;
	while(num>0){
		int ld=num%10;
		rev=(rev*10)+ld;
		num=num/10;
}
return rev;}
public static void main(String[] args) 
	{
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the num");
	int n=sc.nextInt();
	int counttwist=0;
	for(int i=0; ;i++)
		{
		int num=i;

		if(checkPrime(num))
			{
			int reverse=reversenumber(num);
			if (checkPrime(reverse))
			{
				counttwist++;
				
			}
			
			
			if(counttwist==n)
			{
				System.out.println(num+ " twisted prime");
			break;
			
			}
		}	
	}
	}
}