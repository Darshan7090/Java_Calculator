
import java.util.InputMismatchException;
import java.util.Scanner;

class Calculator {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        while(true) {
            System.out.println("-------------------------");
            System.out.println("    Simple calculator");
            System.out.println("-------------------------");

            System.out.println("1. Addition (+)");
            System.out.println("2. Subtraction (-)");
            System.out.println("3. Multiplication (x)");
            System.out.println("4. Division (/)");
            System.out.println("5. Exit");

            System.out.println("-------------------------");

            System.out.print("Choose an Operation: ");
            int choice = 0;
            try {
                choice = scan.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid Choice. Please Try Again.");
                scan.nextLine();
                continue;
            }    

            switch(choice) {
                case 1 : 
                System.out.print("Enter Two Number: ");
                try {
                    System.out.println("Result: " +(scan.nextInt()+scan.nextInt()));
                } catch (InputMismatchException e) {
                    System.out.println("Only Numbers are Allowed.");
                    scan.nextLine();
                }
                break;

                case 2 : 
                System.out.print("Enter Two Number: ");
                try {
                    System.out.println("Result: " +(scan.nextInt()-scan.nextInt()));
                } catch (InputMismatchException e) {
                    System.out.println("Only Numbers are Allowed.");
                    scan.nextLine();
                }
                break;

                case 3 : 
                System.out.print("Enter Two Number: ");
                try {
                    System.out.println("Result: " +(scan.nextInt()*scan.nextInt()));
                } catch (InputMismatchException e) {
                    System.out.println("Only Numbers are Allowed.");
                    scan.nextLine();
                }
                break;

                case 4 : 
                System.out.print("Enter Two Number: ");
                try {
                    System.out.println("Result: " +(scan.nextInt()/scan.nextInt()));
                } catch (ArithmeticException e) {
                    System.out.println("Invalid Denominator");
                } catch (InputMismatchException e) {
                    System.out.println("Only Numbers are Allowed.");
                    scan.nextLine();
                }
                break;

                case 5 : System.out.println("Thank You");
                System.exit(0);
                break;
                
                default: System.out.println("Invalid Choice. Please Try Again.");
            }
        }
    }
}