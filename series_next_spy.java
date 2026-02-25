import java.util.Scanner;                      //123----1+2+3=1*2*3--------6=6
class series_next_spy 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int n=sc.nextInt();
		
		for(int i=n+1;true;i++)
		{
			int num=i;
			int sum=0;
			int prod=1;
			while(num>0)
			{
				int ld=num%10;
				sum=sum+ld;
				prod=prod*ld;
				num=num/10;
			}
			if(sum==prod)
			{
				
               
				System.out.println(i);
				break;
			}

	}
}
}
