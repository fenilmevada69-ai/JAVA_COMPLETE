import java.util.Scanner;
public class royal3
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		int a;
		System.out.print("Enter the number : ");
		a = sc.nextInt();
		if(a>0) 
		{
			System.out.println(a + " is a positive number");
		}
		else if(a<0)
 		{
			System.out.println(a + " is a negative number");
		}	
		else
 		{
			System.out.println(a + " is Zero");
		}
		sc.close();
	}
}