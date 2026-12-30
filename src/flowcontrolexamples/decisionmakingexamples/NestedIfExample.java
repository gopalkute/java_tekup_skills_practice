package flowcontrolexamples.decisionmakingexamples;

public class NestedIfExample {
    public static void main(String[] args) {
        String email = "gopalkute02@gmail.com";
        String password = "112233";

        if (email.equals("gopalkute02@gmail.com")) {
            if (password.equals("112233")) {
                System.out.println("Login successful");
            } else {
                System.out.println("Login failed! email or password is incorrect");
            }
        } else {
            System.out.println("Login failed! email or password is incorrect");
        }
    }
}
