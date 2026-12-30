package tasks;

public class MaxFromThree {
    public static void main(String[] args) {
        int a = 25;
        int b = 25;
        int c = 25;

        System.out.println("a = "+a+", b = "+b+", c = "+c);

// code 2
        if (a > b && a > c) {
            System.out.println("a is greater then b and c");
        } else if (b > a && b > c) {
            System.out.println("b is greater then a and c");
        } else if (c > a && c > b) {
            System.out.println("c is greater then a and b");
        } else if (a == b && a == c) {
            System.out.println("a, b and c has same values. ");
        } else if (a == b && a > c) {
            System.out.println("a and b are same and greater then c");
        } else if (b == c && b > a) {
            System.out.println("b and c are same and greater then c");
        } else {
            System.out.println("a and c are same and greater then b");
        }

// code 1
//     it prints a is greater not saying a and b are equal
//        if(a >= b && a >= c){
//            System.out.println("a is greater then b and c");
//        } else if(b >= a && b >= c){
//            System.out.println("b is greater then a and c");
//        } else {
//            System.out.println("c is greater then a and b");
//        }

    }
}
