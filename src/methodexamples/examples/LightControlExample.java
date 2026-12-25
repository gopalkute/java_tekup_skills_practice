package methodexamples.examples;

public class LightControlExample {

    //case 1
    void turnOn() {
        System.out.println("Light is ON");
    }

    //case 2
    void setBrightness(int level) {
        System.out.println("Brightness: " + level);
    }

    //case 3
    int getVoltage() {
        return 220;
    }

    //case 4
    boolean isBrightEnough(int current, int required) {
        return current >= required;
    }
}
