import java.util.Scanner;
class perfect_num

{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter num");
		int num=sc.nextInt();
		int sum=0;
		
		for(int i=1;i<=(num/2);i++)
		{
			if(num%i==0)
			
			{	
			sum=sum+i;
			}
		}
			
			
			if(sum==num)
			{
				System.out.println("is a perfect num "+num);
			}
				else
				{
					System.out.println("is not a perfect num"+num);
				}


	}
}
