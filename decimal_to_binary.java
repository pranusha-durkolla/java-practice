import java.util.Scanner;
class decimal_to_binary
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter decimal number");
int num=sc.nextInt();//25
		int binary=0;
		int place=1;
		while(num>0)
		{
			int rem=num%2;//25%2=1
			binary=binary+(rem*place);//0+1*1=1
			place=place*10;
			num=num/2;//25/2=12
		}
		int temp=binary;
System.out.println(binary);
	}
}
//to find evil number(evil number==no.on '1' in num is even is called evil num)
int count=0;
while(binary>0)
		{
	int ld=binary%10;
	if(ld==1)
			{count++;}
	binary=binary/10;
		}
		if(count%2==0)
		{
			System.out.println("evil num");
		}else{
			System.out.println("not a evil num");
		}

	}
}*/
