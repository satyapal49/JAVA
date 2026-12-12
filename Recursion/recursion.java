package Recursion;
public class recursion {


    // This is a simple Java program that demonstrates the use of recursion.
    // the program defines a method `printNum` that takes an integer `n` as input
    // and prints numbers from 1 to `n` using recursion. In the `main` method,
    // the `printNum` method is called with the value 5, which results in printing
    // numbers from 1 to 5.
    public static void main(String[] args) {
        printNum(5);
    }

    static void printNum(int n) {
        if (n <= 0) {
            return;
        }
        printNum(n - 1);
        System.out.println(n);
    }
}
