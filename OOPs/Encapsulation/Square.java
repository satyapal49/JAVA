package OOPs.Encapsulation;

// This class demonstrates encapsulation by keeping the feet and inches fields private and providing public getter methods to access their values. The constructor takes an integer value representing inches and calculates the corresponding feet and inches, ensuring that negative values are handled appropriately.
public class Square {

    private int side;

    public Square(int side) {
        // TODO: Initialize side with the passed value
        this.side = side;
    }

    public int calculateArea() {
        // TODO: Calculate and return the area of the square
        if(side <= 0) {
            return -1;
        } else {
            return side * side;
        }
       
    }

    public int calculatePerimeter() {
        // TODO: Calculate and return the perimeter of the square
        if(side <= 0) {
        return -1;
            
        } else {
            return 4 * side;
        }
    }

    public static void main(String[] args) {
        Square square = new Square(5);
        System.out.println("Area: " + square.calculateArea());
        System.out.println("Perimeter: " + square.calculatePerimeter());
    }

}