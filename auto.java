import java.util.Scanner;
class auto
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number");
		int num=sc.nextInt();
		int temp=num;
		int square=num*num;
		
		int div=1;

		while(num>0)
		{

			div=div*10;
			num=num/10;
		}
		int ld=square%div;
		if(temp==ld)
		{
			System.out.println("auto");
			
		}else{
System.out.println(" not a auto");}

			
	}
}
