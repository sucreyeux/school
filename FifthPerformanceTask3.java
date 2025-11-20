import java.util.Scanner;

    public class FifthPerformanceTask3 {
        public static void main(String[] args){
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter a Student: ");
            String stud = scanner.next();

            System.out.print("Enter the Grade in ICT: ");
            float ict = scanner.nextFloat();

            System.out.print("Enter the Grade in MATH: ");
            float math = scanner.nextFloat();

            float ave = (ict + math) / 2;

            
            if(ave >= 75) {
                ave = 'A';
            }else (ave < 75) {
                ave = 'B';


            switch (ave){
            case 'A':
                System.out.print("Passed");
            break;

            case 'B':
                System.out.print("Failed");
            break;
            }

            
        }
    }