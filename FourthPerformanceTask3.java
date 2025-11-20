import java.util.Scanner;

public class FourthPerformanceTask3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter how many items: ");
        int quan = scanner.nextInt();

        System.out.print("Enter the Price: ");
        int price = scanner.nextInt();

        for (int i = 0; i < price; i++) {
            System.out.println(i);
        }
    }
}
