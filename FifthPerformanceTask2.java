import java.util.Scanner;

    public class FifthPerformanceTask2 {
        public static void main(String[] args){
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter a Traffic Lights Color: ");
            String lights = scanner.next();

            if (lights.equalsIgnoreCase(lights)) {
            }

            switch (lights){
            case "red":
                System.out.print("Stop and wait for the Go Sign");
            break;

            case "yellow":
                System.out.print("Get Ready for the Go Signal");
            break;

            case "green":
                System.out.print("GO!");
            break;

            default:
                System.out.print("Invalid Traffic Lights Color");
            }

            scanner.close();
        }
    }