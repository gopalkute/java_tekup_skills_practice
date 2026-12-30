package tasks;

public class SwapWithoutVariable {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        System.out.println("before swap => a = "+a+", b = "+b);

        //using addition and subtraction
        a = a + b;  //a = 10 + 20 = 30 now a = 30
        b = a - b;  //b = 30 - 20 = 10 now b = 10
        a = a - b;  //a = 30 - 10 = 20 now a = 20

        //using xor operations
//        a = a ^ b; // a becomes 30 (01010 ^ 10100 = 11110)
//        b = a ^ b; // b becomes 10 (11110 ^ 10100 = 01010)
//        a = a ^ b; // a becomes 20 (11110 ^ 01010 = 10100)

        System.out.println("after swap => a = "+a+", b = "+b);

    }
}
