package operatorexamples;

public class TypeCompareExample {
    public static void main(String[] args) {
        Object name = "Gopal";
        System.out.println(name.getClass().getName());
        System.out.println(name instanceof Object);
    }
}
