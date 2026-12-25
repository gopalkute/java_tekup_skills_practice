package operatorexamples.problems;

public class PracticeFirst {


    public static void main(String[] args) {

        //q1
//        int x = 5;
//        boolean res = (x > 10) & (++x > 5);
//        System.out.println("res: " + res + ", x: " + x);

        //q2
//        int y = 5;
//        boolean res = (y == 5) | (++y > 10);
//        System.out.println("res: " + res + ", y: " + y);

        //q3
//        boolean a = true;
//        boolean b = true;
//        boolean c = false;
//        System.out.println((a ^ b) + " " + (a ^ c));

        //q4
//        String text = null;
//        boolean isValid = (text != null) && (text.length() > 0);
//        System.out.println("isValid: " + isValid);

        //q5
//        int a = 10, b = 0;
//        if (b == 0 || (a / b > 2)) {
//            System.out.println("Safe execution");
//        } else {
//            System.out.println("Unsafe execution");
//        }

        //q6
//        boolean flag = false;
//        if (flag = true || false) {
//            System.out.println("Inside if: " + flag);
//        }

        //q7
//        boolean result = true || false && false;
//        System.out.println("result: " + result);

        //q8
//        boolean isWeekend = true;
//        boolean isHoliday = false;
//
//        boolean expr1 = !(isWeekend || isHoliday);
//        boolean expr2 = !isWeekend && !isHoliday;
//        System.out.println(expr1 == expr2);

        //q9
//        boolean res = check("A", false) && check("B", true) || check("C", true);
//        System.out.println("-> " + res);

        //q10
//        boolean status = true;
//        status &= (5 > 10);
//        status |= (3 == 3);
//        status ^= true;
//        System.out.println("Final status: " + status);
    }

    static boolean check(String name, boolean val) {
        System.out.print(name + " ");
        return val;
    }
}
