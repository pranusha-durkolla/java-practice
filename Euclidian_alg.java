import java.util.Scanner;
class Euclidian_alg
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter num1");
		int num1=sc.nextInt();
		System.out.println("enter num2");
		int num2=sc.nextInt();
		
		while(num2>0)
		{
			int rem=num1%num2;
			num1=num2;
			num2=rem;
		
			}

			System.out.println("common factor: "+num1);
			
         }
		
	}
