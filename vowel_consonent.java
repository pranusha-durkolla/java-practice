import java.util.Scanner;
class vowel_consonent 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the letter to check vowel or consonent");
		char a=sc.next().charAt(0);
		
		if(a=='a'||a=='e'||a=='i'||a=='o'||a=='u'||a=='A'||a=='E'||a=='I'||a=='O'||a=='U')
		{
			System.out.println("vowel "+a);
		}
		else
		{
			System.out.println(" consonent "+a);
		}
			
	}
}
