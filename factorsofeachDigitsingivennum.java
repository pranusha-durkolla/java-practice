import java.util.Scanner;
class factorsofeachDigitsingivennum
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter m");
		int fact=1;
		int m=sc.nextInt();
		while(m>0)
		{
			//extract the last number
			int ld=m%10;
            System.out.println("the factors of "+ld+":-");
			for(int i=1;i<=ld;i++)
		{
			if(ld%i==0)
			
			
			{
			System.out.println("factor of numbers"+ m +"is "+i);
			}
         }
			
			//remove the last digit
			m=m/10;
			
		}
		
	

	}

}


		
		
		
		

