package methodexamples.examples;

public class UserAuthExample {

    //case 1
    void logout() {
        System.out.println("User logged out");
    }

    //case 2
    void loginUser(String username) {
        System.out.println("Logged in as " + username);
    }

    //case 3
    boolean isUserActive() {
        return true;
    }

    //case 4
    boolean checkPassword(int enteredPassword, int actualPassword) {
        return enteredPassword == actualPassword;
    }
}
