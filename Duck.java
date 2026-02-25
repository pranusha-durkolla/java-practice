import java.util.Scanner;
class Duck 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number");
		int num=sc.nextInt();
		boolean isduck=false;
		int temp=num;

while(num>0)        //01230
		{
	int ld=num%10;
	
System.out.println(num);
	if(ld==0)
		{
		isduck=true;
		break;
		}
		num=num/10;
		}
		
		if(num>=1 && isduck==true)
		{
			System.out.println(temp+"duck number");
		}else{
			System.out.println(temp+"not duck number");
		}
	}
}
