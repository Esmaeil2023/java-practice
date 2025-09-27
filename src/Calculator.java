import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter first number: ");
            int a = sc.nextInt();

            System.out.print("Enter second number: ");
            int b = sc.nextInt();

            System.out.println("Sum = " + (a + b));
            System.out.println("Difference = " + (a - b));
            System.out.println("Product = " + (a * b));

            try {
                System.out.println("Quotient = " + (a / b));
            } catch (ArithmeticException e) {
                System.out.println("Error: Cannot divide by zero!");
            }

        } catch (Exception e) {
            System.out.println("Invalid input! Please enter numbers only.");
        }

        sc.close();
    }
}
