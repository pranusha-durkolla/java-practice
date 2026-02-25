import java.util.Scanner;
class binary_to_decimal
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter binary number");
int binary=sc.nextInt();//25
int sum=0;
int power=0;
		
		while(binary>0)
		{
			int ld=binary%10;//25%2=1
			if(ld==1)
			{
				int expo=1;
				for(int i=1;i<=power;i++)
				{
					expo=expo*2;
				}
				sum=sum+expo;
			}
			power++;
			binary=binary/10;
		}
		System.out.println(sum);
	}
}
