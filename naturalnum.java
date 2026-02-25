//WAP 1st n natural num
import java.util.Scanner;
class naturalnum
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("num");
		int num=sc.nextInt();
        System.out.println("first "+num+" natural num");
		int i=1;
		while(i<=num)
		{
			System.out.println("numbers:"+i);
			i++;
		}
	}
}
