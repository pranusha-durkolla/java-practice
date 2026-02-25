import java.util.Scanner;
class Whileloop
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the data");
        int data=sc.nextInt();
		i=0;
		while(i<=data)
		{
			System.out.println("name: "+data);
			i++;
		}
	}
}
