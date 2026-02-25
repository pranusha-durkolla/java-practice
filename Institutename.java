import java.util.Scanner;
class coursedetails
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter coursename");
		String coursename=sc.next();
		System.out.println("enter courseduration ");
		int courseduration=sc.nextInt();
		
		System.out.println("enter coresubject");
		String coresubject=sc.next();
		
		
		System.out.println("============coursename============");

		
		System.out.println("\ncoursename: "+coursename+" \ncourseduration: "+courseduration+" \ncoresubject: "+coresubject);
	}
}