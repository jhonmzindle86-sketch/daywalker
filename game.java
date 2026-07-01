import java.util.Scanner;

public class game {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = "";
        while (!input.equalsIgnoreCase("banana")) {
            System.out.print("Say the magic word: ");
            input = sc.nextLine();
        }
        System.out.println("Correct! You may pass.");
        sc.close();
    }
}