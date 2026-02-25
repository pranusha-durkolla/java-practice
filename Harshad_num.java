import java.util.Scanner;
class  Harshad_num
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
        System.out.println("enter num");
		int num=sc.nextInt();
		int sum=0;
		int temp=num;
		while(num>0)
		{
			int ld=num%10;
			sum=sum+ld;
			num=num/10;
	}
	if(temp%sum==0)
		{
		System.out.println(temp+" is a harshad number");
		}
		else
		{System.out.println(temp+" is not a harshad number");
		}

}
}
