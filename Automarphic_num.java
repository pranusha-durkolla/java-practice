import java.util.Scanner;

class Automarphic_num

{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter num");
		int num=sc.nextInt();
		int square=num*num;
		int temp=num;
		System.out.println("square "+square);
		int count=0;
		while(num>0)
		{
			count++;
			num=num/10;
			}
			int div=1;
			for(int i=1;i<=count;i++)
		{
				div=div*10;
		}
		
		
			int ld=square%div;
			System.out.println("ld "+ld);

			
			
			
		if(temp==ld)
		{
			System.out.println("auto num");
		}else{
			System.out.println("not a auto num");
		}


	}
}
