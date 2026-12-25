package methodexamples.examples;

public class DogExample {

    //case 1
    void bark() {
        System.out.println("Woof!");
    }

    //case 2
    void feed(String food) {
        System.out.println("Eating " + food);
    }

    //case 3
    int getLegs() {
        return 4;
    }

    //case 4
    String fullNameOfDog(String dogName, String ownerName) {
        return dogName + " belongs to " + ownerName;
    }

}

