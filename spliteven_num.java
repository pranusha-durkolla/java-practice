import java.util.Scanner;

class spliteven_num

{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter num");
		int num=sc.nextInt();
		
		int temp=num;
		int temp1=num;
	    int count=0;
		while(temp>0)
		{
		    count++;
			temp=temp/10;
			}
			if(count%2==0)
		{
		int div=1;
		for(int i=1;i<=count/2;i++)
			{
			div=div*10;
			}
			
			int firsthalf=temp1/div;
			int secondhalf=temp1%div;
			
			System.out.println("even "+firsthalf+"and"+secondhalf);

			}else{
			System.out.println("not even "+count);
			}
	}
}
	