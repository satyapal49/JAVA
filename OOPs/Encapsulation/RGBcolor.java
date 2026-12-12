package OOPs.Encapsulation;


// This class demonstrates encapsulation by keeping the feet and inches fields private and providing public
// getter methods to access their values. The constructor takes an integer value representing inches and calculates
// the corresponding feet and inches, ensuring that negative values are handled appropriately.
public class RGBcolor {
    private int red;
    private int green;
    private int blue;

    // Constructor for the RGBcolor class
    public RGBcolor(int red, int green, int blue) {
        this.red = red;
        this.green = green;
        this.blue = blue;
    }

    public int getRed() {
        return red;
    }

    public int getGreen() {
        return green;
    }

    public int getBlue() {
        return blue;
    }

    public void invertColor() {
        this.red = 255 - this.red;
        this.green = 255 - this.green;
        this.blue = 255 - this.blue;
    }


    public static void main(String[] args) {
        RGBcolor color = new RGBcolor(100, 150, 200);
        System.out.println("Original Color: R=" + color.getRed() + ", G=" + color.getGreen() + ", B=" + color.getBlue());
        
        color.invertColor();
        System.out.println("Inverted Color: R=" + color.getRed() + ", G=" + color.getGreen() + ", B=" + color.getBlue());
    }
}
