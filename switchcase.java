import java.util.Scanner;
class switchcase 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter value");
		char ch=sc.next().charAt(0);
		switch(ch)
		{
			case 'a': System.out.println("a case.."); break;
			case 'b': System.out.println("b case.."); break;
			case 'c': System.out.println("c case.."); break;
			case 'd': System.out.println("d case.."); break;
			case 'e': System.out.println("e case.."); break;
			case 'f': System.out.println("f case.."); break;
			default : System.out.println("default case..");
		}
	}
}
