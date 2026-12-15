import java.util.Scanner;

public class SeriesSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of terms (n): ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Please enter a positive integer.");
        } else {
            // First term is 1
            double sum = 1.0;

            // Loop from the 2nd term up to n
            for (int i = 2; i <= n; i++) {
                sum += (double) i / Math.pow(2, i);
            }

            System.out.println("Sum of the series up to " + n + " terms is: " + sum);
        }

        scanner.close();
    }
}