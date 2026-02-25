
import java.util.Scanner;
class course
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter cousename ");
		String cousename=sc.next();
        System.out.println("enter courseduration ");
		int courseduration=sc.nextInt();
		

		System.out.println("enter coresubject");
		String coresubject=sc.next();
		System.out.println("enter Institutename");
		String Institutename=sc.next();
		System.out.println("======coursedetails========");
		System.out.println("\n cousename: "+cousename+" \ncourseduration: "+courseduration+" months"+" \ncoresubject: "+coresubject+" \nInstitutename: "+Institutename);
		}
}
