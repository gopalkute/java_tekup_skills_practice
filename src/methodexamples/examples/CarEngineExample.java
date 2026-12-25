package methodexamples.examples;

public class CarEngineExample {

    //case 1
    void startEngine() {
        System.out.println("Engine started");
    }

    //case 2
    void setSpeed(int speed) {
        System.out.println("Speed set to " + speed);
    }

    //case 3
    int getGearCount() {
        return 6;
    }

    //case 4
    int calculateDistance(int speed, int time) {
        return speed * time;
    }
}
