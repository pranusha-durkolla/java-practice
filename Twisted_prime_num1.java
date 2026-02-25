import java.util.Scanner;
class Twisted_prime_num1
{
	public static boolean checkprime(int num)
	{
		int count=0;
		for(int i=1;i<=num;i++)
		{
			if(num%i==0)
			{
				count++;
					}
		}
			if(count==2)
			{
return true;
			}else{
				return false;
			}

	}
	public static int Reversenumber(int num)
	{
		int rev=0;
		while(num>0)
		{
			int ld=num%10;
			rev=(rev*10)+ld;
		num=num/10;

	}
	return rev;
	}
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int num=sc.nextInt();
		if(checkprime(num))
		{
			int reverse=Reversenumber(num);
			if(checkprime(reverse))
			{
			System.out.println(num+" is  a twisted prime num");	
			}else{
				System.out.println(num+" is not a twisted prime num");
			}


		}else{
			System.out.println(num+" is not a  prime num");
		}
	}

	}
