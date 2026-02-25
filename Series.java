import java.util.Scanner;
class Series   
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n value");
		int n=sc.nextInt();
		int sum=n+n-1;
		System.out.println(sum);
		}
}
