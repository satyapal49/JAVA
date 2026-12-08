package OOPs.Encapsulation;

public class Maruti {
    public static void main(String[] args) {
        Car bmw = new Car();
        Car audi = new Car();

        bmw.start();
        audi.start();

        bmw.setSpeed(67);
        audi.setSpeed(100);

        bmw.increaseSpeed(345);
        audi.increaseSpeed(454);

        System.out.println(bmw.getSpeed());
        System.out.println(audi.getSpeed());
    }
}
