package ConditionalStatement;
import java.util.Scanner;


// Java program to illustrate the use of ternary operator
public class TernaryOperator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number 1:");
        int a = scanner.nextInt();
        System.out.print("Enter number 2:");
        int b = scanner.nextInt();

        // Using ternary operator to find the maximum of two numbers
        int max = (a > b) ? a : b;

        System.out.println("Maximum of " + a + " and " + b + " is: " + max);
        scanner.close();
    }
}
