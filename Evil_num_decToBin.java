import java.util.Scanner;
class Evil_num_decToBin
{
	public static int decimalToBinary(int num)
	{
		int binary=0; 
		//int count=0;
		int place=1;
		while(num>0)
		{
			int rem=num%2;
			/*if(rem==1)
			{
				count++;
			}*/
			binary=binary+(rem*place);
			place=place*10;
			num=num/2;
		}
		return binary;
	}
public static int count(int binary)
{int count=0;
while(binary>0)
		{
	int ld=binary%10;
	if(ld==1)
			{count++;}
	binary=binary/10;
		}
		return count;
}
		
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter decimal number");
int num=sc.nextInt();

int temp=num;
System.out.println(temp);
int binary=decimalToBinary(num);
int evil=count(binary);
if(evil%2==0)
		{
	System.out.println("evil num??");
		}else{
			System.out.println("not evil num");
		}


		


		


	}
}
