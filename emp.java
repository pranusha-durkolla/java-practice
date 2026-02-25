import java.util.Scanner;
class emp
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter employeee name");
		String name=sc.next();
		System.out.println("enter employeee age");
		int age=sc.nextInt();
		System.out.println("enter employeee gender");
        char gender=sc.next().charAt(0);
		System.out.println("enter employeee designation");
		String designation=sc.next();
		System.out.println("enter employeee salary");
		int salary=sc.nextInt();
		System.out.println("enter employeee ID");
		String ID=sc.next();
		System.out.println("enter employee company");
		String company=sc.next();
		System.out.println("\nname: "+name+" \nage: "+age+" \ngender: "+gender+" \ndesignation: "+designation+" \nsalary: "+salary+" \nID: "+ID+" \ncompany: "+company );

	}
}