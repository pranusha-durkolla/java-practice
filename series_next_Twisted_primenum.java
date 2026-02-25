import java.util.Scanner;
class series_next_Twisted_primenum 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);            //
		System.out.println("enter number");
		int num=sc.nextInt();
		if(int i=num+1; ;i++)
		{
			
			int count=0;
			if(num%i==0)
			{
				count++;
			}
		
			if(count==2)
		{
				while(num>0)
			{
					int ld=num%10;
					rev=rev*10+ld;
					num=num/10;

			}

			if(rev==i)
			{
				System.out.println(i);
				break;
			}
		}
		

		

	}
}
}
