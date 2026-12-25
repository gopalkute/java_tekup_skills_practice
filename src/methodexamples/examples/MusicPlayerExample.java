package methodexamples.examples;

public class MusicPlayerExample {

    //case 1
    void play() {
        System.out.println("Playing music");
    }

    //case 2
    void setVolume(int vol) {
        System.out.println("Volume: " + vol);
    }

    //case 3
    int getMaxVolume() {
        return 100;
    }

    //case 4
    int totalDuration(int song1, int song2) {
        return song1 + song2;
    }
}
