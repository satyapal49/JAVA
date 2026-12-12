package ConditionalStatement;

// Java program to illustrate the use of if-else statement
public class NestedIfElse {
    public static void main(String[] args) {
        int i = 25;

        if(i == 25){
            System.out.println("25");
            if (i < 30) {
                System.out.println("i is less than 30");
            } else {
                System.out.println("i is greater than or equal to 30");
            }
        } else if ( i == 24){
            System.out.println("24");
        } else if ( i == 23) {
            System.out.println("23");
        } else {
            System.out.println("10");
        }

    }
}
