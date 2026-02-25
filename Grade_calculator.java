import java.util.Scanner;
class  Grade_calculator
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the num");
		int num=sc.nextInt();
		
		if(num>=90)
		{
			System.out.println(" grade A"+num);
		}
		else if(num>=80 && num<90)
		{
			System.out.println("grade B"+num);
		}
		else if(num>=70 && num<80)
		{
			System.out.println("grade C"+num);

		}
		else if(num>=50 && num<70)
		{
			System.out.println("grade D"+num);

		}
		else
		{
			System.out.println("fail"+num);
		}

	}
}