import java.util.Scanner;

public class GCDExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();

        // Store original values for printing later
        int a = Math.abs(num1);
        int b = Math.abs(num2);

        // Euclidean algorithm
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        System.out.println("GCD of " + num1 + " and " + num2 + " is: " + a);
        scanner.close();
    }
}