import java.util.Scanner;

public class FourthPerformanceTask2 {
    public static void main(String[] args) {
        String correctpassword = "admin123";
        Scanner scanner = new Scanner(System.in);
        int attempts = 0;
        final int max = 3;

        while (true) {
            System.out.print("Enter the password: ");
            String entpassword = scanner.nextLine();

            if (entpassword.equals(correctpassword)) {
                System.out.println("Access Granted!");
                break; 
            } else {
                attempts++;
                if (attempts > max) {
                    System.out.println("Warning: Too many incorrect attempts.");
                } else {
                    System.out.println("Incorrect password. Please try again.");
                }
            }
        }
        scanner.close(); 
    }
}