import java.util.Scanner;
class student
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your name");
		String name=sc.next();
        System.out.println("enter your age");
		int age=sc.nextInt();
		System.out.println("enter your gender");
		char gender=sc.next().charAt(0);
		System.out.println("enter your degree");
		String degree=sc.next();
		System.out.println("enter your stream");
		String stream=sc.next();
		System.out.println("enter your yop");
		int yop=sc.nextInt();
		System.out.println("enter your CGPA");
		double CGPA=sc.nextDouble();
		System.out.println("enter your passresult");
		boolean passresult=sc.nextBoolean();
		System.out.println("enter phone number");
		long pn=sc.nextLong();
		System.out.println("\nname: "+name+" \nage: "+age+" \ngender: "+gender+" \ndegree: "+degree+" \nstream: "+stream+" \nyop: "+yop+" \nCGPA: "+CGPA+" \npassresult: "+passresult );
		System.out.println("phone number: "+pn);
		}
}
