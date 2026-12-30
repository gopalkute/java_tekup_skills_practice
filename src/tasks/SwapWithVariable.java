package tasks;

public class SwapWithVariable {
    public static void main(String[] args) {
        int a = 20;
        int b = 50;

        System.out.println("before swap => a = "+a+", b = "+b);

        /*
        * third variable used to swap two numbers
        * use 3rd variable(temp) to store 'a' variable value its like
        * making the backup of variable 'a' value then copy the
        * 'b' variable value into 'a' then copy the 3rd variable(temp)
        * value into 'b' variable because 3rd variable(temp) store
        * the 'a' variable's value
         */
        int temp = a; // Store a's value safely
        a = b;        // Overwrite a with b
        b = temp;     // Put original a into b

        System.out.println("after swap => a = "+a+", b = "+b);
    }
}
