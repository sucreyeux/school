import java.util.Scanner;

public class DoWhileExample {
    public static void main(String[] args) {
        String password;
        Scanner scanner = new Scanner(System.in);
        final String correctPassword = "admin123";

        do {
            System.out.print("Enter your password here: ");
            password = scanner.nextLine();

            if (!password.equals(correctPassword)){
                System.out.println("Incorrect Password. Try Again.");
            }

            } while(!password.equals(correctPassword));

            System.out.print("Access Granted! ");
            scanner.close();
        }
    }