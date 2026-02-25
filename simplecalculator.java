/*import java.util.Scanner;
class simplecalculator 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("select the type of operator...\n1.addition\n2.substracti");

		System.out.println("enter num");
		int num=sc.nextInt();
		System.out.println("enter num1");
		int num1=sc.nextInt();
		System.out.println("enter num2");
		int num2=sc.nextInt();
		 int sum=num1+num2;
		 int sub=num1-num2;
		 int mul=num1*num2;
		int div=num1/num2;
		int mod=num1%num2;
		
		
		switch(num)
		{
			case 1: {
				System.out.println(sum+"sum");
			    
			}break;
			case 2: System.out.println(sub+"sub"); break;
			case 3: System.out.println(mul+"mul"); break;
			case 4: System.out.println(div+"div"); break;
			case 5: System.out.println(mod+"mod"); break;
			
			default : System.out.println("default case..");
		}
	}
}*/
import java.util.Scanner;
class simplecalculator 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("select the type of operator...\n1.addition\n2.substraction\n3.multiplication\n4.division\n5.modulous");

		System.out.println("enter option");
		int num=sc.nextInt();
		
		
		
		switch(num)
		{
			case 1: {
				System.out.println("enter the num1");
				int n1=sc.nextInt();
				System.out.println("enter the num2");
				int n2=sc.nextInt();
				System.out.println(n1+n2+"sum");
				}break;
			case 2: {
				System.out.println("enter the num1");
				double n1=sc.nextDouble();
				System.out.println("enter the num2");
				double n2=sc.nextDouble();
				System.out.println(n1-n2+"sub"); 
			}break;
			case 3: {
				System.out.println("enter the num1");
				double n1=sc.nextDouble();
				System.out.println("enter the num2");
				double n2=sc.nextDouble();
				System.out.println(n1*n2+"mul");
			}break;
			case 4:{
				System.out.println("enter the num1");
				double n1=sc.nextDouble();
				System.out.println("enter the num2");
				double n2=sc.nextDouble();
				System.out.println(n1/n2+"div"); 
			}break;
			case 5: {
				System.out.println("enter the num1");
				double n1=sc.nextDouble();
				System.out.println("enter the num2");
				double n2=sc.nextDouble();
				System.out.println(n1%n2+"mod"); 
			}break;
			
			default : System.out.println("default case..");
		}
	}
}

