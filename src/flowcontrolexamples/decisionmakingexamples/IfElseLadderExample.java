package flowcontrolexamples.decisionmakingexamples;

public class IfElseLadderExample {
    public static void main(String[] args) {
        int marks = 34;

        if (marks > 100 || marks < 0) {
            System.out.println("invalid marks! please enter correct marks");
        } else if (marks >= 90) {
            System.out.println("congratulation, you are passed with A+ grade");
        } else if (marks >= 75) {
            System.out.println("congratulation, you are passed with A grade");
        } else if (marks >= 65) {
            System.out.println("congratulation, you are passed with B grade");
        } else if (marks >= 50) {
            System.out.println("congratulation, you are passed with C grade");
        } else if (marks >= 35) {
            System.out.println("congratulation, you are passed with D grade");
        } else {
            System.out.println("sorry, you are failed! try again");
        }

//        if(marks >= 90 && marks <= 100){
//            System.out.println("congratulation, you are passed with A+ grade");
//        } else if(marks >= 75 && marks < 90){
//            System.out.println("congratulation, you are passed with A grade");
//        } else if(marks >= 65 && marks < 75){
//            System.out.println("congratulation, you are passed with B grade");
//        } else if(marks >= 50 && marks < 65){
//            System.out.println("congratulation, you are passed with C grade");
//        } else if(marks >= 35 && marks < 50){
//            System.out.println("congratulation, you are passed with D grade");
//        } else if(marks >= 0 && marks < 35){
//            System.out.println("sorry, you are failed! try again");
//        } else {
//            System.out.println("invalid marks! please enter correct marks");
//        }
    }
}
