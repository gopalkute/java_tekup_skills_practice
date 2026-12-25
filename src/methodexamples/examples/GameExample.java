package methodexamples.examples;

public class GameExample {

    //case 1
    void jump() {
        System.out.println("Player jumped");
    }

    //case 2
    void takeDamage(int points) {
        System.out.println("Lost " + points + " HP");
    }

    //case 3
    int getMaxLives() {
        return 3;
    }

    //case 4
    int updateScore(int currentScore, int bonus) {
        return currentScore + bonus;
    }
}
