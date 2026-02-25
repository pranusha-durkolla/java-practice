import java.util.Scanner;
class employeee
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter employee name");
		String name=sc.next();
		System.out.println("enter employee age");
		int age=sc.nextInt();
		System.out.println("enter employee gender");
        char gender=sc.next().charAt(0);
		System.out.println("enter employee designation");
		String designation=sc.next();
		System.out.println("enter employee salary");
		int salary=sc.nextInt();
		System.out.println("enter employee ID");
		String ID=sc.next();
		System.out.println("enter employee company");
		String company=sc.next();
		System.out.println("\nname:"+name+" \nage:"+age+" \ngender:"+gender+" \ndesignation:"+desination+" \nsalary:"+salary+" \nID:"+ID+" \ncompany:"+company);

	}
}
