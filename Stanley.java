import java.util.Scanner;

public class Stanley {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("What do i call you? ");
        String name = scanner.nextLine(); //variable
        System.out.println("Hello, " + name + "!");
        scanner.close();

        Scanner input = new Scanner(System.in);
        System.out.print("how old are you? ");
        int number = input.nextInt();
        System.out.println("damm, you look " + (number * 2));
        input.close();
    }
}