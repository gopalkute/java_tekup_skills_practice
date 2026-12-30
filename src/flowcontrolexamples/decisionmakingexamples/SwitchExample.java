package flowcontrolexamples.decisionmakingexamples;

public class SwitchExample {
    public static void main(String[] args) {
        int dayOfWeek = 8;

        //syntax
        //the variable value is matched to case value
        //    - that case block of code executes and breaks
        //    *don't forgot to add break at each case last line*
        //if no matching case then default block of code executed
        // the default block is optional
        //switch(variable on which we want to add cases){
        //  case value1: code/logic
        //      break;
        //  case value2: code/logic
        //      break;
        //  default: code/logic
        // }

        switch (dayOfWeek) {
            case 1:
                System.out.println("today is sunday");
                break;
            case 2:
                System.out.println("today is monday");
                break;
            case 3:
                System.out.println("today is tuesday");
                break;
            case 4:
                System.out.println("today is wednesday");
                break;
            case 5:
                System.out.println("today is thursday");
                break;
            case 6:
                System.out.println("today is friday");
                break;
            case 7:
                System.out.println("today is saturday");
                break;

        }
    }
}
