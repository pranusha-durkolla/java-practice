import java.util.Scanner;
class expo 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n");
		int num=sc.nextInt();
		int temp=num; //151
		int count=0;
		
		while(num>0)//151>0 //15>0 //5>0
		{
			 
			count++;//1 //2 //3 
			num=num/10;//151/10=15 //15/10=5 //5/10=0 loop exits
		}
		int expo=1;
		for(int i=1;i<=count;i++)//count=2
		{
			
			expo=expo*temp;
		}
			System.out.println("enter r"+expo);

	}
}
