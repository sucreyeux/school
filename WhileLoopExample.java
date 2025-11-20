import java.util.Scanner;

public class WhileLoopExample {
    public static void main(String[] args) {
        String answer;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Type 'stop' here to exit loop.");

        while (true) {
            System.out.print("Enter your answer here: ");
            answer = scanner.nextLine();

            if (answer.equalsIgnoreCase("stop")) {
                System.out.println("Program Stopped");
                break;
            }

            System.out.println("Wrong keyword, please enter again.");
        }

        scanner.close();
    }
}
