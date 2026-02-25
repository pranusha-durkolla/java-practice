import java.util.Scanner;
class primenumber
 {
	public static void main(String[] args) 
	{ 
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number");
		int n=sc.nextInt();
		for(int i=2;i<=n/2;i++)
			if(n%i==0)
        System.out.println("not a prime");	
		else
		System.out.println("is prime");
	}
}
