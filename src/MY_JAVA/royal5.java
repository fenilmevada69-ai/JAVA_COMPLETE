import java.util.Scanner;

public class royal5 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int math, sci, ss;

        System.out.print("Enter marks of Maths: ");
        math = sc.nextInt();

        System.out.print("Enter marks of Science: ");
        sci = sc.nextInt();

        System.out.print("Enter marks of SS: ");
        ss = sc.nextInt();


        if (math > sci) {
		if(math > ss)
		{
	            System.out.println("maths has highest marks : " + math);
        	}
		else 
		{
	            System.out.println("ss has highest marks : " + ss);		
		}
	}
	else 
	{
		if(sci > ss) 
		{
	            System.out.println("science has highest marks : " + sci);
		}
		else
		{	
	            System.out.println("ss has highest marks : " + ss);
		}
	}
	sc.close();
    }
}