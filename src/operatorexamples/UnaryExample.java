package operatorexamples;

public class UnaryExample {
    public static void main(String[] args) {
        int a = 200;
        int b = +200;
        int c = -200;
        boolean invert = !true;

        //pre-increment
        System.out.println("value of a before pre increment = "+a);
        ++a;
        System.out.println("value of a after pre increment = "+a);

        //post-increment
        System.out.println("value of a before post increment = "+a);
        a++;
        System.out.println("value of a after post increment = "+a);

        //pre-decrement
        System.out.println("value of a before pre decrement = "+a);
        --a;
        System.out.println("value of a after pre decrement = "+a);

        //post-decrement
        System.out.println("value of a before post decrement = "+a);
        a--;
        System.out.println("value of a after post decrement = "+a);

        System.out.println("a = "+a+" , b = "+b+" , c = "+c+" , invert = "+invert);
    }
}
