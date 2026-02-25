
import java.util.Scanner;
class  Nth_Series_palindrome_num
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int n=sc.nextInt();
		int countpalin=0;
		for(int i=1; ;i++)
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
				
				countpalin++;
			}
			
			//termination condition
			if(countpalin==n)
			{
				System.out.println(i);
				break;
			}


	}

}
}
