package OOPs.Encapsulation;

// This class demonstrates encapsulation by keeping the feet and inches fields private and providing
// public getter methods to access their values. The constructor takes an integer value representing
// inches and calculates the corresponding feet and inches, ensuring that negative values are handled appropriately.
public class Dimension {
    private int feet;
    private int inches;

    public Dimension(int inches) {
        if (inches < 0) {
            this.feet = -1;
            this.inches = -1;
        } else {
            this.feet = inches / 12;
            this.inches = inches % 12;
        }
    }

    public int getFeet() {
        return this.feet;
    }

    public int getInches() {
        return this.inches;
    }

    public static void main(String[] args){
    Dimension dim = new Dimension(56);
    System.out.println(dim.getFeet());
    System.out.println(dim.getInches());
};
};
