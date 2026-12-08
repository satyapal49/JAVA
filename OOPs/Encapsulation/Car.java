package OOPs.Encapsulation;

public class Car {

    private int speed;

    void start(){
        System.out.println("Engine Started");
    }

    Car(){
        this(5); // default constructor
    }

    Car(int speed){
        this.speed = speed; // constructor
    }

    void setSpeed(int speed){
        if(speed > 0)
        this.speed = speed;
    };

    

    int getSpeed(){
        return speed;
    };

    void increaseSpeed(int howMuch){
        if(speed > 0)
        setSpeed(speed + howMuch);
    }

    void decreaseSpeed(int howMuch){
        setSpeed(speed - howMuch);
    }

    
    
}
