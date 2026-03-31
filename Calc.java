import java.util.Scanner;
import java.util.InputMismatchException;

public class Calc {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num1, num2, result;
        char operator;

        try {
            System.out.println("Calc Program");
            System.out.println("Enter the First value:");
            num1 = scan.nextInt();

            System.out.println("Enter the Operator (+,-,*,/):");
            operator = scan.next().charAt(0);

            System.out.println("Enter the Second value:");
            num2 = scan.nextInt();

            switch (operator) {
                case '+':
                    result = num1 + num2;
                    System.out.println("Result: " + num1 + " + " + num2 + " = " + result);
                    break;
                case '-':
                    result = num1 - num2;
                    System.out.println("Result: " + num1 + " - " + num2 + " = " + result);
                    break;
                case '*':
                    result = num1 * num2;
                    System.out.println("Result: " + num1 + " * " + num2 + " = " + result);
                    break;
                case '/':
                    if (num2 == 0) {
                        System.out.println("Error: Division by zero is not allowed.");
                    } else {
                        result = num1 / num2;
                        System.out.println("Result: " + num1 + " / " + num2 + " = " + result);
                    }
                    break;
                default:
                    System.out.println("Error: Invalid operator entered.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter valid numbers.");
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            scan.close();
        }
    }
}
