kiimport java.util.Scanner;

public class Login {

    private static final String CORRECT_USERNAME = "sarah";
    private static final String CORRECT_PASSWORD = "5059";

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            int attempts = 3;
            //  while loop for reapeating login attempts
            while (attempts > 0) {
                //inputing username and password
                System.out.println("Enter username");
                String username = scanner.nextLine();
                
                System.out.println("Enter password: ");
                String password = scanner.nextLine(); // NetBeans-compatible input
                
                // Hidden password displayed with *
                System.out.print("Password entered: ");
                for (int i = 0; i < password.length(); i++) {
                    System.out.print("*");
                }
                System.out.println();
                
                if (username.equals(CORRECT_USERNAME) && password.equals(CORRECT_PASSWORD)) {
                    System.out.println(" Login successful! Welcome " + username);
                    break;
                }
                else {
                    attempts--;
                    System.out.println(" ERROR!!!! invalid username and password.");
                    System.out.println("Remaining attempts: " + attempts);
                }
                
                if (attempts == 0) {
                    System.out.println("  User account has been blocked. Too many failed attempts.");
                }
            }
        }
    }
}
