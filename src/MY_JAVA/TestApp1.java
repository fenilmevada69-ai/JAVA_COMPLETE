import java.util.Scanner;
public class TestApp1 
{
	public static void main(String args[]) 
	{	
		//Scanner - Object
		Scanner sc = new Scanner(System.in);
		float x,y,ans;
		System.out.println("Enter x : ");
		x = sc.nextFloat();
		System.out.println("Enter y : ");
		y = sc.nextFloat();
		ans = x + y;
		System.out.println("x : " + x);
		System.out.println("y : " + y);
		System.out.println("Addition is : " + ans);
		sc.close();
	}
}