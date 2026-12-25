package operatorexamples;

public class ShiftExample {
    public static void main(String[] args) {
        byte a = 3;
        System.out.println("a = "+(a));

        //(<<) always fill zero(0) to right
        System.out.println("a << 1 = "+(a<<1));

        //(>>) always copy the sign bit (0 if positive, 1 if negative)
        System.out.println("a >> 1 = "+(byte)(a>>1));

        //(>>>) always fill zero(0) on left side
        System.out.println("a >>> 1 = "+(byte)(a>>>1));

    }
}
