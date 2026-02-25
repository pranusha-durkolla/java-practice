import java.util.Scanner;

class perfect_square 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter num");
		int num=sc.nextInt();
		
		for(int i=1;i<=num;i++)
		{
			if(i*i==num)
			{
System.out.println("perfect square");
break;
			}
		
		else if(i*i>num)
		{
			System.out.println(" not a perfect square");
break;
		}
		}
		}
}
