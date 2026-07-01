import java.util.Random;

public class Demane {
    public static void main(String[] args) {
        int heads = 0, tails = 0;
        System.out.println("Tossing a coin...");
        
        Random random = new Random();
        
        for (int i = 0; i < 3; i++) {
            // カッコで囲むことで、先に足し算（1〜3）を行います
            System.out.print("Round " + (i + 1) + ": ");
            
            int coin = random.nextInt(10);
            if (coin < 5) {
                System.out.println("Heads");
                heads++;
            } else {
                System.out.println("Tails");
                tails++;
            }
        }
        
        System.out.println("Heads: " + heads + ", Tails: " + tails);
    }
}