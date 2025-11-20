import java.util.Scanner;

    public class WhileLoop5 {
        public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int base, exponent, result = 1;
        
        System.out.print("Enter the base: ");
        base = scanner.nextInt();

        System.out.print("Enter the exponent: ");
        exponent = scanner.nextInt();

        int i = 1;
        while (i <= exponent) {
        result *= base;
        i++;
        }

        System.out.println(base + " raised to the power of " + exponent + " is " + result);
    
        scanner.close();
        }
    }
