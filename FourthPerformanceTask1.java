import java.util.Scanner;

public class FourthPerformanceTask1 {
    public static void main(String[] args) {
        String answer;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Ms. Analita's Computer Repair Service!");
        System.out.println("1. OS Installation");
        System.out.println("2. SSD Upgrade");
        System.out.println("3. Application Setup");
        System.out.println("4. Exit");

        do {
            System.out.print("Enter your answer here: ");
            answer = scanner.nextInt();

            if (answer.equals(1)) {
                System.out.println("Welcome to Ms. Analita's Computer Repair Service!");
                System.out.println("1. OS Installation");
                System.out.println("2. SSD Upgrade");
                System.out.println("3. Application Setup");
                System.out.println("4. Exit");

            } else if (answer.equals(2)) {
                System.out.println("Welcome to Ms. Analita's Computer Repair Service!");
                System.out.println("1. OS Installation");
                System.out.println("2. SSD Upgrade");
                System.out.println("3. Application Setup");
                System.out.println("4. Exit");

            } else if (answer.equals(3)) {
                System.out.println("Welcome to Ms. Analita's Computer Repair Service!");
                System.out.println("1. OS Installation");
                System.out.println("2. SSD Upgrade");
                System.out.println("3. Application Setup");
                System.out.println("4. Exit");

        } while (answer.equals("4")) {
                System.out.println("Program Stopped");
                break;
            }

        System.out.println("Invalid Number, please enter again.");

        scanner.close();
    }
}
}