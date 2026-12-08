package OOPs.Encapsulation;

public class Maruti {
    public static void main(String[] args) {
        Car bmw = new Car(56); // creating object of Car class
        Car audi = new Car(100); // creating object of Car class

        bmw.start(); // calling method from Car class
        audi.start(); // calling method from Car class

        // bmw.setSpeed(67);
        // audi.setSpeed(100);

        // bmw.increaseSpeed(345); // calling method from Car class
        // audi.increaseSpeed(454); // calling method from Car class
        // audi.decreaseSpeed(1); // calling method from Car class

        System.out.println(bmw.getSpeed());
        System.out.println(audi.getSpeed());
    }
}
