import java.util.Scanner;

public class PasswordCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String correctPassword = "java123";
        String userInput;

        do {
            System.out.print("Enter password: ");
            userInput = scanner.nextLine();

            if (!userInput.equals(correctPassword)) {
                System.out.println("Incorrect password! Try again.\n");
            }
        } while (!userInput.equals(correctPassword));

        System.out.println("Access Granted!");
        scanner.close();
    }
}