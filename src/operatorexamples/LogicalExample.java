package operatorexamples;

public class LogicalExample {
    public static void main(String[] args) {
        int a = 10;
        int b = 30;
        int c = 20;
        boolean isValid = true;

        System.out.println("a = "+a+" , b = "+b+" , c = "+c+" , isValid = "+isValid);
        System.out.println("a > b && a < c => "+(a > b && a < c));
        System.out.println("a > b || a < c => "+(a > b || a < c));
        System.out.println("!isValid => "+(!isValid));
    }
}
