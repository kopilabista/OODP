
package Week2Workshop;

class Vehicles {

    void start() {
        System.out.println("I have a car");
    }
}
class Car extends Vehicles {

    @Override
    void start() {
    	super.start();
        System.out.println("The car is started");
    }
    
}
public class Vehicle{

    public static void main(String[] args) {
        Car c = new Car();
        c.start();

    }
}
