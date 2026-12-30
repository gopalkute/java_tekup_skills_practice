package flowcontrolexamples.decisionmakingexamples;

public class IfElseExample {
    public static void main(String[] args) {
        int age = 20;

        //syntax
        //if condition is true => if block executes
        //if condition is false => else block executes
        //if(condition which return boolean value){
        //  //code or logic
        //} else{
        //  //else block logic
        // }
        if(age >= 18){
            System.out.println("you can vote");
        } else{
            System.out.println("you cannot vote");
        }
    }
}
