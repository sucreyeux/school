import java.util.Scanner;

    public class WhileLoop4 {
        public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        
        int n, sum = 1;

        System.out.print("Enter a Positive Integer: ");
        n = scanner.nextInt();

        while (n > 0){
        sum += n % 10;
        n /= 10;
        }

        System.out.print("Sum of the digits: " + sum);

        scanner.close();
        }
    }