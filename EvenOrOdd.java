import java.util.Random;

public class EvenOrOdd {

    public static void main(String[] args) {

        Random randomPatil = new Random();

        int numberPatil = randomPatil.nextInt(100) + 1;

        System.out.println("Generated number: " + numberPatil);

        if (numberPatil % 2 == 0) {
            System.out.println("The number is EVEN.");
        } else {
            System.out.println("The number is ODD.");
        }

    }
}