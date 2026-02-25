
class CoreMutiplication
{
	public static void table(int n)
	{
		for(int i=1;i<=10;i++)
		{
			int sum=n*i;

            System.out.println(n+"X"+i+"="+sum);
	}
	}
	public static void main(String[] args) 
	{
        table(6);
		table(9);
		table(10);
		System.out.println("____________ ");
	}
}

