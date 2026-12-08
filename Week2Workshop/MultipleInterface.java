package Week2Workshop;

// First interface
interface Swimable {
    void swim();
}

// Second interface
interface Flyable {
    void fly();
}

// One class implements both interfaces
class Duck implements Swimable, Flyable {

    @Override
    public void swim() {
        System.out.println("Duck can swim");
    }

    @Override
    public void fly() {
        System.out.println("Duck can fly");
    }
}

// Main class
public class MultipleInterface {

    public static void main(String[] args) {

        // Create Duck object
        Duck d = new Duck();

        // Call both methods
        d.swim();
        d.fly();
    }
}