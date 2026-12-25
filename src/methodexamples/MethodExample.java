package methodexamples;

public class MethodExample {

    //example of case 1//
    //void methodName(){} method
    void sayHello(){
        System.out.println("hello");
    }

    //example of case 2//
    //void methodName(parameters){} method
    void showName(String name){
        System.out.println("hello "+name);
    }

    //example of case 3//
    //int(other than void return type) methodName(){} method
    int random(){
        return 101;
    }

    //example of case 4//
    //int(other than void return type) methodName(parameters){} method
    int addition(int a, int b){
        return a + b;
    }
}
