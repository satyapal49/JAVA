package ConditionalStatement;

import java.util.Scanner;
// Java program to illustrate the use of switch statement
public class SwitchStatement {
    public void calculate(int a, int b, char operator) {
        switch (operator) {
            case '+':
                System.out.println("Addition: " + (a + b));
                break;
            case '-':
                System.out.println("Subtraction: " + (a - b));
                break;
            case '*':
                System.out.println("Multiplication: " + (a * b));
                break;
            case '/':
                if (b != 0) {
                    System.out.println("Division: " + (a / b));
                } else {
                    System.out.println("Error: Division by zero");
                }
                break;
            default:
                System.out.println("Invalid operator");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter First Number:");
        int a = scanner.nextInt();
        System.out.print("Enter Second Number:");
        int b = scanner.nextInt();
        System.out.print("Enter Operator (+, -, *, /):");
        char operator = scanner.next().charAt(0);

        SwitchStatement calculator = new SwitchStatement();
        calculator.calculate(a, b, operator);
        scanner.close();
    }
}
