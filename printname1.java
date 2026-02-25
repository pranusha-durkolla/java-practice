import java.util.Scanner;
class printname1
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("name");
		String name=sc.next();
		System.out.println("no.of tymes");
		int num=sc.nextInt();
		int i=0;
		while(i<=num)
		{
			System.out.println("name:"+i + num);
			i++;
		}
	}
}
