import java.util.Scanner;

class Sunny_num
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter num");
		int num=sc.nextInt();

		
		for(int i=1;i<=num;i++)
		{
			
			if(i*i==num+1)
			{
System.out.println("perfect square");
System.out.println("sunny num");

break;
			}
		
		else if(i*i>num)
		{
			System.out.println(" not a perfect square");
			System.out.println(" not sunny num");
break;
		}
		}


			

	}
}
