import java.util.Scanner;

class Armstrong_num

{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter num");
		int num=sc.nextInt();
		
		int temp=num;
		int temp2=num;
		int sum=0;
		int count=0;
		while(temp>0)
		{
			
			count++;
			temp=temp/10;
			}
			
			while(num>0)
		{
			int ld=num%10;
			int expo=1;
		for(int i=1;i<=count;i++)//count=3
		{
			
			expo=expo*ld;

		}
		sum=sum+expo;
		num=num/10;
		}
		
			if(sum==temp2)
		{
				System.out.println("armstrong");
		}else{
			System.out.println("not armstrong");
		}


	}
}