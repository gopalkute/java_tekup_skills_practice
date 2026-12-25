package methodexamples.examples;

public class BankAccountExample {

    //case 1
    void showBankName() {
        System.out.println("State Bank of India");
    }

    //case 2
    void deposit(double amount) {
        System.out.println("Deposited: " + amount);
    }

    //case 3
    double getInterestRate() {
        return 4.5;
    }

    //case 4
    double calculateBalance(double current, double added) {
        return current + added;
    }
}
