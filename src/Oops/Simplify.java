package Oops;

public class Simplify {

//    public static Fraction add(Fraction f1, Fraction f2) {
//        int n = (f1.num * f2.den) + (f2.num * f1.den);
//        int d = f1.den * f2.den;
//        Fraction f3 = new Fraction(n, d);
//        return  f3;
//    }

    public static void add(Fraction f1, Fraction f2) {
        int n = (f1.num * f2.den) + (f2.num * f1.den);
        int d = f1.den * f2.den;
        f1.num = n;
        f1.den = d;
    }

    //Class
    public static class Fraction {
        public int num;
        public int den;

        Fraction(int num, int den) {
            this.num = num;
            this.den = den;
            this.simplify();
        }

        public void printDetails() {
            System.out.println(this.num + "/" + this.den);
        }

        public void simplify() {
            int hcf = gcd();
            this.num /= hcf;
            this.den /= hcf;
        }

        public int gcd() {
            int hcf = 0;
            int a = this.num;
            int b = this.den;
            for (int i = Math.min(a, b); i >= 1; i--) {
                hcf = i;
                break;
            }
            return hcf;
        }
    }

    //Main Function
    public static void main(String[] args) {
        Fraction f1 = new Fraction(35, 21);
        Fraction f2 = new Fraction(7, 3);
        f1.printDetails();
        add(f1, f2);
        f1.printDetails();
    }

}