import java.util.Random;
import java.util.Scanner;

public class Demane {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int heads = 0, tails = 0;

        System.out.println("Who are you?");
        String name = scanner.nextLine();
        System.out.println("Hello, "+name+"!");
        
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
        if(heads>tails){
            System.out.println(name+" won!");
        }else{
            System.out.println(name+" lost...");
        }
    }
}
