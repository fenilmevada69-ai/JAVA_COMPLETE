import java.util.Scanner;
public class royal12 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.print("Enter n: ");
        n = sc.nextInt();
        sc.nextLine();
        Emp[] e = new Emp[n];
        for(int i=0; i<n; i++) {
            e[i] = new Emp();
            e[i].scanData(sc);
        }
        for(int i=0; i<n; i++) {
            e[i].printData();
        }
        sc.close();
    }
}