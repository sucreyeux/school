import java.util.Scanner;

    public class WhileLoop3 {
        public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        
        int n, factorial = 1;

        System.out.print("Enter a Number: ");
        n = scanner.nextInt();

        int i = 1;
        while (i <= n){
            factorial *= i;
            i++;
        }
        
        System.out.println("Factorial of " + n + " is " + factorial);
    }
}