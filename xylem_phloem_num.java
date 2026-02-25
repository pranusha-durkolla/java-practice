import java.util.Scanner;
class xylem_phloem_num
{

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number value");
		int num=sc.nextInt();
		int temp=num;
		int ld1=num%10;
		int sum=0;
		num=num/10;
		
		//System.out.println("sum of the mean values: "+temp);
		while(num>=10)
		{
			int ld=num%10;
			sum=sum+ld;
			
			num=num/10;
		}
		int sum2=ld1+num;
		System.out.println("sum of mean of digit: "+sum);
		System.out.println("sum of the extreme values: "+ sum2);
		
		if(sum==sum2)
	{
			System.out.println(" xylem number: "+ temp);
	}
	else
		{
		System.out.println("phloem number "+ temp );
	}

}
}

