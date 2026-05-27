package Oops;


public class fraction {

    public static int gcd(int a, int b) {
        int hcf = 0;
        for (int i = Math.min(a, b); i >= 1; i--) {
            if (a % i == 0 && b % i == 0) {
                hcf = i;
                break;
            }
        }
        return hcf;
    }

    public static class Fraction {
        int num;
        int den;
        double frac;

        public Fraction(int num, int den) {
            this.num = num;
            this.den = den;
            this.simplify();
        }

        public void simplify() {
            int hcf = gcd(num, den);
            this.num /= hcf;
            this.den /= hcf;
        }
    }

    public static void main(String[] args) {
        Fraction f1 = new Fraction(7, 21);
        System.out.println(f1.num + "/" + f1.den);
        System.out.println(f1.num + "/" + f1.den);
    }
}