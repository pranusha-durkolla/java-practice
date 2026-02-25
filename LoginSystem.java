import java.util.Scanner;
 class LoginSystem {
    public static void main(String[] args) {
        // Predefined username and password
        String correctUsername = "admin";
        String correctPassword = "1234";

        Scanner scanner = new Scanner(System.in);

        // Ask user for input
        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        // Conditional check
        if (username.equals(correctUsername) && password.equals(correctPassword)) {
            System.out.println("Access granted");
        } else {
            System.out.println("Access denied");
        }

        scanner.close();
    }
}