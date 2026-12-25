package methodexamples.examples;

public class FoodOrderExample {

    //case 1
    void confirmOrder() {
        System.out.println("Order confirmed");
    }

    //case 2
    void orderItem(String item) {
        System.out.println("Ordered: " + item);
    }

    //case 3
    int getDeliveryTime() {
        return 30;
    }

    //case 4
    int splitBill(int totalBill, int friends) {
        return totalBill / friends;
    }
}
