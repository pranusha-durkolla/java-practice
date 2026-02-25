import java.util.Scanner;
class Loginpage
 
{
	public static void main(String[] args) 
	{
		
		String username="pranusha";
		String password=123;
        Scanner sc=new Scanner(System.in);
		
		System.out.println("enter valid ID1");
		String validID=sc.next();
		System.out.println("enter valid PASSWORD2");
		String validPW=sc.next();
		
		if(username.=(validID) && password.=(validPW))
		{
			System.out.println("access granted");
		}
			else
		{
		System.out.println("access is not granted");
		}
		}
}
