package operatorexamples;

public class TernaryExample {
    public static void main(String[] args) {
        int age = 19;
        boolean canIVote = (age > 18) ? true : false;
        System.out.println("age = "+age+" , can i vote = "+canIVote);
    }
}
