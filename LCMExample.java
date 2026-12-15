import java.util.Scanner;

public class LCMExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();

        if (num1 == 0 || num2 == 0) {
            System.out.println("LCM is 0.");
        } else {
            int a = Math.abs(num1);
            int b = Math.abs(num2);

            // Step 1: Find GCD using Euclidean algorithm
            while (b != 0) {
                int temp = b;
                b = a % b;
                a = temp;
            }
            int gcd = a;

            // Step 2: Calculate LCM using GCD
            int lcm = Math.abs(num1 * num2) / gcd;

            System.out.println("LCM of " + num1 + " and " + num2 + " is: " + lcm);
        }

        scanner.close();
    }
}