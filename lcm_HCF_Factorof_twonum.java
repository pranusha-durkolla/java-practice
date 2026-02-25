//lcm*hcf=num1*num2
import java.util.Scanner;

class lcm_HCF_Factorof_twonum
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter num1");
		int num1=sc.nextInt();
		System.out.println("enter num2");
		int num2=sc.nextInt();
		int range=0;
		if(num1<num2)
		{
			range=num1;
		}else{
			range=num2;
		}
        
		int hcf=0;
		for(int i=1;i<=range;i++)
		{
			if(num1%i==0&&num2%i==0)//4,8
			{
				hcf=i;//1,2
			
		
			}

			System.out.println(i);
			
         }
		 System.out.println(" common factor of numbers is "+hcf);
		 int a=num1*num2;
		 int lcm=a/hcf;
		 System.out.println(" lcm "+lcm);
		 int b=lcm*hcf;
		 
		

		 
	}
}