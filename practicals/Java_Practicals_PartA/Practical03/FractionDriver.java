public class FractionDriver {
    public static void main(String[] args) {
        Fraction a = new Fraction(1,2), b = new Fraction(2,4), c = new Fraction(3,6);
        System.out.println(a + " " + b + " " + c);
        System.out.println("All equal: " + (a.equals(b) && b.equals(c)));
    }
}
