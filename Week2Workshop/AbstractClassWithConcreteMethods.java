
package Week2Workshop;

// Abstract parent class
abstract class Appliance {

    // Concrete method
    void turnOn() {
        System.out.println("Appliance is turned on");
    }

    // Abstract method
    abstract void operate();
}

// Child class
class WashingMachine extends Appliance {

    @Override
    void operate() {
        System.out.println("Washing machine is washing clothes");
    }
}

// Main class
public class AbstractClassWithConcreteMethods{

    public static void main(String[] args) {

        WashingMachine w = new WashingMachine();

        w.turnOn();
        w.operate();
    }
}
