package Recursion;

public class fibo {

    // This is a simple Java program that demonstrates the use of recursion to
    // calculate the Fibonacci series.
    // The program defines a method `fiboSeries` that takes an integer `n` as input
    // and returns the nth Fibonacci number using recursion. In the `main` method,
    // the `fiboSeries` method is called with the value 6, which results
    // in printing the 6th Fibonacci number (which is 8).
    public static void main(String[] args) {
        System.out.println(fiboSeries(10));;
    }

    static int fiboSeries(int n) {
        if (n <= 1) {
            return n;
        }
       return fiboSeries(n - 1) + fiboSeries(n - 2);
    }
}

