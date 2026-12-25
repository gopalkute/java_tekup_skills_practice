package objectexamples;

public class PhoneExample {
    int ram;
    int storage;
    String processor;

    void call(int number){
        System.out.println("calling to "+number);
    }

    void torchOn(){
        System.out.println("torch is on");
    }

    void setBrightness(int value){
        System.out.println("brightness set to "+value);
    }

    public static void main(String[] args) {

        //creating object of PhoneExample class
        PhoneExample phone1 = new PhoneExample();

    }
}
