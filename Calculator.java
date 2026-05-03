import java.util.*;

public class Calculator {

    int addition(int a, int b) {
        return a + b;
    }

    int subtraction(int a, int b) {
        return a - b;
    }

    int product(int a, int b) {
        return a * b;
    }

    int divide(int a, int b) {
        if (b == 0) {
            System.out.println("Error: Division by zero is not allowed.");
            return 0;
        } else {
            return a / b;
        }
    }

    int modulo(int a, int b) {
        return a % b;
    }

    public static void main(String args[]) {

        Calculator calc = new Calculator();
        Scanner sc = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println("             CALCULATOR SYSTEM          ");
        System.out.println("========================================");

        System.out.print("Enter value of a : ");
        int a = sc.nextInt();

        System.out.print("Enter value of b : ");
        int b = sc.nextInt();

        int choice;

        do {
            System.out.println("\n--------------- MENU -------------------");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Modulo");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Result : " + calc.addition(a, b));
                    break;

                case 2:
                    System.out.println("Result : " + calc.subtraction(a, b));
                    break;

                case 3:
                    System.out.println("Result : " + calc.product(a, b));
                    break;

                case 4:
                    System.out.println("Result : " + calc.divide(a, b));
                    break;

                case 5:
                    System.out.println("Result : " + calc.modulo(a, b));
                    break;

                case 6:
                    System.out.println("\nExiting calculator...");
                    break;

                default:
                    System.out.println("\nInvalid choice. Please try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}