import java.util.Scanner;
public class royal2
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
		else
 		{
			System.out.println(a + " is a negative number");
		}	
		sc.close();
	}
}