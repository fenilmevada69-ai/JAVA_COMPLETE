public class royal14 {
    public static void main(String[] args)
    {
        int x = 5;
        int y = 8;
        int z = 10;
        System.out.println("X is " + x);    //internally x converts into string
        System.out.println("Mast Cheeze " + x + y + z);
        System.out.println(x + y + z);
        System.out.println("" + x + y + z);
        System.out.println(x + "" + y + z);
        System.out.println(x + y + "" + z); //left to right and integer + text = text
    }    
}