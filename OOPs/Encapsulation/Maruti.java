package OOPs.Encapsulation;

public class Maruti {
    public static void main(String[] args) {
        Car bmw = new Car(56);
        Car audi = new Car(100);

        bmw.start();
        audi.start();

        // bmw.setSpeed(67);
        // audi.setSpeed(100);

        // bmw.increaseSpeed(345);
        // audi.increaseSpeed(454);
        // audi.decreaseSpeed(1);

        System.out.println(bmw.getSpeed());
        System.out.println(audi.getSpeed());
    }
}
