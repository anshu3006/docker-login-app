import java.util.Scanner;

public class LoginApp {
    public static void main(String[] args) {

        // Predefined correct credentials
        final String CORRECT_USER = "admin";
        final String CORRECT_PASS = "password123";

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter username: ");
        System.out.flush();  
        String username = sc.nextLine().trim();

        System.out.print("Enter password: ");
        System.out.flush();  
        String password = sc.nextLine().trim();

        if (username.equals(CORRECT_USER) && password.equals(CORRECT_PASS)) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Access Denied");
        }

        sc.close();
    }
}
