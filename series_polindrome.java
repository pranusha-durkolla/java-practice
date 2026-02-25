import java.util.Scanner;
class series_polindrome 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);                     //if(rev==num)
		System.out.println("enter n value");
		int n=sc.nextInt();
		int count=0;
		for(int i=1;true;i++)
		{
			int num=i;
			int rev=0;
			while(num>0)
			{
				int ld=num%10;
				rev=(rev*10)+ld;
               
				num=num/10;
			}
			if(rev==i)
			{
               System.out.println(i);
				count++;
			}

			
			if(count==n)
			{System.out.println(i);
			break;
			}



	}
}
}
