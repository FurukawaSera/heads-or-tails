import java.util.Scanner;
import java.util.Random;

public class CoinToss {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Who are you?");
        System.out.print("> ");
        String name = scanner.nextLine();
        System.out.println("Hello, " + name + "!");

        Random random = new Random();
        int heads = 0;
        int tails = 0;

        System.out.println("Tossing a coin...");

        for (int i = 1; i <= 3; i++) {
            boolean isHeads = random.nextBoolean();

            if (isHeads) {
                heads = heads + 1;
                System.out.println("Round " + i + ": Heads");
            } else {
                tails = tails + 1;
                System.out.println("Round " + i + ": Tails");
            }
        }

        System.out.println("Heads: " + heads + ", Tails: " + tails);

        if (heads > tails) {
            System.out.println(name + " won!");
        } else {
            System.out.println(name + " lost!");
        }
    }
}
